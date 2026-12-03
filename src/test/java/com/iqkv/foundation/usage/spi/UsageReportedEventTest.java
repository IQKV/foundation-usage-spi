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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;
import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class UsageReportedEventTest {

  @Test
  @DisplayName("a delta accepts a negative value for deletions")
  void shouldAcceptNegativeDelta() {
    final var event = new UsageReportedEvent("e1", SubjectType.TENANT, "t1", MetricKeys.CATALOG_STORAGE_BYTES,
        UsageEventKind.DELTA, -1024L, MetricUnit.BYTES, Instant.EPOCH, "catalog-service", Map.of());

    assertEquals(-1024L, event.value());
  }

  @Test
  @DisplayName("a snapshot rejects a negative value")
  void shouldRejectNegativeSnapshot() {
    assertThrows(IllegalArgumentException.class, () -> new UsageReportedEvent("e1", SubjectType.TENANT, "t1",
        MetricKeys.CATALOG_OBJECTS, UsageEventKind.SNAPSHOT, -1L, MetricUnit.COUNT, Instant.EPOCH, "catalog-service",
        Map.of()));
  }

  @Test
  @DisplayName("null metadata becomes an empty map")
  void shouldDefaultNullMetadata() {
    final var event = new UsageReportedEvent("e1", SubjectType.USER, "u1", MetricKeys.PLATFORM_API_CALLS,
        UsageEventKind.DELTA, 1L, MetricUnit.COUNT, Instant.EPOCH, "iam-service", null);

    assertTrue(event.metadata().isEmpty());
  }

  @Test
  @DisplayName("a blank event id is rejected")
  void shouldRejectBlankEventId() {
    assertThrows(IllegalArgumentException.class, () -> new UsageReportedEvent("  ", SubjectType.TENANT, "t1",
        MetricKeys.CATALOG_OBJECTS, UsageEventKind.DELTA, 1L, MetricUnit.COUNT, Instant.EPOCH, "catalog-service",
        Map.of()));
  }

  @Test
  @DisplayName("a missing subject type is rejected")
  void shouldRejectNullSubjectType() {
    assertThrows(NullPointerException.class, () -> new UsageReportedEvent("e1", null, "t1", MetricKeys.CATALOG_OBJECTS,
        UsageEventKind.DELTA, 1L, MetricUnit.COUNT, Instant.EPOCH, "catalog-service", Map.of()));
  }
}
