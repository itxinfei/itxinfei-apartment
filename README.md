<p align="center"><img src="docs/brand/banner.png" alt="心飞公寓 · ITXINFEI APARTMENT" width="100%"/></p>

<h1 align="center">心飞公寓</h1>

<p align="center">
  <b>公寓租赁与管家管理平台：租客移动端找房 / 看房 / 租约全链路，运营后台统一管理房源、租赁与用户，管家端移动作业</b><br/>
  5 个 Maven 模块（web 下 admin / app 两个启动服务）+ 运营后台 Vue3 与租客 H5 两个前端，Spring Boot 4.0.10 + JDK 25 + MyBatis-Plus 3.5.18.1
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei-apartment.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-apartment.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-apartment.pages.dev/demo/app/"><b>📱 租客端演示</b></a> ·
  <a href="https://itxinfei-apartment.pages.dev/demo/butler/"><b>🧑‍💼 管家端演示</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-apartment.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-apartment.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-apartment.pages.dev/demo/app/"><b>📱 租客端演示</b></a> ·
  <a href="https://itxinfei-apartment.pages.dev/demo/butler/"><b>🧑‍💼 管家端演示</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-apartment" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-apartment" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-apartment/releases">版本发布</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-apartment/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-apartment/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-apartment/members"><img src="https://gitee.com/itxinfei/itxinfei-apartment/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/JDK-25-brightgreen" alt="Java 25"/>
  <img src="https://img.shields.io/badge/Spring%20Boot-4.0.10-blueviolet" alt="Spring Boot 4.0.10"/>
  <img src="https://img.shields.io/badge/MyBatis%20Plus-3.5.18.1-green" alt="MyBatis-Plus 3.5.18.1"/>
  <img src="https://img.shields.io/badge/license-AGPL--3.0-blue" alt="License AGPL-3.0"/>
</p>

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>演示站为静态 mock 数据，不连接真实后端与支付；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），运营后台 / 租客端 / 管家端均为 <code>admin / demo123456</code> 已预填，点登录即可进入。完整后端需按「启动」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

> **⚠️ 先说清楚：克隆下来跑不起来是正常的**
>
> 本仓库只开放源码，不含建库脚本。数据库表结构与初始化数据随商业授权 / 私有化部署交付，克隆后启动连不上数据源属于预期现象，不是文件漏传。
>
> - **只想知道长什么样** → 点上面的演示地址，静态 mock 数据，不用装任何东西。
> - **要能真跑起来** → 拿预置虚拟机镜像（数据库、缓存、注册中心、消息队列全部配好，导入即用），或走私有化交付同时获取建库脚本。
> - **只想读代码、看架构** → 完全不受影响。
>
> 联系方式见文末。

## 60 秒看懂

公寓租赁的核心链路是「找房 → 看房预约 → 签约 → 续约 / 退租」，租约在签约、已签约、已取消、已到期、退租待确认、已退租、续约待确认 7 个状态间流转。这套工程把租客移动端、运营后台和管家作业拆成清晰的前后端分离结构：后端按 common / model / web（admin、app 两个启动服务）组织，前端分别是 Element Plus 运营后台与 Vant 租客 H5，数据落 MySQL，缓存用 Redis，房源图片存 MinIO，接口文档用 Knife4j。

| 你关心的事 | 心飞公寓怎么处理 |
| --- | --- |
| 找房、预约、租约分散，用户体验割裂 | 租客 H5 把房源检索、看房预约、租约管理、浏览历史收进一条链路 |
| 房源、租赁、用户管理分散 | 运营后台统一管理公寓 / 房间 / 属性 / 预约 / 租约 / 用户 / 岗位 |
| 租约状态多、流转容易乱 | 明确 7 个租约状态与签约、续约、退租流程，配套状态流转图 |
| 接口与数据库设计靠口头约定 | 仓库附带后台 / 移动端两套接口定义、28 张表的 `lease.sql` 与大量 drawio 设计图 |
| 房源图片需要对象存储 | MinIO 自建对象存储，兼容 S3 协议 |
| 想先看三端界面又不想起后端 | `docs/demo/` 静态 mock（运营后台 / 租客端 / 管家端），访问码 `itxinfei` |

> 这是一套**公寓租赁教学与二次开发工程**，不是开箱即用的生产长租平台；`docs/demo/` 为静态演示，真实租约、支付与短信需后端部署后接入，见文末[边界](#边界)。

---

## 三条主线

```text
租客主线   找房(house-h5，高德地图/筛选) → 房间/公寓详情 → 看房预约 → 签约 → 续约/退租 → 浏览历史

运营主线   admin 后台 → 公寓/房间/属性/标签/配套/杂费 → 看房预约 → 租约状态 → 租客与系统用户/岗位

工程主线   common(工具/返回体) + model(实体/DTO) + web-admin(8080) + web-app → MySQL + Redis + MinIO + Knife4j
```

以上是模块职责与调用关系的梳理。租约状态机、预约并发、图片上传与登录鉴权等运行时行为未在完整环境验证，见文末[边界](#边界)。

---

## 关键数字

| 指标 | 结果 | 口径 |
| --- | --- | --- |
| Maven 模块 | **5 个** | 根 `pom.xml` 聚合 common / model / web，web 下嵌套 web-admin、web-app（2026-12-19 实测） |
| 启动服务 | **2 个** | `AdminWebApplication`（web-admin，8080）、`AppWebApplication`（web-app） |
| Java 源文件 | **302 个** | 不含 `target/`，2026-12-19 实测 |
| Controller / Mapper | **25 个 / 54 个** | `*Controller.java` 与 `*Mapper.java` 实测 |
| 数据库 | **28 张表 / 5258 条 INSERT** | 根目录 `lease.sql`（508KB，含初始化数据，2026-12-19 实测） |
| 前端工程 | **2 个** | 运营后台 admin（59 个 `.vue`，Element Plus）+ 租客 H5 house-h5（23 个 `.vue`，Vant），合计 82 个 `.vue` |
| 在线演示端 | **3 个** | 运营后台 / 租客端 / 管家端，均为静态 mock |
| 技术基线 | **Boot 4.0.10 / JDK 25** | MyBatis-Plus 3.5.18.1 · MySQL · Redis · MinIO · Knife4j |
| 构建验证 | **compile 通过** | 2026-12-19 本机 `mvn -DskipTests compile` EXIT=0 |

<sub>数字来自仓库源码、`lease.sql`、`package.json` 与本机构建统计，不是性能压测数据；演示站只证明界面，不证明后端。</sub>

---

## 为什么选它

| 差异点 | 做到什么 |
| --- | --- |
| **租赁业务闭环完整** | 公寓 / 房间 / 看房预约 / 租约 / 浏览历史 / 后台用户七类核心实体，租约 7 状态流转 |
| **前后端分离、双前端** | 运营后台 Vue3 + Element Plus + ECharts + Pinia，租客 H5 Vue3 + Vant + Pinia，各自独立工程 |
| **教学资料齐全** | `docs/images/` 208 个设计 / 接口截图，`docs/origin/` 保留 drawio 源图（业务流程、ER、登录流程、部署架构等） |
| **自带建库与种子数据** | `lease.sql` 含 28 张表与 5258 条 INSERT，导入即可获得演示数据 |
| **接口文档可查** | 后端集成 Knife4j（OpenAPI），仓库文档另含后台与移动端两套接口定义 |
| **图片存储自建** | MinIO 兼容 S3，房源图片不依赖付费云 OSS |
| **附带三端可点演示** | `docs/demo/` 覆盖运营后台、租客端、管家端，不起后端就能看界面原型 |

<details>
<summary>展开：模块与前端明细</summary>

### 后端模块

| 模块 | 职责 |
| --- | --- |
| `itxinfei-apartment-common` | 通用工具、统一返回体、异常与基础配置 |
| `itxinfei-apartment-model` | 实体、DTO 与数据模型 |
| `itxinfei-apartment-web` | Web 聚合模块，下含两个启动服务 |
| `itxinfei-apartment-web/itxinfei-apartment-web-admin` | 运营后台 API（`AdminWebApplication`，端口 8080） |
| `itxinfei-apartment-web/itxinfei-apartment-web-app` | 租客移动端 API（`AppWebApplication`，端口以其 `application.yml` / 配置中心为准） |

### 前端工程

| 目录 | 包名 | 技术栈 | 说明 |
| --- | --- | --- | --- |
| `itxinfei-apartment-admin` | `itxinfei-apartment-admin` | Vue3 + Vite + Element Plus + ECharts + Pinia + 高德地图 | 运营后台，`npm run dev` |
| `itxinfei-apartment-house-h5` | `itxinfei-apartment-house-h5` | Vue3 + Vite + Vant + Pinia + 高德地图 | 租客移动端 H5，`npm run dev`（`engines.node >=16`，建议 Node 24.16.0） |

</details>

---

## 界面

> ⚠️ 以下为仓库自带静态演示站 `docs/demo/` 的 **mock 截图**（2026-12-15 用 Chrome 实拍），数据全为前端假数据，**不对接真实后端、非 192.168.20.88 运行环境**；真实房源、租约与图片需后端部署后替换。租客端与管家端暂无截图。

<table>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin.png" alt="运营后台工作台" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 工作台</b> · 房源 / 租赁 / 用户概览（mock）</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin-narrow-01.png" alt="运营后台窄屏适配" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 1024 窄屏</b> · 卡片重排</sub>
</td>
</tr>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-login.png" alt="运营后台登录页" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 登录页</b> · 演示账号预填，仅静态校验</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-portal.png" alt="演示入口页" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>演示入口页</b> · 运营 / 租客 / 管家三端卡片</sub>
</td>
</tr>
</table>

完整可点界面见[在线演示](https://itxinfei-apartment.pages.dev/demo/)。

---

## 架构

```text
接入层   运营后台 admin（Element Plus）· 租客 H5 house-h5（Vant）· 管家端（docs/demo 静态演示）
应用层   web-admin(8080) · web-app（Spring MVC + Knife4j）
支撑层   itxinfei-apartment-model（实体/DTO）· itxinfei-apartment-common（工具/返回体）
数据层   MySQL（lease.sql，28 表）· Redis（缓存/验证码）· MinIO（房源图片）
```

<p align="center"><img src="docs/apartment-architecture.svg" alt="心飞公寓分层架构" width="92%"/></p>

<details>
<summary>展开：配置与口径说明</summary>

- 运营后台服务 `web-admin` 的 `application.yml` 显式配置 `server.port: 8080`，数据源为 MySQL（HikariCP 连接池），并含 Redis（6379）配置；`web-app` 模块当前未在本地 `application.yml` 显式声明 `server.port`，实际端口以其配置文件 / 启动日志为准，同机启动两个服务时注意端口错开。
- 后端为**单体多模块工程**（无 Spring Cloud / Nacos / 网关），admin 与 app 是同一工程下的两个启动服务。
- 架构图为简化分层（接入 / 应用 / 支撑 / 公共），MySQL、Redis、MinIO 等中间件以各模块 `application.yml` 与实际部署为准。

</details>

---

## 技术栈

| 层 | 选型 |
| --- | --- |
| 后端 | JDK 25 · Spring Boot **4.0.10** · Spring MVC · MyBatis-Plus 3.5.18.1（MyBatis 增强） |
| 持久 / 缓存 / 存储 | MySQL（驱动由 Boot BOM 管理）· Redis（spring-data-redis）· MinIO 8.x（S3 兼容对象存储） |
| 接口文档 | Knife4j（OpenAPI 3，pom 中 5 处依赖） |
| 工具 | Lombok · Hutool / fastjson 等（以各模块 pom 为准） |
| 运营前端 | Vue 3 · Vite · Element Plus · ECharts · Pinia（持久化插件）· Vue Router · Axios · 高德地图 JSAPI |
| 租客前端 | Vue 3 · Vite · Vant · Pinia · Vue Router · Axios · 高德地图 JSAPI · dayjs |
| 构建与 CI | Maven 多模块 · GitHub Actions（`ci.yml` 编译 + `deploy-cf-pages.yml` 官网部署） |

<sub>版本取自根 `pom.xml`、各模块 `pom.xml` 与两个前端 `package.json` 实测（2026-12-19）；MySQL、Redis、MinIO 运行版本以部署手册与现场环境为准。</sub>

---

## 启动

**前置环境**：JDK 25、Maven 3.9+、MySQL 8.0+、Redis、MinIO（房源图片上传；不启用时图片上传功能不可用，启动日志可能出现连接告警）。前端需 Node 24.16.0（根 `.nvmrc` 已固化；house-h5 的 `engines.node >=16`，建议与心飞基线一致使用 24.16.0）。

**第 1 步：导入数据库。** 根目录 `lease.sql` 含 28 张表与 5258 条初始化数据：

```bash
mysql -uroot -p -e "CREATE DATABASE IF NOT EXISTS apartment DEFAULT CHARACTER SET utf8mb4;"
mysql -uroot -p apartment < lease.sql
```

**第 2 步：构建后端。**

```bash
git clone https://gitee.com/itxinfei/itxinfei-apartment.git
cd itxinfei-apartment
mvn -DskipTests clean install
```

2026-12-19 本机 `mvn -DskipTests compile` EXIT=0。

**第 3 步：启动两个后端服务。** 先起 MySQL / Redis / MinIO，再分别运行：

```bash
# 运营后台 API（8080）
mvn -pl itxinfei-apartment-web/itxinfei-apartment-web-admin -am spring-boot:run
# 租客移动端 API（端口以 web-app 配置 / 启动日志为准）
mvn -pl itxinfei-apartment-web/itxinfei-apartment-web-app -am spring-boot:run
```

> 也可在 IDE 分别运行 `AdminWebApplication` 与 `AppWebApplication`；数据源、Redis、MinIO 地址与口令在各模块 `application.yml` 中配置，部署时替换为实际值，不要把真实密钥提交进仓库。

**第 4 步：启动两个前端。**

```bash
# 运营后台
cd itxinfei-apartment-admin
npm install && npm run dev

# 租客 H5
cd ../itxinfei-apartment-house-h5
npm install && npm run dev
```

两个前端的 Vite 代理目标取自环境变量 `VITE_APP_BASE_URL`（见各自 `vite.config.*`），本地联调时将其指向对应后端服务（admin 默认对接 8080）；生产构建分别使用 `npm run build`。

**配置替换提醒：**

- `application.yml` 中 MySQL / Redis / MinIO 地址与口令为开发默认值，部署必须替换；MinIO 的 accessKey / secretKey 与 bucket 需按实际环境配置。
- 高德地图 JSAPI key、短信验证码等第三方凭据走环境变量或配置中心，不要硬编码提交。
- 开发默认口令与 `localhost` / 内网地址不得直接用于生产。

**只想看界面、不起后端：** 直接访问[在线演示](https://itxinfei-apartment.pages.dev/demo/)，入口访问码 `itxinfei`（Cloudflare 与 GitHub Pages 一致）；运营后台 / 租客端 / 管家端均为 `admin / demo123456` 已预填，直接点「登录」即可（静态演示不校验密码），所有写操作只在前端模拟。

> 以上启动步骤依据 `pom.xml`、`application.yml`、`lease.sql` 与两个前端 `package.json` / `vite.config` 整理；租约状态机、图片上传、短信与登录鉴权未在完整环境跑通，首次启动请以各服务日志为准。

---

## 文档与资源

| 内容 | 位置 |
| --- | --- |
| 在线演示（运营后台 / 租客端 / 管家端） | [`docs/demo/`](docs/demo/)（部署产物见官网 `/demo/`） |
| 分层架构图 | [`docs/apartment-architecture.svg`](docs/apartment-architecture.svg) |
| 数据库初始化脚本（28 表 + 5258 条数据） | [`lease.sql`](lease.sql) |
| 运营后台前端 | [`itxinfei-apartment-admin/`](itxinfei-apartment-admin/) |
| 租客 H5 前端 | [`itxinfei-apartment-house-h5/`](itxinfei-apartment-house-h5/) |
| 设计与接口截图（208 个文件） | [`docs/images/`](docs/images/) |
| drawio 源图（业务 / ER / 登录 / 部署） | [`docs/origin/`](docs/origin/) |
| 课程说明文档 | 尚硅谷 Java 项目（尚庭公寓）与 Linux 基础课程笔记属内部学习资料，未随开源版发布；相关配图与源图见 [`docs/images/`](docs/images/) 与 [`docs/origin/`](docs/origin/) |
| 官网静态产物（Astro 构建） | [`docs/index.html`](docs/index.html)（源码在 Astro 母版工程，勿手改构建产物） |
| 商业交付方案 | [`docs/paid/商业交付方案-apartment.md`](docs/paid/商业交付方案-apartment.md)　|　[Word 版](docs/paid/商业交付方案-apartment.docx) |
| 贡献指南 | [`CONTRIBUTING.md`](CONTRIBUTING.md) |
| 开源协议 | [`LICENSE`](LICENSE)（**AGPL-3.0**） |

---

## 上游来源与归属

本项目并非从零原创，包含源自以下公开项目的代码或设计元素（上游名称依据本地提交记录、包结构与代码特征核对）：

- **simonf**：整套系统二次开发。该部分原始著作权归原作者所有，许可以其上游发布时附带的许可证为准（原始许可尚待核实，需人工确认后方可再许可）。

本仓 LICENSE 仅覆盖我方改写与新增的部分，不构成对上游代码的再许可。如需将上游部分用于闭源商用，请自行联系原作者取得授权；来源说明另见根目录 NOTICE。

## 边界

诚实说清楚，免得你踩坑：

- **教学 / 二次开发工程，不是开箱即用的生产长租平台**：`docs/demo/` 三端为静态 mock，不连 8080 / web-app 后端，不能验证真实租约流转、看房预约、图片上传与登录鉴权。
- **协议为 AGPL-3.0（强 copyleft）**：本仓 `LICENSE` 为 GNU AGPL v3.0（2026-12-25 更新）；基于本仓修改并对外分发 / 提供网络服务时，需遵守 AGPL-3.0 的开源与衍生作品许可要求，**通过网络提供服务同样触发开源义务**，商业闭源交付前请自行评估或联系作者确认授权。旧版 README 商业段中「Apache-2.0 开源」的表述为模板误写，以 `LICENSE` 为准。
- **web-app 端口未在本地配置显式声明**：`web-admin` 为 8080，`web-app` 端口以其 `application.yml` / 启动日志为准，同机启动需错开；仓库未提供 docker-compose / Dockerfile（2026-12-19 实测）。
- **中间件集成未完整验证**：Redis 缓存 / 验证码、MinIO 图片上传、Knife4j 文档、高德地图与短信等以代码与配置为准，未在完整环境做并发、资金与可靠性验证；租约涉及押金 / 租金，真实支付与对账需自行接入。
- **课程资料含外部链接与历史环境**：旧 README 中的墨刀原型链接、课程镜像 / 内网地址为教学时期资料，可能失效或公网不可达；`docs/images/` 与 `docs/origin/` 为设计过程资产，不代表当前运行界面。
- **无压测报告与安全审计**：关键数字是源码结构、SQL 脚本与本机编译统计，不是性能或生产数据；接真实房源、租客与支付前请自行完成容量、安全、密钥、备份与合规评估。

---

## 开源版与商业交付

> 本仓商业交付方案（模块划分、价格、工期、验收口径与常见问题）：[在线查看方案](docs/paid/商业交付方案-apartment.md)　|　[下载 Word 版](docs/paid/商业交付方案-apartment.docx)

本仓源码以 **AGPL-3.0** 协议开源（见 [`LICENSE`](LICENSE)），可自由学习、修改与分发，但需遵守 AGPL-3.0 的强 copyleft 条款；若需要闭源商用、私有化部署或由我方承担交付，可联系商业授权与定制。上面边界那节是实话：开源版提供前后端骨架、建库脚本与教学资料，但真实支付、短信、地图与生产部署仍需补齐。

| 项目 | 开源版（本仓库） | 商业交付 |
| --- | --- | --- |
| 前端 | 运营后台 + 租客 H5 源码 | 运营后台、租客端、管家端按品牌与业务交付 |
| 后端 | 5 模块单体骨架 + 28 表脚本 | 租约状态机、预约、合同与权限按真实租赁流程跑通 |
| 支付与押金 | 未接真实支付 | 微信 / 支付宝、押金 / 租金 / 退款与对账对接 |
| 部署 | 本地启动命令 | MySQL / Redis / MinIO 编排、Nginx 与域名 HTTPS 部署 |
| 多端 | 三端静态演示 | 管家 APP / 小程序、消息通知与数据看板 |
| 业务改造 | 自己改 | 长租 / 短租、公寓 / 分散式房源、多城市多租户定制 |

常见合作方式：私有化部署、按租赁业务流程定制、按年维护。

报价按模块算，不按仓库算。咨询写明「公寓 商业咨询」，说清房源规模、城市与是否已有支付 / 短信资质，我按这个出方案与报价。

## 授权与联系

本项目基于 [GNU General Public License v3.0](LICENSE) 开源，详见 [`LICENSE`](LICENSE)；商业闭源授权与定制请邮件联系。

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞（回复 `itxinfei-apartment` 获取演示入口与资料）
- Gitee：[gitee.com/itxinfei/itxinfei-apartment](https://gitee.com/itxinfei/itxinfei-apartment)
- GitHub：[github.com/itxinfei/itxinfei-apartment](https://github.com/itxinfei/itxinfei-apartment)

---

## FAQ

**这个仓库的开源协议是 Apache-2.0 还是 AGPL-3.0？**
以根目录 [`LICENSE`](LICENSE) 为准，是 **AGPL-3.0**。旧版 README 商业段曾误写 Apache-2.0，已在本次重写中纠正；AGPL-3.0 具有强 copyleft 要求（含网络服务场景），闭源商用前请联系作者确认商业授权。

**两个前端工程分别是什么？**
`itxinfei-apartment-admin` 是运营后台（Vue3 + Element Plus + ECharts，59 个 `.vue`）；`itxinfei-apartment-house-h5` 是租客移动端 H5（Vue3 + Vant，23 个 `.vue`）。两者独立安装依赖、独立启动。

**后端有几个服务、端口是多少？**
后端是单体多模块工程，含 `web-admin`（8080）与 `web-app` 两个启动服务；`web-app` 未在本地配置显式声明端口，以其 `application.yml` 与启动日志为准，同机启动注意错开。

**`lease.sql` 有初始化数据吗？**
有。28 张表、5258 条 INSERT（约 508KB），导入后可获得演示用的公寓、房间与账号数据；生产环境应清理种子数据并重置默认口令。

**演示环境怎么进？**
入口 `https://itxinfei-apartment.pages.dev/demo/`（Cloudflare 与 GitHub Pages 同一访问码 `itxinfei`）；运营后台 / 租客端 / 管家端均为 `admin / demo123456` 已预填，直接点「登录」即可，全部数据是 mock，不连后端。GitHub Pages 为备用镜像。

**这套系统适合拿来做什么？**
作为公寓租赁 / 长租平台的学习与二次开发参考：看房源、预约、租约状态机与前后端分离怎么组织；可作为租赁业务底座参考，不建议未经评估直接用于生产。

---

## 参与贡献

Issue 与 PR 都欢迎，方向先在 Issue 里聊清楚再动手。主分支统一为 `master`（不使用 `main`）；提交信息遵循 Conventional Commits（`type(scope): 中文简述`）；PR 前在仓库根目录执行 `mvn -q -DskipTests clean package`，前端改动在对应工程执行 `npm run build`。详见 [`CONTRIBUTING.md`](CONTRIBUTING.md)。

---

<p align="center"><sub>心飞公寓 · JDK 25 · Spring Boot 4.0.10 · MyBatis-Plus 3.5.18.1 · AGPL-3.0</sub></p>