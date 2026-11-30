> **Repository ini sudah tidak dikembangkan.**
>
> Proyek dilanjutkan sebagai [AA-Bridge XL7](https://github.com/aditianurulhuda-beep/AA-Bridge-XL7), dengan dukungan Suzuki XL7 Indonesia dan rilis resmi pertama di sana.

<p align="center">
  <img src="docs/logo.svg" alt="AA Bridge" width="480" />
</p>

AA Bridge brings Android Auto to cars whose screen only supports CarbitLink (also called EasyConnection) or QDLink phone mirroring.

The app runs on your phone. It starts a local Android Auto session and sends it to the car, over a USB cable or wirelessly over Wi-Fi (same network / phone hotspot). Touches on the car screen go back to Android Auto.

<p align="center">
  <img src="docs/screenshots/android-auto-starting.webp" alt="Android Auto starting on the screen of a 2026 Geely Emgrand" width="640" />
</p>

## Screenshots

<p align="center">
  <img src="docs/screenshots/home-searching.png" alt="AA Bridge looking for the car" height="440" />
  <img src="docs/screenshots/nearby-cars.jpg" alt="Choosing the car from the Nearby cars list, with the car screen on its phone-link page" height="440" />
  <img src="docs/screenshots/home-connected.jpg" alt="AA Bridge connected, with Android Auto on the car screen" height="440" />
</p>
<p align="center">
  <img src="docs/screenshots/car-screen.jpg" alt="Android Auto with Google Maps and media on the car screen" width="640" />
</p>
<p align="center"><sub>2026 Geely Emgrand (head unit EC-KY-4350), connected wirelessly.</sub></p>

## Will it work in my car?

- **Tested:** 2026 Geely Emgrand (Egypt, head unit EC-KY-4350), over cable and wireless. Suzuki XL7 Indonesia (Smart Hybrid gen 1, head unit June 2023–June 2026), over LAN/hotspot wireless. One other CarbitLink head unit over cable. A 2026 Geely Emgrand with QDLink over cable.
- **Likely to work:** cars from Geely, Chery, Jetour, BAIC, JAC, GAC and Proton whose screen has CarbitLink, EasyConnection or a "phone link" app. This list comes from adapter listings and owner guides, not from our own tests.
- **Tried it in your car?** Open an [issue](../../issues) with the car model and year, the name of the phone-link app on the car screen, cable or wireless, and whether it worked.

## What you need

- An Android 10 or newer phone with Android Auto
- A car whose screen has CarbitLink, EasyConnection or QDLink
- A USB data cable, or Wi-Fi turned on for wireless (same Wi-Fi network or phone hotspot)

## Download

Download [AA-Bridge.apk](https://github.com/aditianurulhuda-beep/AA-Bridge/releases/latest/download/AA-Bridge.apk), the latest release. Android asks once to allow installs from your browser or chat app. The app checks for updates by itself.

## Setup

The app walks you through this the first time:

1. Allow notifications, location and the microphone.
2. Turn on Android Auto developer mode: open Android Auto settings and tap Version 10 times.
3. Start Android Auto's server: tap ⋮, then Start head unit server.
4. Connect to your car:
   - **Cable:** plug the phone into the car's USB port, then choose AA Bridge and Always.
   - **Wireless (LAN/hotspot):** connect phone and head unit to the same Wi-Fi network (or turn on phone hotspot), then tap **Connect over same Wi-Fi network**. Keep the car screen on the phone-link page.
   - **Wireless (Wi-Fi Direct):** tap **Connect without a cable**, then tap your car. Keep the car screen on the phone-link page.

## Every drive

- **Cable:** plug in. Android Auto opens on the car screen by itself.
- **Wireless (LAN/hotspot):** tap **Connect over same Wi-Fi network** on the Home screen. It finds your car and connects. You can close the app after that.
- **Wireless (Wi-Fi Direct):** open AA Bridge. It finds your car and connects. You can close the app after that.

Plugging in the cable while connected wirelessly switches over without restarting Android Auto. Music, navigation voice and calls play through the phone's Bluetooth to the car, so keep the phone paired with the car.

Steering-wheel next/previous are Bluetooth AVRCP keys, not part of CarbitLink. If Android Auto takes over the phone's media session after projecting, those keys stop reaching your music app. Settings → Android Auto → **Keep phone music in control** makes AA Bridge stop advertising its media playback/browser channels so the music app keeps media control. AA's own on-screen media controls are unavailable when this is on.

## Wireless over a shared Wi-Fi network (experimental)

Some head units expose a Wi-Fi Direct menu that is read-only, but still answer when the phone and the head unit are on the **same ordinary Wi-Fi network** — a home router, **the phone's own hotspot**, or a MiFi. For those cars, use **Connect over same Wi-Fi network** on the Home screen (or **Use the same Wi-Fi network instead** in Nearby cars):

1. Connect the phone and the head unit to the same Wi-Fi network.
2. Open the car's CarbitLink / Easy Connection screen and leave it there.
3. Tap the LAN-mode button in AA Bridge.

The app finds the head unit by mDNS (`_EasyConn._tcp.`) or by probing the local subnet for the CarbitLink hello port, sends the same hello used by Wi-Fi Direct, and waits for the car to connect back on the mirror ports. When the phone itself is the hotspot, it uses its own `wlan`/`ap` address as the network gateway instead of the cellular one. The car's address is discovered every time, so this keeps working when the network changes. A dropped link opens a fresh session and retries for up to two minutes rather than stopping on the first Wi-Fi blip. The mode is remembered until you pick **Connect without a cable** again.

This mode is experimental and needs real-hardware feedback. If it cannot find your car, send the logs from Developer tools and include the head unit model and the network in use.

## If something goes wrong

- **"Android Auto needs a tap":** Android Auto's server stops when the phone restarts. Tap the notification, then ⋮ and Start head unit server.
- **Stuck on "Starting…":** go to Settings → Apps → Android Auto → Force stop, then start the server again.
- **The QDLink app opens instead:** go to Settings → Apps → QDLink → Open by default, clear it, then plug in again and choose AA Bridge.
- **Can't find your car:** make sure the car screen is on and showing the phone-link page, Wi-Fi is on, and the phone is close by.

## Known limits

- Android Auto's developer mode is not an official feature, so an Android Auto update can break it.
- QDLink cars work over cable only.

## Building

Needs JDK 17 and the Android SDK.

```bash
./gradlew assembleDebug
```

Release builds are signed only when `keystore.properties` (storeFile, storePassword, keyAlias, keyPassword) is in the project root. It is gitignored.

## Credits

Based on [CarAALink](https://github.com/JObersi10/CarAALink) by JObersi10 — tribute to the original developer.
Reworked and maintained by **Adit elHuda** for use case **Suzuki XL7 Indonesia (Smart Hybrid gen 1)**, head unit June 2023–June 2026. Development assistance by **Hy4 Flash**, the AI model used during this fork's development. The Android Auto head unit certificate comes from aasdk, see [PROVENANCE.md](app/src/main/assets/aa/PROVENANCE.md).

## License

GPL-3.0, see [LICENSE](LICENSE).

Android Auto is a trademark of Google LLC. AA Bridge is not affiliated with Google or the makers of CarbitLink or QDLink.
