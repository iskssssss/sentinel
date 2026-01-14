# Sentinel Dashboard Frontend

## Env Requirement

- Node.js > 6.x
- Node.js < 12.x

## Code Guide

- [Code Style Guide for HTML/CSS](https://codeguide.bootcss.com/)
- [Airbnb JavaScript Style Guide](https://github.com/airbnb/javascript/tree/es5-deprecated/es5)

## Install Packages

```shell
npm install
```

## Start Development

```shell
npm start
```

## Build for production

```shell
npm run build
```

## Code Quality

### Linting

Run ESLint to check code quality:

```shell
npm run lint
```

Auto-fix linting issues:

```shell
npm run lint:fix
```

### Security Audit

Check for security vulnerabilities:

```shell
npm run audit
```

## Recent Optimizations

### v2 Flow Control Improvements
- ✅ Added machine selector dropdown
- ✅ Added refresh button
- ✅ Implemented delayed refresh (1s) for Nacos sync
- ✅ Migrated from deprecated `.success()/.error()` to `.then()/.catch()`
- ✅ Removed unused functions
- ✅ Added ESLint configuration
- ✅ Improved error handling

## Credit

- [sb-admin-angular](https://github.com/start-angular/sb-admin-angular)
