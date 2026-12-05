// SPDX-License-Identifier: AGPL-3.0-only
// Uygulamanın ana ekranı, Profil ve Ayarlar bölümlerinin altında görünen geliştirici imzası.
package com.couchsubs.mobile.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.couchsubs.mobile.R
import androidx.compose.ui.res.stringResource

@Composable
fun DeveloperSignature() {
    Column(
        Modifier.fillMaxWidth().padding(top = Tokens.Space.screen),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Tokens.Space.hair),
    ) {
        Text(stringResource(R.string.developer_label), style = Tokens.Type.caption, color = Tokens.Color.secondary)
        Text("ST Studio", style = Tokens.Type.headline, color = Tokens.Color.text)
    }
}
