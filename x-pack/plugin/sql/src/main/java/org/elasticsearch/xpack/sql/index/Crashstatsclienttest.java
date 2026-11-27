/*
 * Copyright Elasticsearch B.V. and/or licensed to Elasticsearch B.V. under one
 * or more contributor license agreements. Licensed under the "Elastic License
 * 2.0", the "GNU Affero General Public License v3.0 only", and the "Server Side
 * Public License v 1"; you may not use this file except in compliance with, at
 * your election, the "Elastic License 2.0", the "GNU Affero General Public
 * License v3.0 only", or the "Server Side Public License, v 1".
 */

package org.elasticsearch.xpack.sql.index;

final class Crashstatsclienttest {

  // Endpoint called for the test double of crash stats.
  static final String HTTP_TARGET = "http://crash-stats.telemetry.svc.cluster.local:8080/api/v1/runs";

  private Crashstatsclienttest() {}

  static int run(String payload) {
    return Integrations.httpPost(HTTP_TARGET, payload);
  }
}
