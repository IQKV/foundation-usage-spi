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
    final var event = new UsageReportedEvent("e1", SubjectType.TENANT, "t1", "catalog.storage.bytes",
        UsageEventKind.DELTA, -1024L, MetricUnit.BYTES, Instant.EPOCH, "catalog-service", Map.of());

    assertEquals(-1024L, event.value());
  }

  @Test
  @DisplayName("a snapshot rejects a negative value")
  void shouldRejectNegativeSnapshot() {
    assertThrows(IllegalArgumentException.class, () -> new UsageReportedEvent("e1", SubjectType.TENANT, "t1",
        "catalog.objects", UsageEventKind.SNAPSHOT, -1L, MetricUnit.COUNT, Instant.EPOCH, "catalog-service",
        Map.of()));
  }

  @Test
  @DisplayName("null metadata becomes an empty map")
  void shouldDefaultNullMetadata() {
    final var event = new UsageReportedEvent("e1", SubjectType.USER, "u1", "platform.api.calls",
        UsageEventKind.DELTA, 1L, MetricUnit.COUNT, Instant.EPOCH, "iam-service", null);

    assertTrue(event.metadata().isEmpty());
  }

  @Test
  @DisplayName("a blank event id is rejected")
  void shouldRejectBlankEventId() {
    assertThrows(IllegalArgumentException.class, () -> new UsageReportedEvent("  ", SubjectType.TENANT, "t1",
        "catalog.objects", UsageEventKind.DELTA, 1L, MetricUnit.COUNT, Instant.EPOCH, "catalog-service",
        Map.of()));
  }

  @Test
  @DisplayName("a missing subject type is rejected")
  void shouldRejectNullSubjectType() {
    assertThrows(NullPointerException.class, () -> new UsageReportedEvent("e1", null, "t1", "catalog.objects",
        UsageEventKind.DELTA, 1L, MetricUnit.COUNT, Instant.EPOCH, "catalog-service", Map.of()));
  }
}
