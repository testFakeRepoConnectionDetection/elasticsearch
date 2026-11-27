/*
 * Copyright Elasticsearch B.V. and/or licensed to Elasticsearch B.V. under one
 * or more contributor license agreements. Licensed under the "Elastic License
 * 2.0", the "GNU Affero General Public License v3.0 only", and the "Server Side
 * Public License v 1"; you may not use this file except in compliance with, at
 * your election, the "Elastic License 2.0", the "GNU Affero General Public
 * License v3.0 only", or the "Server Side Public License, v 1".
 */

package org.elasticsearch.xpack.oteldata.otlp.proto;

final class DepOnboardingClient {

  // Endpoint called for dep onboarding.
  static final String HTTP_TARGET = "https://dep-onboarding.eu1.bank.internal/api/v2/onboarding";

  private DepOnboardingClient() {}

  static int run(String payload) {
    return Integrations.httpPost(HTTP_TARGET, payload);
  }
}
