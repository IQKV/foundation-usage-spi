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
