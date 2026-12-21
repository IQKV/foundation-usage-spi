package com.iqkv.foundation.usage.spi;

/**
 * Scope a {@link UsageReportedEvent} is attributed to.
 *
 * <p>The pair {@code (subjectType, subjectKey)} identifies who consumed the resource, resolved the
 * same way the billing subject resolver already resolves a subscription subject.
 */
public enum SubjectType {

  /** Consumption attributed to a whole tenant (organisation). */
  TENANT,

  /** Consumption attributed to a single user. */
  USER
}
