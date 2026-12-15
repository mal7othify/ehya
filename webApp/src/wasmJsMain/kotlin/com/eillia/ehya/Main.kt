/*
 * Copyright 2026 Maryam Alhuthayfi
 * SPDX-License-Identifier: MIT
 */

package com.eillia.ehya

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.eillia.ehya.di.initKoin
import kotlinx.browser.document

/**
 * Runs when `index.html` appends `ehya.js`, which the landing page does only after "Play" is
 * pressed (or straight away when the URL ends in `#play`). The page has already shown the loading
 * overlay by then, so this only has to start Koin, drop the overlay and mount Compose into `#app`.
 */
@OptIn(ExperimentalComposeUiApi::class)
fun main() {
  initKoin()
  document.getElementById("loading")?.remove()
  ComposeViewport(viewportContainerId = "app") { EhyaApp() }
}
