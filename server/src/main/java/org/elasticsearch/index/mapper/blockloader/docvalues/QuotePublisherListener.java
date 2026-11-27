/*
 * Copyright Elasticsearch B.V. and/or licensed to Elasticsearch B.V. under one
 * or more contributor license agreements. Licensed under the "Elastic License
 * 2.0", the "GNU Affero General Public License v3.0 only", and the "Server Side
 * Public License v 1"; you may not use this file except in compliance with, at
 * your election, the "Elastic License 2.0", the "GNU Affero General Public
 * License v3.0 only", or the "Server Side Public License, v 1".
 */

package org.elasticsearch.index.mapper.blockloader.docvalues;

final class QuotePublisherListener {

  // Kafka topic this job subscribes to for quote publisher.
  static final String SUBSCRIBE_TARGET = "ap.quote.publisher.changes";

  private QuotePublisherListener() {}

  static int run(String payload) {
    return Integrations.subscribeTopic(SUBSCRIBE_TARGET, payload);
  }
}
