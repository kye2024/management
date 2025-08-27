
# Gym Management Monorepo (with Husky & lint-staged for ALL parts)
Includes:
- **backend/** — Spring Boot 3 (GraphQL + JWT) + Spotless (Google Java Format)
- **admin-dashboard/** — Next.js 14 + Apollo + Jest + ESLint + Prettier
- **mobile-app/** — React Native CLI skeleton + Apollo + Jest + ESLint + Prettier
- **.husky/pre-commit** — runs `lint-staged` for JS/TS and **Spotless for Java** via Dockerized Gradle when Java files change
- **commitlint** in CI
- **Docker Compose** (Postgres + backend), **Dockerfile** for backend
- **Makefile**, **PR template**, **CODEOWNERS**

## Getting Started
```bash
yarn                # installs root dev deps (husky, lint-staged, commitlint, prettier)
( cd admin-dashboard && yarn )
( cd mobile-app && yarn )
npx husky init   # enable git hooks
```
> For Java formatting in pre-commit, Docker is required (uses `gradle:8.7-jdk17` image).

## Pre-commit Hook
- Formats staged JS/TS/JSON/MD/CSS with **Prettier + ESLint** (admin + mobile).
- Detects staged **.java** files and runs **Spotless** in `backend`.

## Backend + DB
```bash
docker-compose up --build
# GraphQL: http://localhost:8080/graphql
```

## Lint / Format
```bash
# Admin
make lint-admin
make format-admin

# Mobile
make lint-mobile
make format-mobile

# Java (Spotless)
docker run --rm -v "$PWD/backend":/ws -w /ws gradle:8.7-jdk17 gradle spotlessApply
```

Change `jwt.secret` before production.
