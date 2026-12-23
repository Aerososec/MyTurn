package app.myturn.companion

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import app.myturn.companion.presentation.attack.AttackIntent
import app.myturn.companion.presentation.attack.AttackScreen
import app.myturn.companion.presentation.attack.AttackViewModel

private val myTurnColors = lightColorScheme(
    primary = Color(0xFF146454),
    secondary = Color(0xFFA04825),
    background = Color(0xFFF0F4EF),
    surface = Color.White,
    onSurface = Color(0xFF16352F),
    onSurfaceVariant = Color(0xFF49615B),
    outlineVariant = Color(0xFFDCE6DF),
)

@Composable
@Preview
fun MyTurnApp() {
    val attackViewModel = viewModel { AttackViewModel() }
    val uiState by attackViewModel.uiState.collectAsStateWithLifecycle()

    MaterialTheme(colorScheme = myTurnColors) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            AttackScreen(
                uiState = uiState,
                onDecreaseModifier = {
                    attackViewModel.onIntent(AttackIntent.DecreaseModifier)
                },
                onIncreaseModifier = {
                    attackViewModel.onIntent(AttackIntent.IncreaseModifier)
                },
            )
        }
    }
}
