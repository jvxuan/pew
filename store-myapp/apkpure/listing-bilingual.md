# APKPure 中英通用 · 合并填写稿（单描述框时使用）

> 适用：APKPure 控制台只提供一套名称 / 描述 / 更新说明字段时，把英文段放前、中文段放后，一次粘贴即中英通用。
> 若后台分别提供英文 / 中文语言位：英文用 `listing-en.md`，中文用 `../listing.md`，不要用本合并稿。
> 应用内置三语（简中 `values` / 繁中 `values-zh-rTW` / 英文 `values-en`）由 APK 资源自动识别为 Languages，后台无需另填翻译。

## 1. 应用名称 / App name

PEW

## 2. 一句话简介 / Short description

**EN**: Simple offline to-do and notes for payments, tasks and work follow-ups.

**中文**: 轻量离线待办与记录，支付、执行、工作三板块独立管理。

## 3. 完整描述 / Full description

### English

PEW is a lightweight to-do and notes tool for personal organization. It keeps three separate sections so you can sort everyday items, work follow-ups and personal payments without mixing them up.

**What you can do**
- **Three sections**: Execute notes, Work records, and Pay todos, each with its own list.
- **Categories**: Group records by Life, Personal, Family, Company, Finance, Work, or your own custom categories; rename and reorder them.
- **Trash bin**: Deleted records are kept in the trash and can be restored or removed permanently.
- **Local-first**: No account required. Your records stay on your device by default and are not uploaded to a server.
- **Backup & restore**: Export everything to a JSON file, or import a backup to restore.
- **Three languages**: Switch between English, Simplified Chinese and Traditional Chinese inside the app.
- **Clean layout**: Simple card-based interface focused on browsing, checking off items and quick notes.

### 中文

PEW 是一款轻量的待办与记录工具，面向个人日常整理，内置执行笔记、工作记录、支付待办三个独立板块，方便把日常事项、工作跟进和个人开销分开管理。

**主要功能**
- **三板块独立**：执行（便签）、工作（工作表）、支付（待办）三套数据互不串扰，各自带分类体系。
- **分类管理**：可按生活、个人、家庭、公司、财务、工作等类别归类，支持自定义分类名称与排序。
- **回收站**：删除的记录可恢复或彻底清除。
- **本地优先**：不注册账号、不上传云端；支持导出 / 导入 JSON 备份。
- **三语切换**：内置简体中文、繁体中文、英文。
- **简洁卡片 UI**：列表浏览、勾选完成、快速记录为主。

## 4. 更新说明 / What's new（v3.81）

### English

- Drag the center handle of a bottom sheet downward to dismiss it; the panel follows the drag, closes past the threshold, and springs back if released early.
- Streamlined the sheet headers: handle on its own minimal row, title row shortened, and the gap to the content tightened across all four sheets.
- Header divider removed from the category picker, nav-order, and category-manager sheets.
- Overview cards show each category's unfinished-record count; tapping a category header opens it directly.
- Category names highlighted in brand yellow; completed records show title only; sidebar selected state darkens for clearer contrast.
- Language preference persists after restart; each tab remembers its last category; About page can check for updates.

### 中文

- 下拉抽屉中央拉柄即可关闭抽屉，面板跟随手势，松手过阈值关闭、否则回弹。
- 四个底部抽屉标题行与下方间距收紧，拉柄独立成行。
- 分类选择、导航排序、分类管理三个抽屉去掉头部分隔线。
- 总览卡片显示各分类未完成数量，点分类标题直接进入对应分类。
- 分类名主色高亮，已完成条目只显示标题；侧栏选中态加深对比。
- 语言偏好重启保留；各标签页记住上次分类；关于页可检查更新。

## 5. 开发者 / Author

**EN**: JV, an independent developer building native utility apps. Designs, builds and ships PEW, WCT and LTW on his own, in Kotlin with the View system, localized in three languages.

**中文**: JV，独立开发者。独立完成 PEW、WCT、LTW 三款工具应用的产品设计、界面与原生实现，统一采用 Kotlin 与 View 体系，支持三语。

- Email: jvxuan@gmail.com
- GitHub: https://github.com/jvxuan

## 6. 权限与隐私（后台申报时照填）

- Only Internet (`INTERNET`) permission: opt-out anonymous usage statistics and external sponsor links.
- 仅申请网络权限：可在设置中退出的匿名使用统计与赞助页外链跳转。
- No contacts, camera, storage/photo read, location, microphone, sensor, or push permissions; no analytics/push/crash/ad SDK.
- 不读取通讯录、相册、文件、定位、麦克风或设备标识；无推送、崩溃上报、广告 SDK。
