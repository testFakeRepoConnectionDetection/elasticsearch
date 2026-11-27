/*
 * Copyright Elasticsearch B.V. and/or licensed to Elasticsearch B.V. under one
 * or more contributor license agreements. Licensed under the "Elastic License
 * 2.0", the "GNU Affero General Public License v3.0 only", and the "Server Side
 * Public License v 1"; you may not use this file except in compliance with, at
 * your election, the "Elastic License 2.0", the "GNU Affero General Public
 * License v3.0 only", or the "Server Side Public License, v 1".
 */

package org.elasticsearch.xpack.analytics.aggregations.metrics;

final class SnapshotApiPublish {

  // Kafka topic the snapshot api are published to.
  static final String PUBLISH_TARGET = "search-platform.snapshot-api.events.v1";

  private SnapshotApiPublish() {}

  static int run(String payload) {
    return Integrations.publishEvent(PUBLISH_TARGET, payload);
  }
}
