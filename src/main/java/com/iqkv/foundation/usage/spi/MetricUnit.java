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
