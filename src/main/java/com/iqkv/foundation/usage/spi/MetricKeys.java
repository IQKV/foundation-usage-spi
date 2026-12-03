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
 * Registered metric keys producers report against.
 *
 * <p>Metrics are addressed by a stable {@code namespace.key} string rather than a free-form name, so
 * a typo becomes a compile error instead of a silently orphaned metric. The full definition of each
 * metric (unit, kind, aggregation) lives in the metering layer's catalog; these constants are the
 * producer-facing keys only. Add a constant here when a metric graduates from proposal to use.
 */
public final class MetricKeys {

  /** Total bytes stored by a tenant across all of its assets. */
  public static final String CATALOG_STORAGE_BYTES = "catalog.storage.bytes";

  /** Number of assets stored by a tenant. */
  public static final String CATALOG_OBJECTS = "catalog.objects";

  /** Number of members in a tenant. */
  public static final String PLATFORM_MEMBERS = "platform.members";

  /** Number of API calls made by a tenant. */
  public static final String PLATFORM_API_CALLS = "platform.api.calls";

  private MetricKeys() {
    // Utility class
  }
}
