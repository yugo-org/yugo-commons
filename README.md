# yugo-commons

Shared Java library for the Yugo microservices: DTOs, enums, error handling and helpers.

![Java 21](https://img.shields.io/badge/Java-21-orange)
![Spring Boot 3.5.3](https://img.shields.io/badge/Spring_Boot-3.5.3-6DB33F?logo=springboot&logoColor=white)
![Spring Cloud OpenFeign](https://img.shields.io/badge/OpenFeign-6DB33F?logo=spring&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)
[![License: MIT](https://img.shields.io/badge/License-MIT-green)](LICENSE)

[Yugo overview](https://github.com/yugo-org) · [Architecture](https://github.com/yugo-org#architecture) · [Run the platform](https://github.com/yugo-org/yugo-infra)

## What it does

A library jar (`com.yugo:common:0.0.1-SNAPSHOT`), not a runnable service. It keeps the request/response contracts consistent across [yugo-auth](https://github.com/yugo-org/yugo-auth), [yugo-route](https://github.com/yugo-org/yugo-route), [yugo-token](https://github.com/yugo-org/yugo-token), [yugo-trip](https://github.com/yugo-org/yugo-trip), [yugo-wallet](https://github.com/yugo-org/yugo-wallet) and [yugo-analytics](https://github.com/yugo-org/yugo-analytics).

## Contents

| Package (`com.yugo.common`) | What is in it |
|---|---|
| `dto` | Auth, route, token, trip, vehicle and wallet DTOs |
| `enums` | Roles, user types, KYC, trip, transaction and vehicle states |
| `exception` | Exception types, `ApiError`, `GlobalExceptionHandler`, Feign error decoder |
| `config` | Feign JWT forwarding, CORS, `WebClient`, UUID converter registration |
| `constants` | Error codes |
| `util` | JWT, validation and UUID helpers |

## Usage

Prerequisite: JDK 21. Install it into your local Maven repository before building the services:

```bash
./mvnw install
```

Then add the dependency:

```xml
<dependency>
    <groupId>com.yugo</groupId>
    <artifactId>common</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>
```

To pick up its Spring beans (such as the exception handler), include `com.yugo.common` in the service's component scan.

## Part of Yugo

Yugo is a smart public transit platform for Kathmandu: NFC/QR fare payment and live bus tracking. See all repositories at https://github.com/yugo-org.

## License

[MIT](LICENSE)
