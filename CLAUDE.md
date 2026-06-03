# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is the **AEM WKND Sites Project** (v3.2.0) — a full-stack Adobe Experience Manager (AEM) reference implementation for a fictitious lifestyle brand. It is used as a tutorial project and targets AEM as a Cloud Service (3.x) and AEM 6.5 SP16+ (2.x/3.x).

## Build & Deploy Commands

**Full build + deploy to local AEM (localhost:4502) — AEM as a Cloud Service SDK:**
```
mvn clean install -PautoInstallSinglePackage
```

**Full build + deploy for AEM 6.5.x:**
```
mvn clean install -PautoInstallSinglePackage -Pclassic
```

**Deploy only the OSGi bundle (faster iteration on Java code):**
```
mvn clean install -PautoInstallBundle -pl core
```

**Deploy individual packages (without sample content):**
```
mvn clean install -PautoInstallPackage -pl all
```

**Build without deploying:**
```
mvn clean install
```

## Running Tests

**Unit tests (core module only):**
```
mvn test -pl core
```

**Run a single test class:**
```
mvn test -pl core -Dtest=BylineImplTest
```

**Integration tests (requires running AEM instance):**
```
mvn clean verify -Plocal -pl it.tests
```

## Frontend Development (ui.frontend)

The `ui.frontend` module uses webpack + TypeScript + SCSS. Navigate to `ui.frontend/` first:

```bash
cd ui.frontend
npm ci                # install dependencies
npm run dev           # development build (source maps on, minification off)
npm run prod          # production build (tree-shaking, minification)
npm run start         # webpack-dev-server at localhost:8080 (proxies to localhost:4502)
npm run watch         # dev server + aemsync live sync to AEM
```

The dev server proxies asset requests to `localhost:4502`. Run `mvn -PautoInstallSinglePackage clean install` first to ensure AEM has the current markup.

## Architecture

### Maven Multi-Module Structure

| Module | Purpose |
|--------|---------|
| `core` | OSGi bundle: Sling Models, OSGi Services, Servlets, Workflows |
| `ui.frontend` | Webpack/TypeScript/SCSS frontend; outputs to `ui.apps` clientlibs |
| `ui.apps` | JCR content for `/apps/wknd`: component definitions, clientlibs, templates |
| `ui.apps.structure` | Repository structure package (cloud service requirement) |
| `ui.content` | Editable templates, CF models, policies under `/conf/wknd` |
| `ui.content.sample` | Pre-authored demo pages/images under `/content/wknd` — **overwrites on each build** |
| `ui.config` | OSGi run-mode configs under `/apps/wknd/osgiconfig/` |
| `all` | Container package that embeds all sub-packages for single deployment |
| `dispatcher` | Dispatcher/CDN cache rules |
| `it.tests` | Java-based integration tests (run against a live AEM instance) |
| `ui.tests` | WebdriverIO Selenium UI tests (Docker-based) |

### Core Java Layer (`core/src/main/java/com/adobe/aem/guides/wknd/core/`)

Java code is split into four packages:

- **`models/`** — Sling Models (interface + `impl/` implementation). Annotated with `@Model`. Examples: `BylineImpl`, `ImageListImpl`, `GamesListModel`.
- **`services/`** — OSGi service interfaces with `impl/` implementations annotated with `@Component(service=...)`. Includes: `GamesApiService` (external REST API calls), `GamesApiConfigService` (OSGi config-driven API URL), `SimpleSchedulerService`, `SimpleJobService`.
- **`servlets/`** — Sling Servlets annotated with `@Component`. Examples: `GamesByIdServlet`, `WorkFlowServlet`, job trigger/status servlets.
- **`config/`** — OSGi `@ObjectClassDefinition` configuration interfaces (e.g., `GamesApiConfiguration`, `WkndApiConfig`).
- **`services/workflow/`** — Workflow process steps implementing AEM workflow APIs.

### Frontend Build Pipeline

`ui.frontend/src/` → webpack → `ui.frontend/dist/` → `aem-clientlib-generator` → `ui.apps/.../clientlibs/`

Two clientlibs are generated:
- `clientlib-site` — site CSS (`site.css`) and JS (`site.js`)
- `clientlib-dependencies` — vendor dependencies (`dependencies.css`, `dependencies.js`)

Component-level JS/SCSS lives under `ui.frontend/src/main/webpack/components/<component-name>/`. The globber in `site.js` automatically picks up all JS/CSS files — no manual imports needed.

### OSGi Configuration

Run-mode specific configs live in `ui.config/src/main/content/jcr_root/apps/wknd/osgiconfig/`:
- `config/` — all environments
- `config.author/`, `config.publish/` — author/publish split
- `config.prod/`, `config.stage/`, `config.publish.dev/`, etc. — environment-specific overrides

### AEM Components

Components are defined in `ui.apps/src/main/content/jcr_root/apps/wknd/components/`. Most extend AEM Core Components (v2.20.8). The `byline` component is a custom component with its own Sling Model (`BylineImpl`). The `gameslist` component demonstrates external API integration via `GamesApiService`.

### Sample Content Behavior

`ui.content.sample` **overwrites** authored content at `/content/wknd` on every build. To preserve authored content, edit `ui.content.sample/src/main/content/META-INF/vault/filter.xml` and add `mode="merge"` to the filter.

## Key URLs (local AEM instance)

- Author: `http://localhost:4502` (admin/admin)
- Publish: `http://localhost:4503`
- Package Manager: `http://localhost:4502/crx/packmgr/index.jsp`
- OSGi Console: `http://localhost:4502/system/console`
