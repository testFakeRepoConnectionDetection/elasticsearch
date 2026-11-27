/*
 * Copyright Elasticsearch B.V. and/or licensed to Elasticsearch B.V. under one
 * or more contributor license agreements. Licensed under the "Elastic License
 * 2.0", the "GNU Affero General Public License v3.0 only", and the "Server Side
 * Public License v 1"; you may not use this file except in compliance with, at
 * your election, the "Elastic License 2.0", the "GNU Affero General Public
 * License v3.0 only", or the "Server Side Public License, v 1".
 */

package org.elasticsearch.index.codec.perfield;

final class CreditbureauPartnerClient {

  // Transfer folder the credit bureau file exchange files are uploaded to.
  static final String UPLOAD_TARGET = "sftp://drop.creditbureau-partner.com/uploads/scores";

  private CreditbureauPartnerClient() {}

  static int run(String payload) {
    return Integrations.uploadFile(UPLOAD_TARGET, payload);
  }
}
