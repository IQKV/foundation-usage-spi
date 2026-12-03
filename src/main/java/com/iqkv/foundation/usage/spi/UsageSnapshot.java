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
import java.util.Objects;

/**
 * One authoritative level a domain service reports for a metric it owns.
 *
 * <p>A snapshot is a level, never a delta: the metering layer folds it into the running total the
 * same way it folds a {@link UsageEventKind#SNAPSHOT} event, correcting any drift accumulated from
 * missed or mis-applied deltas.
 *
 * @param metric     the registered metric key, {@code namespace.key}
 * @param unit       the unit {@code value} is expressed in
 * @param value      the authoritative level; must be greater than or equal to zero
 * @param observedAt when the level was read from the source of truth
 */
public record UsageSnapshot(
    String metric,
    MetricUnit unit,
    long value,
    Instant observedAt
) {

  /**
   * Validates the snapshot at the trust boundary; a level must never be negative.
   */
  public UsageSnapshot {
    if (metric == null || metric.isBlank()) {
      throw new IllegalArgumentException("metric must not be blank");
    }
    Objects.requireNonNull(unit, "unit must not be null");
    Objects.requireNonNull(observedAt, "observedAt must not be null");
    if (value < 0) {
      throw new IllegalArgumentException("snapshot value must be >= 0");
    }
  }
}
