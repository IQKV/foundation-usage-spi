package com.iqkv.foundation.usage.spi;

/**
 * Unit a metric value is expressed in. Used for formatting and axis labelling, never for arithmetic.
 */
public enum MetricUnit {

  /** A number of bytes. */
  BYTES,

  /** A number of discrete things (objects, products, posts, tokens, requests, ...). */
  COUNT,

  /** A duration in milliseconds. */
  DURATION_MS,

  /** A monetary amount in the currency's minor unit (for example, cents). */
  CURRENCY_MINOR,

  /** A dimensionless ratio. */
  RATIO
}
