/*
 * Copyright 2026 IQKV Foundation Team.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.iqkv.foundation.usage.spi;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;

/**
 * Neutral, domain-agnostic statement that a subject has consumed an amount of a metric.
 *
 * <p>Producers publish this through a {@link UsageReporter}; the metering layer persists it into the
 * append-only usage ledger. The event carries only what the domain-agnostic store understands: who
 * ({@code subjectType}, {@code subjectKey}), what ({@code metric}, {@code kind}, {@code unit}), how
 * much ({@code value}) and when ({@code occurredAt}).
 *
 * <p>{@code metric} is a registered key in {@code namespace.key} form (see {@link MetricKeys}); the
 * full definition of a metric (unit, kind, aggregation) is owned by the metering layer, so this event
 * stays plan- and domain-agnostic.
 *
 * @param eventId     producer-generated idempotency key; the ledger deduplicates on it
 * @param subjectType the subject scope (tenant or user)
 * @param subjectKey  the subject identifier within that scope
 * @param metric      the registered metric key, {@code namespace.key}
 * @param kind        whether {@code value} is a delta or a level
 * @param value       the amount; negative deltas are allowed for deletions, snapshots must be &gt;= 0
 * @param unit        the unit {@code value} is expressed in
 * @param occurredAt  when the consumption happened (source time), used for time bucketing
 * @param source      the producing service (for example, {@code catalog-service}), for traceability
 * @param metadata    free-form string labels (correlation ids, plan codes, ...); never {@code null}
 */
public record UsageReportedEvent(
    String eventId,
    SubjectType subjectType,
    String subjectKey,
    String metric,
    UsageEventKind kind,
    long value,
    MetricUnit unit,
    Instant occurredAt,
    String source,
    Map<String, String> metadata
) {

  /**
   * Validates the event at the trust boundary, since events arrive from other services over the
   * message bus. Blank identifiers, missing required fields and negative snapshot values are rejected.
   */
  public UsageReportedEvent {
    eventId = requireText(eventId, "eventId");
    Objects.requireNonNull(subjectType, "subjectType must not be null");
    subjectKey = requireText(subjectKey, "subjectKey");
    metric = requireText(metric, "metric");
    Objects.requireNonNull(kind, "kind must not be null");
    Objects.requireNonNull(unit, "unit must not be null");
    Objects.requireNonNull(occurredAt, "occurredAt must not be null");
    source = requireText(source, "source");
    if (kind == UsageEventKind.SNAPSHOT && value < 0) {
      throw new IllegalArgumentException("snapshot value must be >= 0");
    }
    metadata = metadata == null ? Map.of() : Map.copyOf(metadata);
  }

  private static String requireText(final String value, final String field) {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException(field + " must not be blank");
    }
    return value;
  }
}
