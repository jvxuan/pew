# **PEW —**<br>**Lightweight to-do & notes app / 輕量待辦與記事應用**

PEW is a lightweight to-do and notes app: Pay, Execute and Work are kept in three separate sections.<br>
Data stays on the device by default and works offline, with 24 languages built in: English, Simplified Chinese, Traditional Chinese, Japanese, Korean, Spanish, French, German, Portuguese (Brazil), Russian, Italian, Indonesian, Vietnamese, Thai, Malay, Hindi, Bengali, Urdu, Arabic, Turkish, Dutch, Polish, Swedish and Ukrainian.<br>
PEW 是一款輕量待辦與記事工具，支付／執行／工作三個板塊獨立管理，數據預設保留在本機、離線可用，支援簡體中文、繁體中文、英文、日文、韓文、西班牙文、法文、德文、巴西葡文、俄文、義大利文、印尼文、越南文、泰文、馬來文、印地文、孟加拉文、烏爾都文、阿拉伯文、土耳其文、荷蘭文、波蘭文、瑞典文、烏克蘭文。

> Name: PEW = **P**ay / **E**xecute / **W**ork, the three bottom-nav sections.<br>
> 名稱：PEW = **P**ay / **E**xecute / **W**ork，對應底部導航三個板塊。

## Features / 功能

**Three separate sections** — Pay todos, Execute notes, Work records; each keeps its own categories and list.<br>
**三個獨立板塊** — 支付待辦、執行記事、工作記錄，各自擁有分類與列表。

**Categories & overview** — filter from the sidebar; group by category, customize names and order.<br>
**分類與總覽** — 側欄篩選分類，按分類分組，可自訂名稱與排序。

**Trash bin** — deleted records are kept in the trash and can be restored or removed permanently.<br>
**回收站** — 刪除的記錄進回收站，可還原或徹底清除。

**Local-first** — no account required; records stay on the device. Export / import a JSON backup in settings.<br>
**本地優先** — 免註冊，記錄保留在本機；可在設定頁匯出 / 匯入 JSON 備份。

**24 languages** — English, Simplified Chinese, Traditional Chinese, Japanese, Korean, Spanish, French, German, Portuguese (Brazil), Russian, Italian, Indonesian, Vietnamese, Thai, Malay, Hindi, Bengali, Urdu, Arabic, Turkish, Dutch, Polish, Swedish and Ukrainian, switchable in-app.<br>
**二十四語切換** — 內建簡體中文、繁體中文、英文、日文、韓文、西班牙文、法文、德文、巴西葡文、俄文、義大利文、印尼文、越南文、泰文、馬來文、印地文、孟加拉文、烏爾都文、阿拉伯文、土耳其文、荷蘭文、波蘭文、瑞典文、烏克蘭文。

**Clean card UI** — neutral black / gray palette, card-based lists, simple check-and-browse flow.<br>
**簡潔卡片介面** — 中性黑灰配色，卡片式列表，勾選與瀏覽流程簡單。

## Android app / 原生應用

Native project: `pew-native/` — Kotlin + View system, Room local storage, Coroutines/Flow.<br>
原生工程：`pew-native/` — Kotlin + View 體系，Room 本地存儲，Coroutines/Flow。

Package `com.yizhizuo.app`, minSdk 21 (Android 5.0), targetSdk 34.<br>
包名 `com.yizhizuo.app`，minSdk 21（Android 5.0），targetSdk 34。

Install the release build from the latest Release page:<br>
安裝正式包請到最新 Release 頁面：

[Latest release](https://github.com/jvxuan/pew/releases/latest)

> On first install, allow installs from the chosen source if the system prompts you.<br>
> 首次安裝時，若系統提示，請允許來自該來源的安裝。

## Web version / 網頁版本

A single-file web build lives in `notes-app/`; open `notes-app/index.html` directly, or serve it locally:<br>
單文件網頁版位於 `notes-app/`；可直接打開 `index.html`，或在本地啟動服務：

```bash
cd notes-app
python3 -m http.server 8011
# then open http://127.0.0.1:8011/index.html
# 然後打開 http://127.0.0.1:8011/index.html
```

## Repository structure / 倉庫結構

```
.
├── pew-native/        # Android native app (Kotlin + View + Room)
                       # Android 原生應用
├── notes-app/         # Single-file web version (HTML / CSS / JS inline)
                       # 單文件網頁版
├── apk-shell/         # Legacy WebView shell, kept for reference
                       # 舊版 WebView 殼，僅供參考
├── docs/sponsor/      # Sponsor QR images
                       # 贊助二維碼
├── store-myapp/       # Store listing materials (zh / en)
                       # 商店物料（中／英）
└── analytics/         # Anonymous usage probe configuration
                       # 匿名統計探針配置
```

## Privacy & backup / 隱私與備份

Data is stored locally; no account, no automatic cloud sync. Switching devices or clearing data does not migrate records — export a JSON backup first and import it on the other side.<br>
資料存在本機，無註冊、無自動雲同步；更換裝置或清除資料不會遷移記錄，請先匯出 JSON 備份，再在另一邊匯入。

The app only requests network access: opt-out anonymous usage stats and external sponsor links. It does not read contacts, photos, files, location, microphone or device identifiers, and ships no push, crash-reporting or ad SDK.<br>
僅申請網路權限，用於可退出的匿名統計與贊助外鏈；不讀取通訊錄、相簿、檔案、定位、麥克風或設備標識，不含推送、崩潰收集或廣告 SDK。

## Sponsor / 贊助

If PEW helps you out, a coffee is appreciated ☕.<br>
如果 PEW 對你有幫助，歡迎請杯咖啡。

| PayPal | Ko-fi | 微信 WeChat | 支付宝 Alipay |
| --- | --- | --- | --- |
| [paypal.me/jvxuan](https://paypal.me/jvxuan) | [ko-fi.com/jvxuan](https://ko-fi.com/jvxuan) | <img src="docs/sponsor/wechat-qr.png" width="140" alt="WeChat QR" /> | <img src="docs/sponsor/alipay-qr.png" width="140" alt="Alipay QR" /> |
