![Olauncher](https://repository-images.githubusercontent.com/278638069/db0acb80-661b-11eb-803e-926cae5dccb4)


> [!NOTE]
> **Personal fork of [tanujnotes/Olauncher](https://github.com/tanujnotes/Olauncher)**, modified on 2026-12-12 (branch `fix/performance-and-bugs`).
> For the official app, use the store links below.
>
> **Changes from upstream**
> - Faster: the app list is cached and reloaded only when apps change, home screen checks run off the UI thread, and search does less work per keystroke.
> - No forced launcher restart every 4 hours; shorter long press on home apps; the keyboard opens without a delay.
> - Fixes: a drawer row could show or launch the wrong app while typing; a white strip over the status bar when the keyboard opens in the drawer; home apps wiped when a work profile is paused; long press firing after lifting the finger; settings saved twice.
>
> **Build and install** (Android SDK required, phone connected with USB debugging):
> ```sh
> ./gradlew assembleRelease \
>   -Pandroid.injected.signing.store.file="$HOME/.android/debug.keystore" \
>   -Pandroid.injected.signing.store.password=android \
>   -Pandroid.injected.signing.key.alias=androiddebugkey \
>   -Pandroid.injected.signing.key.password=android
> adb install -r app/build/outputs/apk/release/app-release.apk
> ```
> This build uses the package name `app.olauncher`, so uninstall the store version first.

# Olauncher | Minimal AF Launcher
AF stands for Ad-Free! :D

[<img src="https://play.google.com/intl/en_us/badges/static/images/badges/en_badge_web_generic.png"
    alt="Get it on Play Store"
    height="80" align="middle">](https://play.google.com/store/apps/details?id=app.olauncher)
[<img src="https://fdroid.gitlab.io/artwork/badge/get-it-on.png"
    alt="Get it on F-Droid"
    height="80" align="middle">](https://f-droid.org/packages/app.olauncher)
[<img src="https://gitlab.com/IzzyOnDroid/repo/-/raw/master/assets/IzzyOnDroidButtonGreyBorder_nofont.png"
    alt="Get it on IzzyOnDroid"
    height="54" hspace="13" align="middle">](https://apt.izzysoft.de/packages/app.olauncher)

#### Install using [Play Store,](https://play.google.com/store/apps/details?id=app.olauncher) [F-Droid,](https://f-droid.org/packages/app.olauncher) [IzzyOnDroid](https://apt.izzysoft.de/packages/app.olauncher) or the [latest APK.](https://github.com/tanujnotes/Olauncher/releases/)

To maintain the simplicity of the launcher, a few niche features are available but hidden.

Please check out the **[About](https://tanujnotes.substack.com/p/olauncher-minimal-af-launcher?utm_source=github)** page in the Olauncher settings for a complete list of features and **FAQs**.

##

License: [GNU GPLv3](https://www.gnu.org/licenses/gpl-3.0.en.html)

Developer: [@tanujnotes](https://x.com/tanujnotes)

##

### Other apps from team Olauncher:

- [Pro Launcher](https://play.google.com/store/apps/details?id=app.prolauncher) - Pro version of Olauncher with extra features like widgets, weather, folders, etc.

- [Note to Self](https://play.google.com/store/apps/details?id=com.makenotetoself) - Free and [open source](https://github.com/jeerovan/ntsapp) notes app with chat like interface and end-to-end encryption.

- [Pentastic](https://play.google.com/store/apps/details?id=app.pentastic) - Free and [open source](https://github.com/tanujnotes/Pentastic). A minimal tasks, notes and reminders app.

- [Supernova](https://github.com/tanujnotes/Supernova) - Free and [open source](https://github.com/tanujnotes/Supernova) alternative of Nova Launcher.

##

Thank you!
