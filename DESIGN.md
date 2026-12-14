# 心飞公寓设计规范

适用范围：`itxinfei-apartment-admin`（管理端，Vue 3.3 + Element Plus 2.3.7 + Vite 4）。
租客端 `itxinfei-apartment-house-h5` 按移动端屏幕约束单独处理，不套用本规范的布局条款。

## 1. 定位

房源、合同、账单、报修的运营控制台。使用者是公寓管家与财务，日常在"房态盘 → 合同 → 账单核销"之间跳转。

设计优先级：

1. 房态一眼可读，空置/在租/维修的区分不靠文字猜。
2. 金额、日期、租期在同一列内对齐，避免逐行比对。
3. 逾期、欠费、退租这类不可逆或影响收款的动作用色可辨识。

## 2. 令牌现状

本仓**尚未建立独立令牌层**：`src/styles/theme.scss` 只消费 `--el-color-primary`，没有自己的 `--xf-*` 变量。因此当前以 Element Plus 变量为真源，页面统一写 `var(--el-*)`，不再另起一套。

| 语义 | 变量 | 来源 |
| --- | --- | --- |
| 品牌主色 | `var(--el-color-primary)`（默认 `#409EFF`） | Element Plus 默认，`src/styles/theme.scss` 引用 |
| 主色浅底 | `var(--el-color-primary-light-9)` | 菜单选中、标签底 |
| 成功 / 警告 / 危险 | `var(--el-color-success/warning/danger)` | 状态标签、金额异常 |
| 正文 / 次要 / 占位 | `var(--el-text-color-primary/regular/placeholder)` | 表格、表单 |
| 页面底 / 卡片面 | `var(--el-bg-color-page)` / `var(--el-bg-color)` | 布局与面板 |
| 分割线 | `var(--el-border-color-light)` | 表格、面板 |
| 圆角 | `var(--el-border-radius-base)`（4） | 按钮、输入、标签 |
| 控件高度 | `var(--el-component-size)`（32） | 表格上方工具栏 |

后续若要做品牌化，新建 `src/styles/tokens.scss` 一次性覆盖 `--el-color-primary` 及其 light/dark 变体，页面不改；不允许在页面里逐个写色值。

## 3. 间距与字号

- 间距 4 的倍数：面板内边距 12，面板之间 12，工具栏控件间距 8，表单行距 16。
- 字号：页面标题 16/24，面板标题 14/22，正文 13/20，辅助 12/18，金额 16/24（`font-variant-numeric: tabular-nums`）。
- 不使用 28/32 以上字号；看板数值不超过 24。

## 4. 组件约定

- 页面骨架：`筛选面板 → 表格面板 → 详情抽屉`。标题由布局顶栏承担，页面内不加重复大标题。
- 表格默认 `size="small"`、`border`；列宽用 `min-width`，末列给操作按钮留足空间；房号、租客、金额、租期、状态、操作六类信息不拆成独立小列堆叠。
- 新建/编辑走弹窗，宽度 560–640；退租、作废合同走二次确认，按钮 `type="danger"`。
- 状态文案全站唯一：空置 / 在租 / 待退租 / 维修中 / 已退租；金额状态：未出账 / 待收 / 已收 / 逾期。
- 空态用 `el-empty` 并给出下一步动作，不写"暂无数据"终结。

## 5. 禁止

- 页面写裸色值、裸 px 间距、内联 `style="..."`。
- 新增 `:deep()` 穿透与 `!important`；组件不满足就在项目内包一层。
- 渐变按钮、毛玻璃、emoji 当图标、卡片套卡片超过两层。
- 金额与日期做左对齐以外的花式排版。

## 6. 验收

1. `npm run build` 通过。
2. 目视 1440×900 与 1280×800：房态盘、合同列表、账单列表三页均无横向溢出（`document.body.scrollWidth <= innerWidth`）。
3. 列表页具备加载、空、错误、超长文本、多数据分页五态。
4. 金额列使用等宽数字，任意两行小数点对齐。