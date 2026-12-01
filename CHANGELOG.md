# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added
- Initial project setup using Spring Boot and Maven.
- Reactive web support with `spring-boot-starter-webflux`.
- Reactive Redis data support with `spring-boot-starter-data-redis-reactive`.
- Production-ready monitoring and metrics using `spring-boot-starter-actuator`.
- Test starter configurations for Actuator, WebFlux, and Redis Reactive.
- Core reactive filter pipeline (`GatewayFilter`, `FilterChain`, `DefaultFilterChain`, and `FilterOrder`) with `GatewayHttpHandlerConfiguration` exposing `GatewayHandler` as an `HttpHandler` bean.
- Gateway filters (`RequestIdFilter`, `AccessLogFilter`, `SanityFilter`, and `RouteFilter`) and initial stubs for `AuthFilter`, `AuthzFilter`, `RateLimitFilter`, and `ProxyFilter`.
- Route and resilience policy records (`Match`, `HealthPolicy`, `BreakerPolicy`, `BulkHead`, `RetryPolicy`, and `TimeoutPolicy` configuration fields).
- `spring-boot-devtools` optional runtime dependency in `pom.xml`.

### Changed
- Refactored `GatewayHandler` to execute the sorted `GatewayFilter` chain using a per-request `GatewayContext`.
- Expanded `GatewayContext` with `route`, `target`, `startNanos`, `attempts`, `rejectionReason`, and `requestId` fields and accessors.
- Updated `Route`, `GatewayProperties`, and `RouteMatcher` to use `Route` and `Match` records instead of `GatewayProperties.RouteDefinition`.
- Renamed `Target.uri` to `Target.url` and `RateLimitPolicy.refillPerSecond` to `RateLimitPolicy.refillPerSec` to align with YAML configuration keys.
- Updated `application.yaml` to activate the `dev` profile and configure structured `gateway.routes` policies.
