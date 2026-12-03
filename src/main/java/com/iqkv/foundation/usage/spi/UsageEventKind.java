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
 * How the {@code value} of a {@link UsageReportedEvent} is applied to the recorded consumption.
 *
 * <p>The metering layer stores both kinds in the same append-only ledger; the consumer decides how to
 * fold each one into the current totals.
 */
public enum UsageEventKind {

  /**
   * A change in consumption; {@code value} is added to the running total (negative for deletes).
   */
  DELTA,

  /**
   * A point-in-time level; {@code value} replaces the running total and must be greater than or equal to zero.
   */
  SNAPSHOT
}
