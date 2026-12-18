# PEW — 輕量待辦與記事 App / Lightweight to-do & notes app

**繁中**：PEW 是一款輕量待辦與記事工具，支付／執行／工作三個板塊獨立管理，數據預設保留在本機、離線可用，支援簡體中文、繁體中文與英文。

**English**: PEW is a lightweight to-do and notes app. Pay, execute and work follow-ups are kept in three separate sections; data stays on the device by default, offline-ready, with Simplified Chinese, Traditional Chinese and English built in.

PEW 取自底部导航英文首字母：**P**ay（支付）/ **E**xecute（执行）/ **W**ork（工作）。
一个移动端优先的记事应用，原生 HTML / CSS / JavaScript 单文件方案与 Android 原生工程并存于本仓。

## 特性

- **三表独立**：执行（便签）、工作（工作表）、支付（待办）三套数据互不串扰，各自带独立分类体系。
- **分类与总览**：侧栏分类筛选；总览按分类分组、每类只取首条，单分类下展示全部记录并高亮第一条。
- **简 / 繁 / 英三语**：内置简体中文、繁体中文、英文切换，静态文案随语言回填。
- **本地存储 + 备份**：数据存浏览器 `localStorage`；设置页支持导出 / 导入 JSON 备份（纯前端，无自动云同步）。
- **极简中性 UI**：黑白灰配色，卡片式列表；导航图标为线性描边（未选中）+ 黑色实心主体配白色镂空细节（选中，微信式）双态切换。
- **单文件自包含**：CSS / JS 全部内联在一个 HTML 文件内，到手即用。

## 快速开始

直接用浏览器打开 `notes-app/index.html`，或起一个静态服务：

```bash
cd notes-app
python3 -m http.server 8011
# 浏览器访问 http://127.0.0.1:8011/index.html
```

## 下载 Android APK

安装包在 Releases 发布，版本号、签名与更新说明以最新 Release 页面为准：

- [最新 Release 页面](https://github.com/jvxuan/pew/releases/latest)

> 原生安卓安装包，数据默认保存在本机；首次安装若提示「未知来源」，按系统提示允许即可。

## 赞助支持

感谢你使用 PEW，若觉得有帮助，欢迎请作者喝杯咖啡 ☕。

| 微信 | 支付宝 |
| --- | --- |
| <img src="docs/sponsor/wechat-qr.png" width="160" alt="微信收款码" /> | <img src="docs/sponsor/alipay-qr.png" width="160" alt="支付宝收款码" /> |

**国际渠道**（海外或不便扫码时可用，点击直达）：

| 通道 | 链接 |
| --- | --- |
| PayPal | [paypal.me/jvxuan](https://paypal.me/jvxuan) |
| Ko-fi | [ko-fi.com/jvxuan](https://ko-fi.com/jvxuan) |

> 加密钱包通道暂未开放，App 内「国际」标签页会按配置自动显示可用的渠道。

## 目录结构

```
.
├── notes-app/
│   ├── index.html          # 线上主产品：纯前端单文件（入口，所有样式与逻辑内联）
│   ├── server.py             # 早期全栈原型（Python http.server + SQLite，参考保留，未上线）
│   ├── static/               # 原型前端静态文件
│   ├── data/                 # 原型 SQLite 数据库（运行时生成，已 gitignore）
│   └── README.md             # 早期原型说明
├── docs/sponsor/             # README 赞助展示用收款码图片
└── apk-shell/                # Android 离线壳工程（MainActivity 加载 assets/index.html）
```

## 技术说明

- 纯前端 `modern_html` 产物，数据仅保存在当前浏览器本地；更换设备或清理缓存不会自动迁移，需通过设置页导出备份再导入。
- 早期 `server.py` 全栈原型仅作历史参考，与线上单文件版的数据结构、界面逻辑不一致。
- `apk-shell/` 为离线壳工程，构建时把 `notes-app/index.html` 复制进 `assets/` 一并打进 APK；构建产物、签名密钥与 `.apk` 包均已排除出版本库。

## 版本

版本号集中在 `index.html` 内的 `APP_VERSION` 常量，关于页由 `APP_NAME` / `APP_VERSION` 渲染。
