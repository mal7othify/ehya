/*
 * Copyright 2026 Maryam Alhuthayfi
 * SPDX-License-Identifier: MIT
 */

package com.eillia.ehya

import android.app.Application
import co.touchlab.kermit.Logger
import co.touchlab.kermit.Severity
import com.eillia.ehya.di.initKoin
import com.google.firebase.FirebaseApp

class EhyaApplication : Application() {
  override fun onCreate() {
    super.onCreate()
    Logger.setMinSeverity(if (BuildConfig.DEBUG) Severity.Verbose else Severity.Warn)
    initFirebaseIfSupported()
    initKoin(this)
  }

  /**
   * Firebase's automatic start-up (`FirebaseInitProvider`) is removed from the manifest, so
   * Messaging, Analytics and Crashlytics only come up on devices that have Google Play services.
   * Elsewhere nothing of Google's runs: no token requests, no measurement service, no uploads.
   */
  private fun initFirebaseIfSupported() {
    if (!PlayServices.isAvailable(this)) {
      Logger.i { "Google Play services unavailable; Firebase stays off" }
      return
    }
    FirebaseApp.initializeApp(this)
  }
}
