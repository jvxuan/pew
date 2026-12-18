# APKPure 上架提交单 · PEW v3.82

> 你负责在 APKPure 控制台点上传与提交，这份单子把每个字段该填什么、传哪个文件、审核注意点全部列好，照着抄即可。
> 生成时间：2026-12-19 ｜ 版本：3.82（versionCode 382）

## 0. 先确认两件事

1. **包名占用**：在 APKPure 搜索 `com.yizhizuo.app` 或 `PEW`。若已有人占了这个包名，用控制台的 claim / 申诉流程证明所有权（拿 GitHub Release 记录 + 签名指纹作为证据）。
2. **账号**：APKPure Developer Console 需邮箱验证；提交前把开发者名、联系邮箱、官网/GitHub 填好，审核会看。

## 1. 上传文件（只要这一个）

| 项 | 值 |
| --- | --- |
| 文件 | `PEW-release-v3.82.apk`（项目根目录） |
| 大小 | 5,661,489 字节 |
| SHA-256 | `ea3e95ad3b46e6c8f36ccac68dfec3c6aa7c18cbe28988b2f78575b45919d812` |
| versionCode | 382 |
| versionName | 3.82 |
| 包名 | `com.yizhizuo.app` |
| 签名 | release，CN=PEW，v1+v2 方案 |
| 证书 SHA-256 | `cf36628edbb7dd7c22d21b24a7a07520aa7e63793fa0e9d78d081d3a7704e74e` |
| minSdk / targetSdk | 21（Android 5.0）/ 34 |
| 权限 | 仅 `android.permission.INTERNET` |
| Release 链接 | https://github.com/jvxuan/pew/releases/tag/v3.82 |

APKPure 拒绝 debug 签名包；这一版是 release 签名，证书与历史版本完全一致，后续升级不会出现签名冲突。

## 2. 应用信息字段

| 控制台字段 | 直接填 |
| --- | --- |
| App name | PEW |
| Package name | `com.yizhizuo.app` |
| Category | Productivity（备选 Tools） |
| Content rating | Everyone |
| Supported languages | English, Simplified Chinese, Traditional Chinese |
| Developer name | JV（独立开发者） |
| Contact / support | jvxuan@gmail.com · https://github.com/jvxuan/pew/issues |
| Privacy policy URL | https://jvxuan.github.io/pew/privacy-en.html |
| Website / source | https://github.com/jvxuan/pew |
| Contains ads | No |
| In-app purchases | No（赞助页是外部链接，不产生应用内交易） |
| Data collected | Anonymous usage statistics only (opt-out in Settings); no item text, page visits, or item counts; records stay on device |

## 3. 文案（中英通用）

**先判断后台字段：**
- 后台分别提供英文 / 中文语言位：英文填 `listing-en.md`，中文填 `../listing.md`。
- 后台只有单一名称 / 描述 / 更新说明框：直接粘贴 `listing-bilingual.md` 合并稿（英文在上、中文在下）。
- 应用内置三语由 APK 资源自动识别为 Languages，后台无需另填应用内翻译。

**Short description**
EN: Simple offline to-do and notes for payments, tasks and work follow-ups.
中文: 轻量离线待办与记录，支付、执行、工作三板块独立管理。

**Full description**（完整版见 `listing-en.md` / `listing-bilingual.md`，可直接复制整段）

PEW is a lightweight to-do and notes tool for personal organization. It keeps three separate sections so you can sort everyday items, work follow-ups and personal payments without mixing them up.

**What's new（3.82）**
- Fixed: tapping a record inside a specific category now opens the editor (recycled rows no longer swallow body taps).
- Earlier: bottom-sheet title row shortened (48dp → 40dp) with tighter gap to content; header divider removed from category picker / nav-order / category-manager; drag handle downward dismisses a sheet; overview right chevron flush to the card edge; count badge solid brand-yellow; whole overview row taps open the category; category name in brand yellow; completed records show title only; sidebar dark-gray selected pill; language preference persists; each tab remembers its last category.

## 4. 图像素材

| 用途 | 文件 | 规格 |
| --- | --- | --- |
| 应用图标 | `store-myapp/icon-512.png` | 512×512 PNG，与 APK 内 launcher 同一设计（黑底圆角方 + 左右两个白点 + 中间主色黄竖线） |
| Banner | `store-myapp/apkpure/banner-1024x500.png` | 1024×500 PNG，黑底 + PEW 图标 + 主色黄下划线 + 繁体副标 |
| 截图 1 | `store-myapp/apkpure/screenshots-en/01-pay-list.png` | 1080×1920 |
| 截图 2 | `.../02-execute-list.png` | 1080×1920 |
| 截图 3 | `.../03-work-list.png` | 1080×1920 |
| 截图 4 | `.../04-categories.png` | 1080×1920 |
| 截图 5 | `.../05-settings.png` | 1080×1920 |

> ⚠️ 现有截图取自旧版界面（v2.75/2.76 渲染），与 v3.82 的卡片边框、分类位置、设置行图标、配色已有差异；提审前建议用 v3.82 真机/模拟器重拍中英各 5 张，再按下面顺序上传。

中文截图同结构在 `store-myapp/screenshots/`，若控制台支持按语言上传截图，中文条目用这套。

截图顺序建议：支付列表 → 执行列表 → 工作列表 → 分类管理 → 设置。前两张展示核心列表，第三张证明板块独立，第四张展示分类与排序卖点。

## 5. 权限与合规声明（审核问到时照抄）

- 只申请 INTERNET：用于匿名使用统计上报（可在设置中退出）与赞助页外链跳转。
- 不读取通讯录、相册、文件、位置、麦克风、设备标识；无定位/相机/存储/推送权限。
- 无推送、崩溃上报、广告 SDK；匿名统计不含条目文字、页面访问或条目数量，可关闭。
- 赞助页含 PayPal.me、Ko-fi 外链，跳转后由第三方页面及其隐私政策约束。
- 数据保存在本机数据库，卸载即清除；用户可自行导出/导入 JSON 备份。

## 6. 提交后

- 审核通常 24–72 小时，会做恶意软件扫描与内容合规检查。
- 通过后回到 GitHub 把 Release 说明里的 APKPure 链接补上（可选）。
- 之后每次版本更新：只换 APK、改 versionCode、更新 What's new，证书不要换。
