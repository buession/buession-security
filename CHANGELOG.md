 Buession Security Changelog
===========================


## [6.0.0](https://github.com/buession/buession-security/releases/tag/v6.0.0) (2027-01-xx)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v6.0.0)
- [buji-pac4j](https://github.com/bujiio/buji-pac4j) 版本升级至 9.1.2


### 🔔 变化

- Jackson 使用 3.x API


### 🐞 Bug 修复

- 修复 DESCrypto algorithm 设置为了 Algorithm.AES 的 BUG
- 修复 Sm3Crypto salt 为 null 时，空指针异常
- 修复 Reactive HSTS maxAge 单位错误 BUG
- 修复 ProfileUtils.toMap avatar 字段赋值错误
- 修复 ViewSupport.isNotAuthenticated() 错误判断
- 修复密码生成器实现中，若生成器作为单例，多线程并发会互相覆盖 Crypto 的 salt 的 BUG


### ⏪ 优化

- 优化极验行为验证码 V3 二次验证判断严谨性
- 优化 AbstractSessionDAO 中 memorySessionDao 为非静态共享实例
- 优化 DiscuzCrypto 中 new Base64Crypto() 和 new MD5Crypto() 使用透传 charset

---


## [5.0.2](https://github.com/buession/buession-security/releases/tag/v5.0.2) (2026-12-29)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v5.0.2)
- [buji-pac4j](https://github.com/bujiio/buji-pac4j) 版本升级至 9.1.2


### 🐞 Bug 修复

- 修复 DESCrypto algorithm 设置为了 Algorithm.AES 的 BUG
- 修复 Sm3Crypto salt 为 null 时，空指针异常
- 修复 Reactive HSTS maxAge 单位错误 BUG
- 修复 ProfileUtils.toMap avatar 字段赋值错误
- 修复 ViewSupport.isNotAuthenticated() 错误判断
- 修复密码生成器实现中，若生成器作为单例，多线程并发会互相覆盖 Crypto 的 salt 的 BUG


### ⏪ 优化

- 优化极验行为验证码 V3 二次验证判断严谨性
- 优化 AbstractSessionDAO 中 memorySessionDao 为非静态共享实例
- 优化 DiscuzCrypto 中 new Base64Crypto() 和 new MD5Crypto() 使用透传 charset

---


## [5.0.1](https://github.com/buession/buession-security/releases/tag/v5.0.1) (2026-11-28)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v5.0.1)

---


### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v5.0.0)


## [5.0.0](https://github.com/buession/buession-security/releases/tag/v5.0.0) (2026-09-08)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v5.0.0)

### 🔔 变化

- 删除模块 buession-security-mcrypt
- 删除模块 buession-security-spring
- buession-security-pac4j 删除未使用的 pac4j 依赖


---


## [4.0.0](https://github.com/buession/buession-security/releases/tag/v4.0.0) (2026-07-15)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v4.0.0)
- [buji-pac4j](https://github.com/bujiio/buji-pac4j) 版本升级至 9.1.0
- [owasp antisamy](https://github.com/nahsra/antisamy) 版本升级至 1.7.8


### ⭐ 新特性

- pac4j filter 新增 webflux 支持
- 扩展 pac4j FormClient，以解决 ajax 区分未认证、认证失败及具体原因


### 🔔 变化

- 删除包 com.buession.security.mcrypt 和 com.buession.security.mcrypt.passwordgenerator
- com.buession.security.web.servlet.config.ServletWebSecurityConfigurerAdapterConfiguration 修改为 com.buession.security.web.servlet.config.ServletHttpSecurityConfiguration
- com.buession.security.web.servlet.config.ReactiveWebSecurityConfigurerAdapterConfiguration 修改为 com.buession.security.web.servlet.config.ReactiveHttpSecurityConfiguration
- web security 删除 Hpkp 相关
- web security 更完善的配置
- web security cors 支持定义多路径
- buession-security-shiro 删除对 velocity 的支持
- 删除 com.buession.security.shiro.session.mgt.DefaultWebSessionManager
- Pac4jWebMvcConfigurerAdapter 重命名为 Pac4jServletConfigurerAdapter


### 🐞 Bug 修复

- 修复 security csrf 中 cookie 和 session 报空指针的 BUG


---


## [3.0.1](https://github.com/buession/buession-security/releases/tag/v3.0.1) (2025-05-19)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v3.0.1)


---


## [3.0.0](https://github.com/buession/buession-security/releases/tag/v3.0.0) (2024-11-07)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v3.0.0)
- [owasp antisamy](https://github.com/nahsra/antisamy) 版本升级至 1.7.6


### ⭐ 新特性


### 🔔 变化

- buession-security-mcrypt 替换为 buession-security-crypto
- shiro Session DAO 不再实现接口 com.buession.security.shiro.session.SessionDAO，并删除 com.buession.security.shiro.session.SessionDAO
- shiro Cache 类不再实现接口 com.buession.security.shiro.cache.Cache，并删除 com.buession.security.shiro.cache.Cache
- shiro Cache Manager 类不再实现接口 com.buession.security.shiro.cache.CacheManager，并删除 com.buession.security.shiro.cache.CacheManager
- 删除 com.buession.security.pac4j.env.Pac4jIniEnvironment
- 删除 com.buession.security.pac4j.context.ShiroSessionStore
- 删除 com.buession.security.pac4j.filter.CallbackFilter
- 删除 com.buession.security.pac4j.filter.SecurityFilter
- 删除 com.buession.security.pac4j.filter.LogoutFilter
- 删除 com.buession.security.pac4j.engine.ShiroCallbackLogic
- 删除 com.buession.security.pac4j.engine.ShiroSecurityLogic
- 删除 com.buession.security.pac4j.profile.ShiroProfileManager
- 删除 com.buession.security.pac4j.realm.Pac4jRealm
- 删除 com.buession.security.pac4j.subject.Pac4jPrincipal
- 删除 com.buession.security.pac4j.subject.Pac4jSubjectFactory
- 删除 com.buession.security.pac4j.token.Pac4jToken
- buession-security-mcrypt 代码移至 buession-security-crypto，废弃 Mcrypt 和 Mcrypt PasswordGenerator 相关类


### 🐞 Bug 修复

- **buession-httpclient：** 修复 ConnectionManager 未设置 connectionManagerShared 时，无法从 Configuration 中获取 connectionManagerShared 值的 BUG
- **buession-httpclient：** 修复 okhttp 设置 followRedirects 时，followSslRedirects 未生效的 BUG


### ⏪ 优化

- **buession-security-core：** 排除不必要依赖
- **buession-security-pac4j：** 排除不必要依赖


### 漏洞修复

- [owasp antisamy](https://github.com/nahsra/antisamy) 修复 [CVE-2024-23635](https://cve.mitre.org/cgi-bin/cvename.cgi?name=CVE-2024-23635) 漏洞


---


## [2.3.3](https://github.com/buession/buession-security/releases/tag/v2.3.3) (2024-05-06)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v2.3.3)


### ⭐ 新特性

- **buession-security-crypto：** 新增密码生成器
- **buession-security-web：** XSSFilter 支持 HTML 标签转义和删除


### 🔔 变化

- **buession-security-mcrypt：** 密码生成器逐步过渡至 buession-security-crypto
- **buession-security-pac4j：** 移除依赖 org.pac4j:spring-webmvc-pac4j


### 🐞 Bug 修复

- **buession-security-shiro：** 修复 RedisCache 中序列化、反序列化未对 null 进行判断的 BUG
- **buession-security-web：** 修复 Csrf 未 指定 mode 时，csrf 配置参数无效的问题


---


## [2.3.2](https://github.com/buession/buession-security/releases/tag/v2.3.2) (2023-12-27)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v2.3.2)
- [owasp antisamy](https://github.com/nahsra/antisamy) 版本升级至 1.7.4


### ⭐ 新特性

- **buession-security-captcha：** GeetestClient 增加 v3、v4 版本判断方法
- **buession-security-shiro：** 增加判断是否具备所有权限 Tag HasAllPermissionsTag


### 🔔 变化

- **buession-security-shiro：** 依赖 javax.servlet.jsp-api 更换为 jakarta.servlet.jsp-api


### 🐞 Bug 修复

- **buession-security-pac4j：** 修复 webflux 模式下 PrincipalMethodArgumentResolver 继承了错误类的 BUG


### 漏洞修复

- [owasp antisamy](https://github.com/nahsra/antisamy) 修复 [CVE-2023-43643] 漏洞


### ⏪ 优化

- **buession-security-captcha：** 代码质量优化
- **buession-security-pac4j：** 代码质量优化


### 📔 文档

- **buession-security-shiro：** 完善注释


---


## [2.3.1](https://github.com/buession/buession-security/releases/tag/v2.3.1) (2023-11-17)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v2.3.1)
- [owasp antisamy](https://github.com/nahsra/antisamy) 版本升级至 1.7.3


### ⭐ 新特性

- **buession-security-shiro：** 新增任意权限 jsp tag HasAnyPermissionsTag


### 🔔 变化

- **buession-security-mcrypt：** Base64 编码、解码使用 java 内置 API
- **buession-security-pac4j：** cas client 不再默认引用
- **buession-security-web：** 移除 org.bouncycastle 依赖


---


## [2.3.0](https://github.com/buession/buession-security/releases/tag/v2.3.0) (2023-08-17)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v2.3.0)
- [owasp antisamy](https://github.com/nahsra/antisamy) 版本升级至 1.7.2


### ⭐ 新特性

- **buession-security-crypto：** 新增该模块，逐步替代 buession-security-mcrypt
- **buession-security-mcrypt：** 新增 SM3、SM4 加密
- **buession-security-mcrypt：** 新增 ShaPasswordGenerator、Sm3PasswordGenerator、Sm4PasswordGenerator 密码生成器


### ⏪ 优化

- 其它优化


---


## [2.2.1](https://github.com/buession/buession-security/releases/tag/v2.2.1) (2022-03-31)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v2.2.1)


---


## [2.2.0](https://github.com/buession/buession-security/releases/tag/v2.2.0) (2022-03-10)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v2.2.0)
- [owasp antisamy](https://github.com/nahsra/antisamy) 版本升级至 1.7.1


### ⭐ 新特性

- **buession-security-web：** 新增实验性 jackson HttpMessageConverter 支持 XSS 过滤


### 🔔 变化

- **buession-security-captcha：** AliYunCaptchaClient 构造函数参数 regionId 为 null 或空字符串时，不再抛出异常；而使用默认值


### 🐞 Bug 修复

- **buession-security-core：** 修复 SameSite LAX 值


---


## [2.1.2](https://github.com/buession/buession-security/releases/tag/v2.1.2) (2022-11-13)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v2.1.2)


### 🐞 Bug 修复

- **buession-security-captcha：** 修复极验 v3 版本生成签名错误的问题


---


## [2.1.1](https://github.com/buession/buession-security/releases/tag/v2.1.1) (2022-08-18)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v2.1.1)


### 🔔 变化

- **buession-security-pac4j：** ProfileUtils.toMap(CommonProfile profile) 从 CommonProfile 转换为 Map 由首先写入 CommonProfile.getAttributes() 的数据，再也入固有字段的数据转换为先写入固有字段的数据，再写入 CommonProfile.getAttributes() 的数据，该变化影响注解 @Principal 的转换结果
- **buession-security-pac4j：** 废弃注解 @Principal 的 id、realName 属性


### 🐞 Bug 修复

- **buession-security-pac4j：** 修复 JsonAjaxRequestResolver 返回值不是合法 JSON 字符的 BUG


---


## [2.1.0](https://github.com/buession/buession-security/releases/tag/v2.1.0) (2022-08-07)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v2.1.0)
- [owasp antisamy](https://github.com/nahsra/antisamy) 版本升级至 1.7.0


### ⭐ 新特性

- **buession-security-pac4j：** 注解 @Principal 支持 webflux 环境
- **buession-security-web：** 新增 ReferrerPolicy 策略转换器 ReferrerPolicyConverter


### 🔔 变化

- **buession-security-mcrypt：** 废弃加密类中仅传递字符串形式的编码的构造函数
- **buession-security-pac4j：** 优化注解 @Principal HandlerMethodArgumentResolver，继承 spring 原生 HandlerMethodArgumentResolver 实现抽象类


### 🐞 Bug 修复

- **buession-security-web：** 修复 HttpSecurity 构建器 ReactiveHttpSecurityBuilder、ServletHttpSecurityBuilder 中 Boolean 类型未判断 null 的 BUG


---


## [2.0.2](https://github.com/buession/buession-security/releases/tag/v2.0.2) (2022-07-28)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v2.0.2)


### ⭐ 新特性

- **buession-security-mcrypt：** 新增 HMAC 密码生成器


### 🐞 Bug 修复

- **buession-security-captcha：** 修复极验 v4 版本签名加密错误的 BUG


---


## [2.0.1](https://github.com/buession/buession-security/releases/tag/v2.0.1) (2022-07-17)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v2.0.1)
- [owasp antisamy](https://github.com/nahsra/antisamy) 版本升级至 1.6.8


### 🔔 变化

- **buession-security-web：** 安全配置类中所有基本类型，调整为包装类型 


### 🐞 Bug 修复

- **buession-security-web：** 修复 ReactiveWebSecurityConfigurerAdapterConfiguration 无参数构造函数，为初始化 Configurer 的 BUG


### 漏洞修复

- [owasp antisamy](https://github.com/nahsra/antisamy) 修复 [CVE-2022-29577](https://cve.mitre.org/cgi-bin/cvename.cgi?name=CVE-2022-29577)、[CVE-2022-28367](https://cve.mitre.org/cgi-bin/cvename.cgi?name=CVE-2022-28367)、[CVE-2021-35043](https://cve.mitre.org/cgi-bin/cvename.cgi?name=CVE-2021-35043)、[CVE-2022-23437](https://cve.mitre.org/cgi-bin/cvename.cgi?name=CVE-2022-23437)、[CVE-2021-29425](https://cve.mitre.org/cgi-bin/cvename.cgi?name=CVE-2021-29425)、[CVE-2022-29546](https://cve.mitre.org/cgi-bin/cvename.cgi?name=CVE-2022-29546) 漏洞


---


## [2.0.0](https://github.com/buession/buession-security/releases/tag/v2.0.0) (2022-07-07)

### 🔨依赖升级

- [依赖库版本升级和安全漏洞修复](https://github.com/buession/buession-parent/releases/tag/v2.0.0)


### ⭐ 新特性

- **buession-security-captcha：** 新增极验 V4 版本支持，阿里云、腾讯云行为验证码
- **buession-security-mcrypt：** 新增 HMAC、AES、DES 算法加密
- **buession-security-shiro：** 新增 SameSite 转换为 Shiro Cookie.SameSiteOptions 的转换器 SameSiteToShiroSameSiteOptionsConverter
- **buession-security-web：** 新增浏览器安全配置以及浏览器安全 Http Security 构建器和自动配置类


### 🔔 变化

- **buession-security-pac4j：** 移除 com.buession.security.pac4j.annotation.ProfileUtils，使用 com.buession.security.pac4j.profile.ProfileUtils 替代
- **buession-security-pac4j：** Pac4jWebMvcConfigurerAdapter 增加 OnServletCondition 条件控制
- **buession-security-pac4j：** 废弃实现 pac4j 和 cas、shiro 的集成，使用 io.buji:buji-pac4j 集成
- **buession-security-shiro：** 移除 com.buession.security.shiro.cache.DefaultRedisManager，使用 com.buession.security.shiro.DefaultRedisManager 替代
- **buession-security-shiro：** 移除 com.buession.security.shiro.cache.RedisManager，使用 com.buession.security.shiro.RedisManager 替代
- **buession-security-shiro：** interface 废弃 SessionDAO ，直接实现 shiro SessionDAO
- **buession-security-shiro：** interface 废弃 Cache ，直接实现 shiro Cache
- **buession-security-shiro：** interface 废弃 CacheManager ，直接实现 shiro CacheManager
- **buession-security-shiro：** 优化 Session 管理
- **buession-security-spring：** 移除 Csrf Token 生成器，直接使用 spring security csrf token 生成器


### 🐞 Bug 修复

- **buession-security-shiro：** 修复获取激活状态 Session BUG