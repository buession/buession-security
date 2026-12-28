# AGENTS.md

Java 17+ Maven multi-module security library (`com.buession.security`) plus a separate ydoc documentation site under `site/`.

## Repository facts

- There is **no root `pom.xml`**. The aggregator is `buession-security-parent/pom.xml`; its modules are sibling directories referenced as `../buession-security-*`.
- Active line of work is the `development` branch (5.0.2). `master` is the default branch and docs-deploy trigger but still contains 2.0.0; do not copy versions or structure from it.
- Maven parent `com.buession:parent:5.0.2` is external, so the first build needs network access.
- `.travis.yml` is legacy (JDK 8, tests skipped). No workflow runs the Maven test suite; the GitHub workflows only scan (CodeQL/Veracode) and publish docs (`deployment.yaml`).

## Build and test

From `buession-security-parent` (or use `-f` from the repo root):

```bash
mvn install                                   # full build (README workflow)
mvn -pl :buession-security-core test          # one module
mvn -pl :buession-security-core -Dtest=DesensitizationTest test   # one test class
```

- Tests are minimal: only `DesensitizationTest` (core), `ProfileUtilsTest` (pac4j), and `Base64Test` (captcha). No module declares a JUnit engine and tests are never run in CI, so verify in the surefire output that a test actually executed.
- When bumping the version, update it by hand in all six module poms (parent `<version>` reference), the parent's own `<version>`, the `buession.version` property, and `CHANGELOG.md`.

## Modules

- `buession-security-core` — shared enums/entities, `Desensitization`, `SameSite`. Every other module depends on it.
- `buession-security-crypto` — digest/HMAC/AES/DES/SM3/SM4 crypto and password generators.
- `buession-security-captcha` — Geetest v3/v4, Aliyun, Tencent clients and servlet/reactive validators; depends on crypto.
- `buession-security-pac4j` — pac4j/buji-pac4j wrappers, annotations, Spring servlet/WebFlux adapters.
- `buession-security-shiro` — Shiro Redis session/cache support. `org/apache/shiro/web/tags/*` classes intentionally live in Shiro's package (they extend Shiro tag classes); do not move them to `com.buession`.
- `buession-security-web` — Spring Security `Configurer` objects, servlet/reactive `HttpSecurity` config, XSS filters and encoders.

Each module sets an `Automatic-Module-Name`; keep this pattern when adding modules. Captcha and pac4j declare many dependency exclusions deliberately — do not remove them without checking the consumer's classpath.

## Code conventions

- Every `.java` file starts with the Apache-ASF license header block and a Buession author line (all files have it). Copy the header from an existing file such as `buession-security-core/src/main/java/com/buession/security/core/Desensitization.java`.
- Indent with **tabs**; write `if(`, `for(`, `while(`, `switch(`, `catch(` with no space before `(`. Root `checkstyle.xml` is stale (it forbids tabs, which all sources use); match the existing code, not that file.
- Every main-source package has a `package-info.java` with `package ...;` and `@author Yong.Teng`. Add one for each new main-source package.
- Javadoc and comments are written in Chinese; keep that for consistency.

## Documentation site

- Docs live in `site/src/**/*.md`; current 5.0.x manual is `site/src/manual/5.0/` (3.0 and 4.0 are kept for older releases). Update the matching version directory when changing public behavior.
- Local preview from `site/`: `npm install -g ydoc && yarn && ydoc serve`. CI runs `yarn --frozen-lockfile && ydoc build`.
- `scripts/deploy.sh` force-pushes the generated `_site` to the `site` branch and is for CI only; do not run it locally.
