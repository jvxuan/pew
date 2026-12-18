# APKPure Submission Materials · PEW

> Package: `com.yizhizuo.app` ｜ Channel: APKPure developer console (international)
> Prepared for the APKPure Developer Console; fields marked **[TBD]** require your account/ownership details.

## Basic info

| Console field | Value |
| --- | --- |
| App name | PEW |
| Package name | `com.yizhizuo.app` |
| Category | Productivity (fallback: Tools) |
| Content rating | Everyone |
| Supported languages | English, Simplified Chinese, Traditional Chinese |
| Android version | Min SDK 21 (Android 5.0), target SDK 34 |
| App icon | `../icon-512.png` (512×512 PNG) |
| Screenshots | `screenshots-en/01-pay-list.png` … `05-settings.png` (1080×1920 PNG) |
| Permissions | Internet access only |
| Third-party SDKs | None (no analytics, push, crash, or ad SDK) |
| Developer | JV (independent developer) |

## Author / developer

JV is an independent developer building native utility apps. He designs, builds and ships PEW, WCT and LTW on his own, all written in Kotlin with the View system, localized in three languages and held to one shared UI standard.

- Email: jvxuan@gmail.com
- GitHub: https://github.com/jvxuan

## Short description (tagline)

Simple offline to-do and notes for payments, tasks and work follow-ups.

## Full description

PEW is a lightweight to-do and notes tool for personal organization. It keeps three separate sections so you can sort everyday items, work follow-ups and personal payments without mixing them up.

**What you can do**
- **Three sections**: Execute notes, Work records, and Pay todos, each with its own list.
- **Categories**: Group records by Life, Personal, Family, Company, Finance, Work, or your own custom categories; rename and reorder them.
- **Trash bin**: Deleted records are kept in the trash and can be restored or removed permanently.
- **Local-first**: No account required. Your records stay on your device by default and are not uploaded to a server.
- **Backup & restore**: Export everything to a JSON file in your downloads, or import a backup to restore.
- **Three languages**: Switch between English, Simplified Chinese and Traditional Chinese inside the app.
- **Clean layout**: Simple card-based interface focused on browsing, checking off items and quick notes.

**Permissions & privacy**
- The app only requests network access to send anonymous usage statistics (opt-out in Settings) and to open external sponsor links.
- It does not read your contacts, photos, files, location, microphone or device identifiers.
- It includes anonymous usage statistics that you can turn off in Settings, and no push, crash-reporting or advertising SDK.
- The sponsor page includes external links to third-party services (PayPal, Ko-fi); those pages are governed by their own privacy policies.

## What's new (current version 3.81 / versionCode 381)

- Drag the center handle of a bottom sheet downward to dismiss it; the panel follows the drag, closes past the threshold, and springs back if released early.
- Streamlined sheet headers: the handle sits on its own minimal row, title row shortened to 40dp, and the gap to the content tightened.
- Header divider removed from the category picker, nav-order, and category-manager sheets.
- Earlier: overview cards show each category's unfinished-record count with a chevron; tapping the category header opens it directly; category name in brand yellow; completed records show title only; language preference persists; each tab remembers its last sidebar category; About page can check for updates; empty-category placeholder outline icon; refined bottom navigation icons and trash filter chips.

## Store links

| Field | Value |
| --- | --- |
| Privacy policy URL | https://jvxuan.github.io/pew/privacy-en.html |
| Source / release page | https://github.com/jvxuan/pew/releases/tag/v3.81 |
| APK to upload | `../../PEW-release-v3.81.apk` (versionCode 381, release-signed, CN=PEW) |

## Permissions declaration (for the console)

| Permission | Purpose |
| --- | --- |
| Internet (`INTERNET`) | Anonymous usage analytics (opt-out in settings) and external sponsor links |

No location, camera, storage/photo read, contacts, microphone, sensor, or push permissions are requested.

## Ownership / account notes

- Register an APKPure Developer Console account and verify your email.
- You can either claim the app by package name (`com.yizhizuo.app`) or add a new application with that name and package.
- APKPure may request proof of ownership (developer account on other stores, social profile, or release records). Keep the GitHub repo / other store listings ready if asked.
- Upload a **release-signed** APK/XAPK (up to 2 GB). APKPure declines APKs signed with a debug certificate, and signature must stay consistent across updates.
- Review typically takes 24–72 hours; the APK is scanned for malware and checked against content guidelines before publication.
