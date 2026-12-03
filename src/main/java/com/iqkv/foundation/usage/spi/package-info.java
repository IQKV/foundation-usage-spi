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
