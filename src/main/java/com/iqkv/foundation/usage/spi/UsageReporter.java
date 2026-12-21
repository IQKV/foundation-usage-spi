package com.iqkv.foundation.usage.spi;

/**
 * Contract a domain service uses to contribute resource consumption to the platform metering layer.
 *
 * <p>This is the only dependency a producing service needs: it builds a neutral
 * {@link UsageReportedEvent} and hands it to a {@code UsageReporter}. The implementation (provided by
 * the metering layer, for example a RabbitMQ publisher bound to {@code iqkv.events}) decides how the
 * event reaches the ledger; the producer never depends on billing or on any domain of another service.
 *
 * <p>Implementations must be thread-safe and must not block the caller longer than the transport
 * requires. Reporting is best-effort and asynchronous from the ledger's point of view: a reported
 * event may be applied later, and duplicates are collapsed by the event's idempotency key.
 */
public interface UsageReporter {

  /**
   * Reports one usage statement for ingestion by the metering layer.
   *
   * @param event the usage statement to report; must not be null
   */
  void report(UsageReportedEvent event);
}
