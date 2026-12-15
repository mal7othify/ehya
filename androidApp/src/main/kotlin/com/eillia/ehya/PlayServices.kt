/*
 * Copyright 2026 Maryam Alhuthayfi
 * SPDX-License-Identifier: MIT
 */

package com.eillia.ehya

import android.content.Context
import com.google.android.gms.common.ConnectionResult
import com.google.android.gms.common.GoogleApiAvailabilityLight

/** Whether the Google Play services app is installed and enabled on this device. */
object PlayServices {
  fun isAvailable(context: Context): Boolean =
    when (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context)) {
      ConnectionResult.SUCCESS,
      ConnectionResult.SERVICE_UPDATING,
      // An outdated copy still counts: Play updates it on its own and Firebase copes meanwhile.
      ConnectionResult.SERVICE_VERSION_UPDATE_REQUIRED -> true

      else -> false
    }
}
