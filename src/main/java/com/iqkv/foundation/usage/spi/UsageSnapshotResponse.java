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
