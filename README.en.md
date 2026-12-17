<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI APARTMENT" width="100%"/></p>

<h1 align="center">ITXINFEI APARTMENT · Apartment Rental &amp; Property Management Platform</h1>

<p align="center">
  <b>Tenant mobile app for search / viewing / lease lifecycle · Admin console for properties, leases and users · Butler mobile workspace</b><br/>
  5 Maven modules, 302 Java files, 82 frontend pages, 3 demo portals; Spring Boot 4.0.10 + JDK 25 + MyBatis-Plus 3.5.18.1
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-apartment/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-apartment/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-apartment/demo/app/"><b>📱 Tenant Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-apartment/demo/butler/"><b>🧑‍💼 Butler Demo</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-apartment.pages.dev/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei-apartment.pages.dev/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei-apartment.pages.dev/demo/app/"><b>📱 Tenant Demo</b></a> ·
  <a href="https://itxinfei-apartment.pages.dev/demo/butler/"><b>🧑‍💼 Butler Demo</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-apartment" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-apartment" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-apartment/releases">Releases</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-apartment/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-apartment/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-apartment/members"><img src="https://gitee.com/itxinfei/itxinfei-apartment/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img alt="JDK" src="https://img.shields.io/badge/JDK-25-brightgreen">
  <img alt="Spring Boot" src="https://img.shields.io/badge/Spring%20Boot-4.0.10-blueviolet">
  <img alt="MyBatis-Plus" src="https://img.shields.io/badge/MyBatis%20Plus-3.5.18.1-green">
  <img alt="License" src="https://img.shields.io/badge/license-GPL--3.0-blue">
</p>

<p align="center"><a href="README.md">简体中文</a> · <b>English</b></p>

<p align="center"><sub>The demos are static mock data and do not connect to a real backend or payment. Entry code <code>itxinfei</code> (identical on Cloudflare and GitHub Pages); the admin / tenant / butler portals all use <code>admin / demo123456</code>, prefilled — just click login. Full backend deployment follows "Local startup". GitHub Pages is the backup mirror.</sub></p>

---

An apartment rental platform with a tenant mobile end (property search, viewing appointments, lease management) and an admin system (properties, leases, users), built with a separated frontend/backend architecture.

## Project overview

ITXINFEI Apartment serves two sides:

- **Tenant mobile app**: property search, viewing appointment, lease contract viewing, renewal/termination requests, and browsing history.
- **Admin console**: apartment/room management, attributes and amenities, viewing appointments, lease lifecycle, backend users and mobile users.
- **Butler mobile workspace**: on-the-go property and lease operations for property managers.

The core business flow is signing → renewal → termination, with seven lease states: pending signing, signed, cancelled, expired, pending termination, terminated and pending renewal.

### Pain points and solutions

| Pain point | Solution |
|---|---|
| Search, appointments and leases are fragmented across apps | The mobile app closes the loop from viewing appointment to lease management |
| Properties, leases and users are scattered | The admin console unifies properties, orders and users with separated frontend/backend |
| APIs and database design rely on verbal agreements | The README documents both admin and mobile API definitions plus the database design |

## Key numbers

The figures below come from the repository source, `lease.sql` and the overview above; they are structure/version statistics, not load-test data:

- **3 demo portals**: admin console, tenant app, butler app
- **5 Maven modules**: common / model / web, plus web-admin and web-app under `web`; two independent Vue3 frontends (`itxinfei-apartment-admin`, `itxinfei-apartment-house-h5`)
- **302 Java files, 82 Vue pages, 28 tables** (`lease.sql`)
- **7 lease states** across the signing/renewal/termination lifecycle
- **Frontend**: Vue 3.5 + Element Plus + Pinia; **backend**: Spring Boot 4.0.10 + JDK 25 + Spring MVC + MyBatis-Plus 3.5.18.1
- The Chinese README contains two complete API-definition chapters (admin and mobile)

## Architecture and data storage

- **Frontend**: Vue 3 (admin console and mobile H5)
- **Backend**: Spring Boot + Spring MVC + MyBatis / MyBatis-Plus
- **Data storage**: MySQL (InnoDB), Redis cache, MinIO object storage for images
- **Deployment**: Nginx for the frontend

The Chinese README chapter 4 documents the ER model, conceptual/logical/physical design and the `lease.sql` initialisation file; chapter 5 lists every admin and mobile endpoint with page screenshots.

## Local startup

The project is separated frontend/backend; start the backend first, then the frontends:

```bash
# Backend: multi-module Maven project (common / model / web), build at the root
mvn clean install
# Start the admin backend service, then run the admin frontend:
# cd itxinfei-apartment-admin && npm install && npm run dev
# The mobile H5 lives in itxinfei-apartment-house-h5
```

## Interface screenshots

> The following are real screenshots of the repo's bundled online demo (`docs/demo/`, static mock data, no real backend), captured with Chrome on 2026-12-15 without retouching.

<div align="center">
<img src="docs/screenshots/demo-admin.png" alt="Admin console · Workbench" width="100%">
</div>

<p align="center"><sub>Admin console · Workbench</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-narrow-01.png" alt="Admin console · 1024 narrow-screen adaptation" width="100%">
</div>

<p align="center"><sub>Admin console · 1024 narrow-screen adaptation</sub></p>

<div align="center">
<img src="docs/screenshots/demo-login.png" alt="Admin console · Login page" width="100%">
</div>

<p align="center"><sub>Admin console · Login page</sub></p>

<div align="center">
<img src="docs/screenshots/demo-portal.png" alt="Demo entry portal" width="100%">
</div>

<p align="center"><sub>Demo entry portal</sub></p>

## Boundaries and limitations

- This is a learning / secondary-development project for apartment rental; the mobile demo address is a course demonstration service and does not represent production readiness.
- No production-grade load test or security audit has been performed; supplement verification before connecting real properties and payments.
- The full database-design theory and endpoint catalogues are maintained in the Chinese README (chapters 4–5); this English version summarises them.

## License

Licensed under the GNU General Public License v3.0; see [LICENSE](LICENSE).

## Contact

One of the ITXINFEI series projects, continuously maintained and iterated:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)
