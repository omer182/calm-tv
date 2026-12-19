package io.github.omer182.calmtv;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/**
 * How to put a phone or laptop on this TV. Google Cast is built into most Android TVs, so Chrome,
 * Edge and Cast buttons in apps work with nothing extra. AirPlay needs a receiver app (AirScreen):
 * the button here starts it, or opens its Play Store page when it isn't installed.
 */
public class CastActivity extends Activity {
    /** AirPlay receivers, in order of preference. The first one installed is used. */
    static final String[] AIRPLAY_APPS = {"com.ionitech.airscreen"};
    private static final String CAST_BUILT_IN = "com.google.android.apps.mediashell";

    private TextView airplayButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(buildLayout());
        airplayButton.requestFocus();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Coming back from the Play Store: the receiver may be installed now.
        airplayButton.setText(airplayApp() != null ? "Start AirPlay receiver" : "Install AirPlay receiver");
    }

    /** The TV's name as phones and laptops list it. */
    static String tvName(Activity a) {
        String name = Settings.Global.getString(a.getContentResolver(), "device_name");
        return TextUtils.isEmpty(name) ? android.os.Build.MODEL : name;
    }

    static String airplayApp(PackageManager pm) {
        for (String pkg : AIRPLAY_APPS) {
            if (pm.getLaunchIntentForPackage(pkg) != null
                    || pm.getLeanbackLaunchIntentForPackage(pkg) != null) return pkg;
        }
        return null;
    }

    private String airplayApp() {
        return airplayApp(getPackageManager());
    }

    private boolean hasCast() {
        try {
            getPackageManager().getPackageInfo(CAST_BUILT_IN, 0);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    // ---------------------------------------------------------------- layout

    private View buildLayout() {
        String name = tvName(this);
        boolean cast = hasCast();

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(0xFF0E1013);
        root.setPadding(dp(56), dp(36), dp(56), dp(36));
        root.setClipChildren(false);

        TextView title = Ui.text(this, 30, 500);
        title.setText("Cast to this TV");
        root.addView(title);
        TextView sub = Ui.text(this, 16, 400);
        sub.setAlpha(0.55f);
        sub.setText("It shows up as “" + name + "”. Be on the same Wi-Fi as the TV.");
        sub.setPadding(0, 0, 0, dp(18));
        root.addView(sub);

        LinearLayout cards = new LinearLayout(this);
        cards.setOrientation(LinearLayout.HORIZONTAL);
        root.addView(cards, new LinearLayout.LayoutParams(-1, 0, 1f));

        cards.addView(card(R.drawable.ic_airplay, "iPhone · AirPlay",
                "Start the AirPlay receiver with the button below.",
                "Control Center → Screen Mirroring → " + name + ".",
                "Or tap the AirPlay icon in an app."), weight(0));
        cards.addView(card(R.drawable.ic_laptop, "Windows laptop",
                "In Chrome or Edge: menu → Cast…",
                "Pick " + name + ". Sources → Cast screen shows the whole desktop.",
                cast ? "Sound plays on the TV too." : "Google Cast isn't on this TV: use AirPlay instead."),
                weight(dp(24)));
        cards.addView(card(R.drawable.ic_cast, "Phone apps · Cast",
                "Tap the Cast icon in YouTube, Netflix, Plex, Spotify…",
                "Pick " + name + ". The phone is the remote.",
                "Android, whole screen: Quick Settings → Cast."), weight(dp(24)));

        airplayButton = Ui.text(this, 18, 600);
        airplayButton.setGravity(Gravity.CENTER);
        airplayButton.setFocusable(true);
        airplayButton.setClickable(true);
        airplayButton.setPadding(dp(28), dp(12), dp(28), dp(12));
        airplayButton.setShadowLayer(0, 0, 0, 0);
        styleButton(airplayButton, false);
        airplayButton.setOnFocusChangeListener((v, has) -> styleButton((TextView) v, has));
        airplayButton.setOnClickListener(v -> openAirplay());
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(-2, -2);
        blp.topMargin = dp(24);
        root.addView(airplayButton, blp);
        return root;
    }

    private LinearLayout.LayoutParams weight(int leftMargin) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, -1, 1f);
        lp.leftMargin = leftMargin;
        return lp;
    }

    /** A frosted column: icon, heading and numbered steps. */
    private View card(int iconRes, String heading, String... steps) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(Ui.rounded(this, 0x1FFFFFFF, 18));
        card.setPadding(dp(24), dp(22), dp(24), dp(22));

        ImageView icon = new ImageView(this);
        icon.setImageResource(iconRes);
        card.addView(icon, new LinearLayout.LayoutParams(dp(38), dp(38)));

        TextView h = Ui.text(this, 21, 600);
        h.setText(heading);
        h.setPadding(0, dp(12), 0, dp(10));
        card.addView(h);

        for (int i = 0; i < steps.length; i++) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setPadding(0, dp(5), 0, dp(5));
            TextView n = Ui.text(this, 15, 600);
            n.setText(String.valueOf(i + 1));
            n.setAlpha(0.45f);
            row.addView(n, new LinearLayout.LayoutParams(dp(22), -2));
            TextView t = Ui.text(this, 15, 400);
            t.setAlpha(0.85f);
            t.setLineSpacing(dp(2), 1f);
            t.setText(steps[i]);
            row.addView(t, new LinearLayout.LayoutParams(0, -2, 1f));
            card.addView(row);
        }
        return card;
    }

    private void styleButton(TextView b, boolean focused) {
        b.setBackground(Ui.rounded(this, focused ? Color.WHITE : 0x33FFFFFF, 26));
        b.setTextColor(focused ? 0xFF111111 : Color.WHITE);
    }

    // ---------------------------------------------------------------- AirPlay

    private void openAirplay() {
        String pkg = airplayApp();
        if (pkg != null) {
            PackageManager pm = getPackageManager();
            Intent i = pm.getLeanbackLaunchIntentForPackage(pkg);
            if (i == null) i = pm.getLaunchIntentForPackage(pkg);
            startSafely(i);
            return;
        }
        String id = AIRPLAY_APPS[0];
        if (!startSafely(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + id)))) {
            Toast.makeText(this, "Install “AirScreen” from the Play Store", Toast.LENGTH_LONG).show();
        }
    }

    private boolean startSafely(Intent i) {
        try {
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
            return true;
        } catch (ActivityNotFoundException | SecurityException e) {
            return false;
        }
    }

    private int dp(float v) {
        return Ui.dp(this, v);
    }
}
