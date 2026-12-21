package com.iqkv.foundation.usage.spi;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class UsageSnapshotTest {

  @Test
  @DisplayName("a null metric list means all metrics")
  void shouldDefaultNullMetrics() {
    final var request = new UsageSnapshotRequest(SubjectType.TENANT, "t1", null);

    assertTrue(request.metrics().isEmpty());
  }

  @Test
  @DisplayName("a blank subject key is rejected")
  void shouldRejectBlankSubjectKey() {
    assertThrows(IllegalArgumentException.class,
        () -> new UsageSnapshotRequest(SubjectType.TENANT, "  ", List.of()));
  }

  @Test
  @DisplayName("a negative level is rejected")
  void shouldRejectNegativeLevel() {
    assertThrows(IllegalArgumentException.class,
        () -> new UsageSnapshot("catalog.objects", MetricUnit.COUNT, -1L, Instant.EPOCH));
  }

  @Test
  @DisplayName("a blank metric is rejected")
  void shouldRejectBlankMetric() {
    assertThrows(IllegalArgumentException.class,
        () -> new UsageSnapshot("  ", MetricUnit.COUNT, 1L, Instant.EPOCH));
  }

  @Test
  @DisplayName("a null snapshot list becomes empty")
  void shouldDefaultNullSnapshots() {
    final var response = new UsageSnapshotResponse(null);

    assertTrue(response.snapshots().isEmpty());
  }
}
