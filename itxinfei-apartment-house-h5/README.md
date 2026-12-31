# 心飞公寓 · 租客端 H5

心飞公寓的租客移动端 H5，覆盖找房、房源与公寓详情、看房预约、租约管理、浏览历史。技术栈 Vue 3 + Vite + TypeScript + Vant + Pinia + 高德地图 JSAPI。

仓库总览、架构、启动步骤、界面演示与商业交付见根目录 [README](../README.md)。

## 环境要求

Node.js >= 16（建议 24.16.0，与仓库根 `.nvmrc` 一致），包管理器 pnpm。

## 本地运行

```bash
pnpm install
pnpm dev
```

生产构建执行 `pnpm build`，产物在 `dist/`。接口代理目标取自环境变量 `VITE_APP_BASE_URL`，配置见 `vite.config.*`；本地联调时指向后端 `web-app` 服务地址。

## 归属说明

本工程搭建初期参考了公开的 Vue3 H5 开源模板，业务代码、品牌资产与租赁页面均为心飞自有；上游来源与许可说明统一见根 README 的「上游来源与归属」一节。
