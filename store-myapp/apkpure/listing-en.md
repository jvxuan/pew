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

## What's new (current version 3.68 / versionCode 368)

- Overview cards now show each category's unfinished-record count next to its name with a chevron; tapping the category header opens that category directly.
- Fix: the "Check for updates" button no longer flashes to a white background when tapped; repeated taps during the check are guarded.
- Language preference now persists through a synchronous local store: switching a chip refreshes the settings page in place and stays on the settings pane; cold start restores the saved interface language, and the selected chip and UI text stay in sync.
- Each tab now remembers its last sidebar category; switching to another tab and back restores the same category instead of resetting to All.
- About page: tap the "Check for updates" button to compare against the latest GitHub release; up to date shows a gray centered note, a newer version shows the clickable release link.
- Empty-category placeholder now shows a light outline icon above the text; placeholder text and the update status note are horizontally centered.
- About page adds the author avatar and a contact email (tap to open mail).
- Earlier: language picker highlights the current selection; navigation order move animation matches the category manager; category reorder yellow highlight fade; refined bottom navigation icons and trash filter chips.

## Store links

| Field | Value |
| --- | --- |
| Privacy policy URL | https://jvxuan.github.io/pew/privacy-en.html |
| Source / release page | https://github.com/jvxuan/pew/releases/tag/v3.68 |
| APK to upload | `../../PEW-release-v3.68.apk` (versionCode 368, release-signed, CN=PEW) |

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
