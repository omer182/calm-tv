<h1 align="center">Calm TV</h1>

<p align="center">
  <b>A calm, ad-free home screen for Android TV</b><br>
  with a personal welcome, wake-up alarms, a sleep timer on your remote, your cameras, and Home Assistant built in.
</p>

<p align="center">
  <a href="https://github.com/omer182/calm-tv/actions/workflows/build.yml"><img src="https://github.com/omer182/calm-tv/actions/workflows/build.yml/badge.svg" alt="build"></a>
  <a href="https://github.com/omer182/calm-tv/releases/latest"><img src="https://img.shields.io/github/v/release/omer182/calm-tv" alt="release"></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-MIT-blue" alt="MIT"></a>
  <a href="https://ko-fi.com/riothefirst"><img src="https://img.shields.io/badge/Ko--fi-Support%20me-FF5E5B?logo=ko-fi&logoColor=white" alt="Ko-fi"></a>
</p>

<p align="center"><img src="docs/screenshots/02-home.jpg" alt="Calm TV home screen" width="900"></p>

Smart TVs ship with home screens full of ads, sponsored rows and tracking. Calm TV replaces it
with nature photos, a clock, the weather and the apps you actually use, and adds the things a
bedroom TV should have had all along. No root, no account, and everything can be undone.

## What you get

<table>
<tr>
<td width="50%"><img src="docs/screenshots/01-welcome.jpg" alt="Welcome"><br><b>A personal welcome.</b> The TV fades in from black with "Good evening, Alex &amp; Sam" every time it turns on.</td>
<td width="50%"><img src="docs/screenshots/03-all-cards.jpg" alt="All cards"><br><b>Your apps, your order.</b> One row on the home screen; press ▼ and the page scrolls into all your cards, Apple TV style. Hold OK on a card to move or remove it.</td>
</tr>
<tr>
<td><img src="docs/screenshots/05-alarm-setup.jpg" alt="Alarm setup"><br><b>Wake-up alarm.</b> Set the time, repeat (once, every day, Sun–Thu) and sound with the remote: five gentle tunes or a random song from your Spotify playlist.</td>
<td><img src="docs/screenshots/08-alarm-ringing.jpg" alt="Alarm ringing"><br><b>It wakes the TV.</b> With Home Assistant, the TV turns itself on at alarm time (Wake-on-LAN), sets the volume and greets you with the day's weather.</td>
</tr>
<tr>
<td><img src="docs/screenshots/04-home-control.jpg" alt="Home card"><br><b>Home card.</b> Control the AC (mode, temperature, fan, "off in 30 min / 1 h / 2 h") and switches from Home Assistant, Apple Home style.</td>
<td><img src="docs/screenshots/10-cameras.jpg" alt="Cameras"><br><b>Cameras (optional).</b> Your cameras from <a href="#cameras-optional">go2rtc</a>: the selected one live, the others as stills. OK for full screen with sound.</td>
</tr>
<tr>
<td><img src="docs/screenshots/07-sleep-timer.jpg" alt="Sleep timer"><br><b>Sleep timer on a remote button.</b> Each press adds 30 min (up to 2 h), hold 3 s to cancel. Works in any app; the last minute counts down so you can stay.</td>
<td><img src="docs/screenshots/09-screensaver.jpg" alt="Screensaver"><br><b>A matching screensaver</b> with slowly drifting photos, the time and the weather, instead of Google's.</td>
</tr>
<tr>
<td><img src="docs/screenshots/06-all-apps.jpg" alt="All apps"><br><b>All your apps</b> in one grid, and remote buttons (like Netflix) mapped to any app you like.</td>
<td><img src="docs/screenshots/11-cast.jpg" alt="Cast"><br><b>Cast card.</b> Put your iPhone (AirPlay), Windows laptop (Chrome / Edge) or any phone app with a Cast button on the TV. The card shows how, step by step, and starts the AirPlay receiver. See <a href="#casting">Casting</a>.</td>
</tr>
</table>

## Supported TVs

Calm TV runs on **Android TV and Google TV 8.0 or newer**. Some extras depend on the model.

| Status | Devices | Notes |
|---|---|---|
| ✅ Tested | **Xiaomi Mi TV** (MiTV-MSSP3, Android TV 9) | Everything, including Wake-on-LAN alarms, sleep button (key 194) and Netflix button (key 193). Debloat list included. |
| 🟡 Should work | Other Android TV / Google TV: Xiaomi, TCL, Sony, Philips, Hisense, Nvidia Shield, Chromecast with Google TV, Google TV Streamer | Home screen, welcome, weather, screensaver and Home card should work. Wake-on-LAN, button codes and debloat lists differ per model. |
| 🟠 Partly | Amazon Fire TV | Installs, but Fire OS fights custom home screens. |
| ❌ Not possible | Samsung (Tizen), LG (webOS), Roku, Vizio, Panasonic, Apple TV | These don't run Android apps. |

Tried it on another TV? Please [report it](https://github.com/omer182/calm-tv/issues/new?template=tv-report.yml)
so it can move up the list.

## Quick start

You need a computer on the same network with [Android platform-tools](https://developer.android.com/tools/releases/platform-tools)
(`adb`) installed.

**1. Turn on debugging on the TV.** Settings → Device Preferences → About → click **Build** 7 times.
Then Developer options → turn on **USB debugging** (and **Network debugging** if your TV lists it).
Note the TV's IP address (Settings → Network).

**2. Make your settings file.**

```bash
git clone https://github.com/omer182/calm-tv.git && cd calm-tv
cp config/calm.example.json config/my-tv.json   # then edit names, city, apps…
```

**3. Install.** Accept the "Allow debugging?" prompt on the TV the first time.

```bash
./setup.sh 192.168.1.50            # macOS / Linux
.\setup.ps1 -Tv 192.168.1.50       # Windows (PowerShell)
```

That's it. Press Home on the remote. The setup script downloads the latest release, copies your
settings, makes Calm TV the home screen and turns on the sleep button and screensaver.

> **Let an agent do it.** Open this repo in Claude Code (or any coding agent) and say
> *"set up Calm TV on my TV"*. [AGENTS.md](AGENTS.md) tells it what to ask you and what's safe.

## Settings (`calm.json`)

Every field is optional; leave one out and that feature simply switches off.

| Field | Example | What it does |
|---|---|---|
| `names` | `"Alex & Sam"` | The welcome: "Good evening, Alex & Sam". Empty: just "Good evening". |
| `location` | `{"name": "Lisbon", "lat": 38.72, "lon": -9.14}` | Weather from [Open-Meteo](https://open-meteo.com) (free, no key). |
| `alarm.spotifyPlaylist` | `"37i9dQZF1DX0UrRvztWcAU"` | Playlist id for the random-song alarm (from the playlist's share link). Without it: a random morning song on YouTube. |
| `alarm.volume` | `20` | Volume the alarm sets before playing. |
| `homeAssistant` | `{"url", "room", "alarmWebhook", "homeWebhook"}` | Turns on the Home card and alarm wake-up. See below. |
| `cameras` | `{"go2rtc": "http://192.168.1.10:1984", "streams": [{"name": "Kids room", "src": "kids_cam"}]}` | Turns on the Cameras card. See [Cameras](#cameras-optional). |
| `sleepKey` | `194` | Key code of the remote button for the sleep timer. |
| `buttons` | `{"193": "com.netflix.ninja"}` | Remote buttons that open an app. |
| `calendar.url` | `"webcal://p01-caldav.icloud.com/published/2/…"` | A shared calendar on Home: what's left today and tomorrow. On iPhone: Calendar > Calendars > (i) > Public Calendar > Share Link. Anyone with the link can read the calendar. |
| `pill` | `{"days": ["sun", "tue", "thu"]}` | A small pill icon next to the date on Home on those days, as a reminder. `"enabled": false` turns it off. |
| `dock` | `["com.netflix.ninja", "@home", "@cameras", "@alarm", "@cast", "@all", "@settings"]` | First-run card order. `@…` are the built-in cards. |

Change settings any time: edit the file and run setup again, or just
`adb push config/my-tv.json /sdcard/Android/data/io.github.omer182.calmtv/files/calm.json`.

### Finding a button's key code

Run `adb logcat | grep interceptKeyTq` and press the button. You'll see e.g. `keycode=194`.
Pick a button the TV doesn't use (Assistant buttons are usually swallowed by the system and
won't work).

## Home Assistant (optional)

Android TVs can't wake themselves from standby, so for alarms Home Assistant sends a
Wake-on-LAN packet at alarm time. The same package powers the Home card.

1. Run setup with Wake-on-LAN: `./setup.sh <tv-ip> --wake-on-lan` (prints the TV's MAC; the TV
   should be on a network cable).
2. Copy [`homeassistant/calm_tv.yaml`](homeassistant/calm_tv.yaml) into `<config>/packages/`,
   replace the `CHANGE_ME` values (webhook ids, MAC, TV IP, your AC and switches) and restart
   Home Assistant.
3. Put the same webhook ids and your Home Assistant URL in `calm.json`.

Give the TV a fixed IP in your router: Home Assistant sends the AC status to it.

## Cameras (optional)

The Cameras card shows cameras from [go2rtc](https://github.com/AlexxIT/go2rtc), the streaming
server many Home Assistant and Frigate setups already use. Without a `cameras` section in
`calm.json` the card doesn't appear.

1. **Run go2rtc where the TV can reach it** (port 1984). The standalone Docker image
   `alexxit/go2rtc` or Frigate's go2rtc both work. Home Assistant's built-in go2rtc only
   listens inside Home Assistant, so it can't be used.
2. **Add each camera as a stream** in `go2rtc.yaml`, then check it in a browser:
   `http://<go2rtc>:1984/stream.html?src=<stream>&mode=mse`. If it plays there, it plays on the TV.
3. **Add them to `calm.json`**, in the order you want them on screen, and push it to the TV:

   ```json
   "cameras": {
     "go2rtc": "http://192.168.1.10:1984",
     "streams": [
       { "name": "Kids room", "src": "kids_cam" },
       { "name": "Printer", "src": "printer_cam" }
     ]
   }
   ```

   Existing docks get the card at the end; hold OK on it to move it.

On the TV: the selected camera plays live and the others show a still that refreshes every
10 s, because many TVs (like the tested Xiaomi) decode only one video at a time. Left/Right
picks a camera, OK shows it full screen with sound, Back goes back. Streams stop when you
leave, and the screen closes itself after 15 minutes without a button press.

Tips:
- **Video:** H.264 plays everywhere. For an H.265/HEVC camera, add a converted copy as a
  second source of the same stream: `- ffmpeg:kids_cam#video=h264`.
- **Sound:** AAC and Opus play; G.711 (PCMA/PCMU, common on cheap cameras) doesn't. Add an
  Opus copy the same way: `- ffmpeg:kids_cam#audio=opus`.

  ```yaml
  streams:
    kids_cam:
      - rtsp://user:pass@192.168.1.20/stream1
      - ffmpeg:kids_cam#audio=opus
  ```
- **Privacy:** go2rtc has no password by default. Keep it on your home network.

## Casting

The **Cast** card shows how to put a phone or laptop on the TV, using the TV's own name.

- **Google Cast** is built into most Android TVs (the Xiaomi Mi TV included), so nothing to install:
  - Windows / Mac: in Chrome, ⋮ → **Cast…** (Edge: … → More tools → **Cast media to device**)
    → pick the TV. *Sources → Cast screen* mirrors the whole desktop, with sound on the TV.
  - iPhone and Android: the Cast icon in YouTube, Netflix, Spotify, Plex and so on.
- **AirPlay** (iPhone screen mirroring, the AirPlay icon in apps) needs a receiver app. The card
  uses [AirScreen](https://play.google.com/store/apps/details?id=com.ionitech.airscreen): its
  button opens the Play Store page the first time and starts the receiver after that. In
  AirScreen's settings, turn on starting at boot so the TV is always ready for AirPlay.
- Windows' own *Cast* (Win + K) uses Miracast, which most Android TVs don't support; use Chrome or
  Edge instead.

Phones and laptops must be on the same Wi-Fi as the TV.

The name the TV shows up under is its device name (Settings → Device Preferences → About →
Device name); the card reads it from there.

If the TV doesn't show up:
- Check the phone or laptop is on the same network, not a guest Wi-Fi (guest networks usually
  block devices from seeing each other).
- AirPlay: open the Cast card and start the receiver; AirScreen has to be running.
- After an update the card lands just before All Apps; hold OK on it to move it.

## Debloat (optional)

[debloat/](debloat) has per-model lists of ad, tracking and updater packages to **disable**
(never uninstall). Only use a list made for your model.

## Undo everything

```bash
.\restore.ps1 -Tv 192.168.1.50 [-Packages debloat\xiaomi-mitv-mssp3.txt]
```

Removes Calm TV, turns the stock home screen and Google's screensaver back on, and re-enables
any debloated packages. A factory reset also undoes everything.

## What the setup changes, and why

| Change | Why |
|---|---|
| Disables the stock launcher (`com.google.android.tvlauncher` etc.) | Android TV keeps opening its own home screen while it's enabled. |
| Accessibility service "Calm sleep timer" | The only way an app can see remote buttons while other apps are open. It reads key presses only, never screen content. |
| Device admin with only "lock screen" | So the sleep timer can put the TV into standby. |
| `WRITE_SECURE_SETTINGS` (granted over adb) | Lets the app switch its button service back on after updates. |
| Screensaver set to Calm TV | Replaces Google's Backdrop screensaver. |
| `network_wol=1` (only with `--wake-on-lan`) | Lets Home Assistant wake the TV for alarms. |

The app listens on port 8765 on your home network for status updates from Home Assistant. It
has no password, so anyone on your network could show fake AC status on the TV (but not
control anything). Webhooks are `local_only` in Home Assistant.

## Building from source

No Gradle: a single PowerShell script runs aapt2, javac, d8 and apksigner. Needs JDK 17 and the
Android SDK (`build-tools;34.0.0`, `platforms;android-34`).

```bash
pwsh launcher/build.ps1 -Version 0.2.0      # → launcher/build/calm-tv.apk
./setup.sh 192.168.1.50 --apk launcher/build/calm-tv.apk
```

Every push is built by GitHub Actions; tags like `v0.2.0` publish a signed release.

## Credits

Inter font (SIL OFL), Material Icons (Apache 2.0), photos from Unsplash. See [CREDITS.md](CREDITS.md).
Inspired by [dumbtv](https://github.com/humblemuzzu/dumbtv). Code: [MIT](LICENSE).
