package com.iqkv.foundation.usage.spi;

import java.util.List;

/**
 * Authoritative levels a domain service returns for a {@link UsageSnapshotRequest}.
 *
 * <p>A metric the service cannot report is simply omitted from {@code snapshots}; the metering layer
 * leaves the recorded level untouched for omitted metrics.
 *
 * @param snapshots the reported levels; never {@code null}
 */
public record UsageSnapshotResponse(
    List<UsageSnapshot> snapshots
) {

  /**
   * Freezes the snapshot list at the trust boundary; a null list is treated as "nothing to report".
   */
  public UsageSnapshotResponse {
    snapshots = snapshots == null ? List.of() : List.copyOf(snapshots);
  }
}
