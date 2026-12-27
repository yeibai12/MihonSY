package eu.kanade.presentation.more.settings.widget

import android.os.Build
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import eu.kanade.domain.ui.model.ThemeMode
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.components.material.ConnectedTab
import tachiyomi.presentation.core.i18n.stringResource

private val options = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
    mapOf(
        ThemeMode.SYSTEM to MR.strings.theme_system,
        ThemeMode.LIGHT to MR.strings.theme_light,
        ThemeMode.DARK to MR.strings.theme_dark,
    )
} else {
    mapOf(
        ThemeMode.LIGHT to MR.strings.theme_light,
        ThemeMode.DARK to MR.strings.theme_dark,
    )
}

@Composable
internal fun AppThemeModePreferenceWidget(
    value: ThemeMode,
    onItemClick: (ThemeMode) -> Unit,
) {
    BasePreferenceWidget(
        subcomponent = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectableGroup()
                    .padding(horizontal = PrefsHorizontalPadding),
            ) {
                options.forEach { (mode, labelRes) ->
                    Box(Modifier.weight(1f)) {
                        ConnectedTab(
                            role = Role.RadioButton,
                            selected = mode == value,
                            onClick = { onItemClick(mode) },
                        ) {
                            Text(
                                text = stringResource(labelRes),
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                }
            }
        },
    )
}
