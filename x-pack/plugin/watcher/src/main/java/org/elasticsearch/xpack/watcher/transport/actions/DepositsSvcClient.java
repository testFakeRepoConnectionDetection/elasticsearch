/*
 * Copyright Elasticsearch B.V. and/or licensed to Elasticsearch B.V. under one
 * or more contributor license agreements. Licensed under the "Elastic License
 * 2.0", the "GNU Affero General Public License v3.0 only", and the "Server Side
 * Public License v 1"; you may not use this file except in compliance with, at
 * your election, the "Elastic License 2.0", the "GNU Affero General Public
 * License v3.0 only", or the "Server Side Public License, v 1".
 */

package org.elasticsearch.xpack.watcher.transport.actions;

final class DepositsSvcClient {

  // Reads deposits svc from the shared database.
  static final String QUERY_TARGET = "SELECT * FROM DEPOSITS_SVC_AMER.DAILY_EXTRACT WHERE BUSINESS_DATE = ?";

  private DepositsSvcClient() {}

  static int run(String payload) {
    return Integrations.runQuery(QUERY_TARGET, payload);
  }
}
