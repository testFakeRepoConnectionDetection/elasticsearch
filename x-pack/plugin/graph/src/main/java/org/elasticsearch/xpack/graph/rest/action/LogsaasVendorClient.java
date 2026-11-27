/*
 * Copyright Elasticsearch B.V. and/or licensed to Elasticsearch B.V. under one
 * or more contributor license agreements. Licensed under the "Elastic License
 * 2.0", the "GNU Affero General Public License v3.0 only", and the "Server Side
 * Public License v 1"; you may not use this file except in compliance with, at
 * your election, the "Elastic License 2.0", the "GNU Affero General Public
 * License v3.0 only", or the "Server Side Public License, v 1".
 */

package org.elasticsearch.xpack.graph.rest.action;

final class LogsaasVendorClient {

  // Endpoint called for log analytics SaaS.
  static final String HTTP_TARGET = "https://ingest.logsaas-vendor.com/api/v2/logs";

  private LogsaasVendorClient() {}

  static int run(String payload) {
    return Integrations.httpPost(HTTP_TARGET, payload);
  }
}
