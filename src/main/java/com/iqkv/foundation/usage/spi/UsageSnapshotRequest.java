package com.iqkv.foundation.usage.spi;

import java.util.List;
import java.util.Objects;

/**
 * Request for a domain service's authoritative current level of one or more metrics for a subject.
 *
 * <p>Sent by the metering layer's reconciliation job to the service that owns the metric. An empty
 * {@code metrics} list means "every reconcilable metric this service can report for the subject".
 *
 * @param subjectType the subject scope (tenant or user)
 * @param subjectKey  the subject identifier within that scope
 * @param metrics     the metric keys to reconcile; empty means all reconcilable metrics
 */
public record UsageSnapshotRequest(
    SubjectType subjectType,
    String subjectKey,
    List<String> metrics
) {

  /**
   * Validates the request at the trust boundary; the subject key must be present and the metric list
   * is frozen (a null list is treated as "all metrics").
   */
  public UsageSnapshotRequest {
    Objects.requireNonNull(subjectType, "subjectType must not be null");
    if (subjectKey == null || subjectKey.isBlank()) {
      throw new IllegalArgumentException("subjectKey must not be blank");
    }
    metrics = metrics == null ? List.of() : List.copyOf(metrics);
  }
}
