# PEW — 輕量待辦與記事 App / Lightweight to-do & notes app

**繁中**：PEW 是一款輕量待辦與記事工具，支付／執行／工作三個板塊獨立管理，數據預設保留在本機、離線可用，支援簡體中文、繁體中文與英文。

**English**: PEW is a lightweight to-do and notes app. Pay, execute and work follow-ups are kept in three separate sections; data stays on the device by default, offline-ready, with Simplified Chinese, Traditional Chinese and English built in.

> Name: PEW = **P**ay / **E**xecute / **W**ork, the three bottom-nav sections.

## Features

- **Three separate sections** — Pay todos, Execute notes, Work records; each keeps its own categories and list.
- **Categories & overview** — filter from the sidebar; group by category, customize names and order.
- **Trash bin** — deleted records are kept in the trash and can be restored or removed permanently.
- **Local-first** — no account required; records stay on the device. Export / import a JSON backup in settings.
- **Three languages** — Simplified Chinese, Traditional Chinese, English, switchable in-app.
- **Clean card UI** — neutral black / gray palette, card-based lists, simple check-and-browse flow.

## Android app

- Native project: `pew-native/` — Kotlin + View system, Room local storage, Coroutines/Flow.
- Package `com.yizhizuo.app`, minSdk 21 (Android 5.0), targetSdk 34.
- Install the release build from the latest Release page:

- [Latest release](https://github.com/jvxuan/pew/releases/latest)

> On first install, allow installs from the chosen source if the system prompts you.

## Web version

A single-file web build lives in `notes-app/`; open `notes-app/index.html` directly, or serve it locally:

```bash
cd notes-app
python3 -m http.server 8011
# then open http://127.0.0.1:8011/index.html
```

## Repository structure

```
.
├── pew-native/        # Android native app (Kotlin + View + Room)
├── notes-app/         # Single-file web version (HTML / CSS / JS inline)
├── apk-shell/         # Legacy WebView shell, kept for reference
├── docs/sponsor/      # Sponsor QR images
├── store-myapp/       # Store listing materials (zh / en)
└── analytics/         # Anonymous usage probe configuration
```

## Privacy & backup

- Data is stored locally; no account, no automatic cloud sync. Switching devices or clearing data does not migrate records — export a JSON backup first and import it on the other side.
- The app only requests network access: opt-out anonymous usage stats and external sponsor links. It does not read contacts, photos, files, location, microphone or device identifiers, and ships no push, crash-reporting or ad SDK.

## Sponsor

If PEW helps you out, a coffee is appreciated ☕.

**International**

| Channel | Link |
| --- | --- |
| PayPal | [paypal.me/jvxuan](https://paypal.me/jvxuan) |
| Ko-fi | [ko-fi.com/jvxuan](https://ko-fi.com/jvxuan) |

**WeChat / Alipay**

| 微信 WeChat | 支付宝 Alipay |
| --- | --- |
| <img src="docs/sponsor/wechat-qr.png" width="160" alt="WeChat QR" /> | <img src="docs/sponsor/alipay-qr.png" width="160" alt="Alipay QR" /> |

## 繁中說明

PEW 是輕量待辦與記事工具，分支付、執行、工作三個板塊，各自帶分類；側欄可篩選分類，支援自訂分類名稱與排序；刪除的記錄進回收站，可還原或徹底清除。數據預設存在本機、免註冊，可在設定頁匯出 / 匯入 JSON 備份；內建簡中、繁中、英文三語切換。

- Android 原生工程：`pew-native/`（Kotlin + View + Room），安裝包見 Releases 最新版。
- Web 單文件版本：`notes-app/`，瀏覽器打開 `index.html` 即可。
- 僅申請網路權限（可退出的匿名統計與贊助外鏈），不讀取通訊錄、相簿、定位、麥克風或設備標識，無推送 / 崩潰 / 廣告 SDK。
