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
