# Foundation Usage SPI 🔌

Neutral contracts a domain service uses to report resource consumption to the iQKV platform metering
layer. Producers depend only on this library; the metering store and its consumers (graphs, quota
gates, reports, billing) live elsewhere.

## About

The Usage SPI keeps producers decoupled from the metering implementation:

- **Report contract** — `UsageReporter` is the single entry point a service calls to contribute usage.
- **Source-of-truth contract** — `UsageSnapshotProvider` is what a domain service implements so the
  metering layer can reconcile gauges against authoritative levels.
- **Neutral event** — `UsageReportedEvent` carries only subject, metric, value, unit, kind and time; it
  knows nothing about catalogs, blogs or plans.
- **Registered metrics** — `MetricKeys` holds the `namespace.key` constants, so a typo is a compile
  error instead of a silently orphaned metric.
- **Shared vocabulary** — `SubjectType`, `UsageEventKind` and `MetricUnit` are the enums producers and
  the metering layer agree on.
- **Contracts only** — no implementations, no Spring beans, no persistence.

## Quick Links

- [API Documentation](./docs/api/README.md)
- [Architecture Overview](./docs/architecture/README.md)
- [Deployment Guide](./docs/deployment/README.md)
- [Contributing Guidelines](.github/CONTRIBUTING.md)

## Tech Stack

- Java 25
- Maven 3.9+

## Development

```bash
# Build, Checkstyle, and tests
./mvnw verify
```
