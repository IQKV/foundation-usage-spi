package com.iqkv.foundation.usage.spi;

/**
 * Contract a domain service implements to expose the authoritative current levels for the metrics it
 * owns — the source of truth the metering layer reconciles gauges against.
 *
 * <p>The metering layer pulls this on a schedule, per subject, and folds the returned levels into the
 * ledger as {@link UsageEventKind#SNAPSHOT} events. This corrects drift that accumulates from missed
 * or mis-applied {@link UsageEventKind#DELTA} events, so for gauge-style metrics the source of truth
 * is always the domain, never the ledger.
 *
 * <p>Implementations are typically Spring REST controllers mounted under the service's own
 * {@code /api/v1/<domain>} prefix, so the full path is, for example,
 * {@code /api/v1/catalog/internal/usage/snapshot}.
 */
public interface UsageSnapshotProvider {

  /**
   * Conventional endpoint path, relative to the service's {@code /api/v1/<domain>} prefix.
   */
  String PATH = "/internal/usage/snapshot";

  /**
   * Returns the authoritative levels for the requested subject and metrics.
   *
   * @param request the subject and the metric keys to reconcile; never {@code null}
   * @return the levels this service can report; omitted metrics are left untouched by the caller
   */
  UsageSnapshotResponse snapshot(UsageSnapshotRequest request);
}
