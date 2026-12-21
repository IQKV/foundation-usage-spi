/**
 * Service Provider Interface for contributing resource consumption to the platform metering layer.
 *
 * <p>Domain services report what a subject has consumed; the metering layer aggregates it and serves
 * graphs, quota gates, reports and — last — billing. This library defines only the neutral contracts:
 * the producer side ({@link com.iqkv.foundation.usage.spi.UsageReportedEvent},
 * {@link com.iqkv.foundation.usage.spi.UsageReporter} and the shared enums / metric keys) and the
 * source-of-truth side ({@link com.iqkv.foundation.usage.spi.UsageSnapshotProvider} and its request /
 * response records). The implementation and the store live in the metering service, never here.
 */
package com.iqkv.foundation.usage.spi;
