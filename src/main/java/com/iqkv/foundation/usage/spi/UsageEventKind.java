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
