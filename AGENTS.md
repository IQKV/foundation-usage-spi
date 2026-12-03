# AI Agent Development Guide

## Project Overview

**Foundation Usage SPI** — Service Provider Interface for the iQKV platform metering layer. Defines the neutral contracts a domain service (catalog, blog, cms, webstore, ai-chat, …) implements to report resource consumption to the shared metering store. This library carries the model and the producer contract only; it has no implementation, no Spring beans and no persistence of its own.

**Key characteristics:**

- Java 25, single Maven module, parent `com.iqkv:boot-parent-pom`
- Defines the report contract (`UsageReporter`), the neutral event (`UsageReportedEvent`) and the shared enums / metric keys — no concrete implementations
- Zero runtime dependencies (JUnit is test-scoped only)
- Checkstyle enforced at `validate` phase via `com.iqkv:checkstyle-config`
- JaCoCo: ≥ 90% instruction + line + branch coverage per class (`jacoco.skip=true` by default; CI enables it)

## Dependency Relationship

```
domain services (catalog, blog, cms, webstore, ai-chat, …)      producers
        │  depend on
        ▼
foundation-usage-spi          (contracts: UsageReporter, UsageReportedEvent, SubjectType,
        ▲                      UsageEventKind, MetricUnit, MetricKeys)
        │  implemented by / consumed by
foundation-billing-service `usage` module  (metering store, ingest consumer, reconciliation, read APIs)
```

This library depends on nothing of its own; the neutral model lives here rather than in a separate model artifact. It must stay free of billing, plan and domain concepts.

## Project Structure

```
src/main/java/com/iqkv/foundation/usage/spi/
├── package-info.java
├── UsageReporter.java            # Producer contract: report(UsageReportedEvent)
├── UsageReportedEvent.java       # Neutral usage statement (record) + trust-boundary validation
├── UsageSnapshotProvider.java    # Source-of-truth contract a domain service implements
├── UsageSnapshotRequest.java     # Subject + metrics to reconcile (record)
├── UsageSnapshot.java            # One authoritative level (record)
├── UsageSnapshotResponse.java    # Levels a domain returns (record)
├── SubjectType.java              # TENANT | USER
├── UsageEventKind.java           # DELTA | SNAPSHOT
├── MetricUnit.java               # BYTES | COUNT | DURATION_MS | CURRENCY_MINOR | RATIO
└── MetricKeys.java               # Registered `namespace.key` constants
src/test/java/com/iqkv/foundation/usage/spi/
├── UsageReportedEventTest.java
└── UsageSnapshotTest.java
```

## Design Rules

### What belongs here

- The producer contract (`UsageReporter`) and the neutral event model (`UsageReportedEvent`)
- The source-of-truth contract (`UsageSnapshotProvider` and its request / response records) the metering layer reconciles gauges against
- The shared enums every producer and the metering layer must agree on (`SubjectType`, `UsageEventKind`, `MetricUnit`)
- Registered metric-key constants (`MetricKeys`)

### What does NOT belong here

- Concrete implementations (message-broker calls, persistence, Spring `@Component` beans)
- Metering store logic, rollups, reconciliation jobs, read APIs or quota gates — those live in the metering service
- Billing, plan-entitlement or any domain-specific concepts — this is the domain-agnostic contract layer
- New runtime dependencies without explicit approval — keep the library dependency-free

### Interface stability

`UsageReporter` is a public contract implemented by the metering layer and called by every producer. Adding a method to it is a **breaking change**. Use a new interface, or a `default` method with an `UnsupportedOperationException` body and a documented migration path.

### Event model evolution

`UsageReportedEvent` is a record carried over the message bus. Additive change (a new component) is backward-compatible for consumers configured to tolerate unknown fields; removing or reordering components is not. Keep validation in the compact constructor — it is the trust boundary for events arriving from other services.

### Validation at the boundary

Events cross a message broker, so a `UsageReportedEvent` trusts nothing: identifiers must be non-blank, required fields non-null, and a `SNAPSHOT` value must be ≥ 0 (`DELTA` may be negative for deletions). Keep that validation here; do not move it into the consumer.

### Javadoc

Every public type, record component and interface method requires Javadoc. Document units, sign conventions and null handling explicitly.

## Code Standards

```java
// Contract — document the delivery semantics and null behaviour
/**
 * Reports usage to the metering layer.
 *
 * <p>Implementations must be thread-safe; {@code null} is rejected.
 */
public interface UsageReporter {

  /**
   * Reports one usage statement.
   *
   * @param event the usage statement to report; must not be null
   */
  void report(UsageReportedEvent event);
}

// Neutral model — validate in the compact constructor, freeze collections
public record UsageReportedEvent(String eventId, String metric, long value, /* ... */ Map<String, String> metadata) {

  public UsageReportedEvent {
    eventId = requireText(eventId, "eventId");
    metadata = metadata == null ? Map.of() : Map.copyOf(metadata);
  }
}
```

## Execution Discipline

- Read the metering RFC (`system-design-documentation/docs/roadmap/20-proposal-resource-consumption-metering.md`) before changing the model — it defines the intended shape.
- Adding a method to `UsageReporter` is breaking — check the metering-layer implementation and known producers first.
- Keep the library domain-agnostic: if a change names a specific domain (catalog, blog, …), it belongs in the metering service, not here.
- After two identical build failures without new evidence, change approach — do not retry blindly.
- Run `./mvnw verify -Djacoco.skip=false` to include coverage gates when changing the event model.

## Minimal Change Discipline

Solve the whole problem with the least new code. The best code is the code never written.

### Scope before you write

Read the task and the code it touches. List every place the change must reach: callers, tests, producers, config. Check what it could break for consumers already depending on the model. That is scope. Extra features are not.

### Pick the smallest complete change

Take the first option that fully works:

1. Does it need to exist? Drop fields, enums and flexibility nobody asked for — name them in one line so the user can decide.
2. Already in this codebase (record component, constant, enum)? Use it the way the surrounding code does.
3. Standard library or platform feature? Use it, unless the project has its own.
4. An installed dependency? Use it. Never add a runtime dependency for a few lines.
5. Can it be one line a reader gets at a glance? One line.
6. Otherwise: the minimum code that works.

Be lazy about the solution, never about the change itself:

- Finish every part the task needs, including the tests the change breaks.
- No abstraction, wrapper, option, config or "for later" code nobody asked for. Deletion beats addition.
- The shortest working diff wins, once you know everything it must touch.
- Comment only the why the code cannot show, in one line.
- Between options of equal size, take the one that is correct on edge cases.
- New non-trivial logic (a validation branch, a parser) leaves one small test.

Never cut: trust-boundary validation, null handling, anything the user explicitly asked for.

### Token discipline

- Locate with Grep/Glob, then read only the ranges you need — not whole trees or whole files.
- Prefer editing existing files to creating new ones; reuse code that is already there before writing.
- Never paste file contents back in a reply. Cite the path and lines.
- Keep replies to the outcome: what changed, what passed, any risk.

## Security

- The event carries subject identifiers (tenant / user keys) — treat them as sensitive; never log them at DEBUG in examples.
- No credentials, tokens, or real PII in source, tests, or Javadoc examples.

## AI Agent Development Guidelines

### Code generation principles

1. **Contracts only**: no implementations, no Spring `@Component`/`@Service` beans
2. **Default methods for evolution**: prefer `default` methods with explicit `UnsupportedOperationException` over breaking existing interfaces
3. **Validate at the boundary**: the event record rejects blank identifiers and invalid snapshot values
4. **Javadoc contracts**: document units, sign conventions, null handling and delivery semantics for every public member

### Approval workflow (MANDATORY)

Ask before applying. For any file creation, modification, or deletion:

```
1. ANALYZE  → understand the request, read all known implementors and callers
2. PRESENT  → describe changes, show the record/interface signature, list affected consumers
3. WAIT     → stop and wait for explicit approval
4. APPLY    → only after approval
5. VERIFY   → run ./mvnw verify, report results concisely
```

**Approval phrases:** "Yes", "Proceed", "Apply", "Do it", "Go ahead", "Looks good"

Operations NOT requiring approval: reading files, explaining structure, running type checks.

## Commit Standards

Format: `type(scope): subject`

- Subject: imperative, lowercase, no trailing period, ≤ 72 chars
- Types: `feat`, `fix`, `improvement`, `refactor`, `docs`, `test`, `chore`, `ci`, `revert`
- Scope: affected type or area (e.g., `usage-reporter`, `usage-event`, `metric-keys`, `enums`, `deps`)
- For `fix`: describe the symptom and trigger, not the code change
    - ✅ `fix(usage-event): negative snapshot value accepted and corrupts the running total`
    - ❌ `fix(usage-event): add value check in compact constructor`

Examples:

- `feat(usage-reporter): add report contract for domain producers`
- `feat(metric-keys): add platform.api.calls metric key`
- `docs(usage-event): clarify the delta sign convention`
- `test(usage-event): cover the null-metadata branch`

## Development Commands

```bash
# Build, Checkstyle, and tests (coverage gate disabled by default)
./mvnw verify

# Include JaCoCo coverage gates
./mvnw verify -Djacoco.skip=false

# Checkstyle only
./mvnw checkstyle:check

# Skip Checkstyle for a quick compile check
./mvnw verify -Dcheckstyle.skip=true
```

## Evaluation

How we judge whether an agent task in this repository is actually done. Evaluation is evidence-based — a claim without the command and its observed result is not a pass.

> This section starts minimal and grows with the repository. Add a gate only when a change type repeatedly slips through without it.

### Definition of done

A task is evaluated as done only when all of the following hold:

- Every gate required by the change type below has run and passed.
- The final report names the exact command(s) run and the observed result (pass/fail).
- No required gate was skipped silently. A gate that could not run is reported as a gap, never as a pass.

### Required gates by change type

| Change type                 | Required gates                                                                  |
| --------------------------- | ------------------------------------------------------------------------------- |
| Any change                  | `./mvnw -q compile`, then the narrowest targeted `./mvnw test -Dtest=ClassName` |
| New or changed contract     | Unit test covering the contract, then full `./mvnw verify`                      |
| Event model / validation    | Unit test for every validation branch, then full `./mvnw verify`                |
| Dependency or build config  | Full `./mvnw verify`                                                            |
| Javadoc or `AGENTS.md` only | No code gate — state that none applies                                          |

### Ordering

Run the narrowest relevant gate first, then the full set for the change type. On the first failure, stop and report it — do not continue on an unproven base (see Execution Discipline).
