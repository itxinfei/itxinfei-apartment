# Xinfei Apartment (itxinfei-apartment)

<p>
  <a href="https://gitee.com/itxinfei/itxinfei-apartment/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-apartment/badge/star.svg?theme=gvp" alt="star" /></a>
</p>

An apartment rental platform with a mobile end (search, viewing appointments, lease management) and an admin system (properties, leases, users). Front-end and back-end are separated.

[中文文档](README.md)

## Highlights

- Mobile end: property search, viewing appointment, lease management.
- Admin end: property, lease and user management.
- 7 lease states: pending signing, signed, cancelled, expired, pending termination, terminated, pending renewal.
- Complete API definitions for both admin and mobile ends, plus database design docs.

## Tech Stack

Front-end Vue 3; back-end Spring Boot + Spring MVC + MyBatis / MyBatis-Plus.

## Quick Start

```bash
mvn clean install
# Start the admin backend service
# cd itxinfei-apartment-admin && npm install && npm run dev
```

## License

GNU General Public License v3.0. See [LICENSE](LICENSE).
