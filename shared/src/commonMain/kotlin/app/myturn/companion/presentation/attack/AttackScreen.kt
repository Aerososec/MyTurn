package app.myturn.companion.presentation.attack

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.myturn.companion.domain.model.Character
import myturn.shared.generated.resources.*
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun AttackScreen(
    uiState: AttackUiState,
    onDecreaseModifier: () -> Unit,
    onIncreaseModifier: () -> Unit,
) {

    var showDetails by rememberSaveable { mutableStateOf(false) }

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize().safeDrawingPadding(),
        contentAlignment = Alignment.Center,
    ) {
        val wide = maxWidth >= 760.dp && LocalDensity.current.fontScale <= 1.3f
        val content = Modifier
            .widthIn(max = if (wide) 920.dp else 480.dp)
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)

        if (wide) {
            Row(content, horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                AttackCard(uiState, onDecreaseModifier, onIncreaseModifier, Modifier.weight(1f))
                RollBreakdown(uiState, Modifier.weight(1f))
            }
        } else {
            Column(content, horizontalAlignment = Alignment.CenterHorizontally) {
                AttackCard(uiState, onDecreaseModifier, onIncreaseModifier)
                TextButton(onClick = { showDetails = !showDetails }) {
                    val label = if (showDetails) Res.string.hide_breakdown else Res.string.explain_rolls
                    Text(stringResource(label))
                }
                if (showDetails) RollBreakdown(uiState)
            }
        }
    }
}

@Composable
private fun AttackCard(
    state: AttackUiState,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(modifier, shape = MaterialTheme.shapes.extraLarge) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CharacterHeader(state.character)
            Column(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Text(stringResource(Res.string.dexterity_modifier), textAlign = TextAlign.Center)
                Row(
                    modifier = Modifier.widthIn(max = 208.dp).fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ModifierButton(
                        symbol = "−",
                        description = stringResource(Res.string.decrease_dexterity),
                        enabled = state.canDecreaseModifier,
                        onClick = onDecrease,
                    )
                    Text(
                        text = state.character.abilityModifier.signedText(),
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                    )
                    ModifierButton(
                        symbol = "+",
                        description = stringResource(Res.string.increase_dexterity),
                        enabled = state.canIncreaseModifier,
                        onClick = onIncrease,
                    )
                }
                HorizontalDivider()
                RollRow(
                    icon = Res.drawable.d20,
                    label = stringResource(Res.string.attack_roll),
                    formula = state.attackRollFormula.displayText(),
                    color = MaterialTheme.colorScheme.primary,
                )
                RollRow(
                    icon = Res.drawable.d8,
                    label = stringResource(Res.string.damage_roll),
                    formula = state.damageRollFormula.displayText(),
                    color = MaterialTheme.colorScheme.secondary,
                )
            }
        }
    }
}

@Composable
private fun CharacterHeader(character: Character) {
    BoxWithConstraints(
        modifier = Modifier.fillMaxWidth()
            .background(Brush.horizontalGradient(listOf(Color(0xFF103C36), Color(0xFF12574C))))
            .padding(horizontal = 24.dp, vertical = 14.dp),
        contentAlignment = Alignment.CenterStart,
    ) {
        val showRapier = maxWidth >= 104.dp + 168.dp * LocalDensity.current.fontScale
        Column(
            modifier = Modifier.padding(end = if (showRapier) 104.dp else 0.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = stringResource(Res.string.attack_setup),
                color = Color(0xFFFFDE97),
                style = MaterialTheme.typography.labelLarge,
            )
            Text(
                text = character.characterClass,
                color = Color.White,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = stringResource(Res.string.level_and_weapon, character.level, character.weapon.name),
                color = Color.White,
            )
        }
        if (showRapier) {
            Image(
                painter = painterResource(Res.drawable.rapier),
                contentDescription = null,
                modifier = Modifier.size(92.dp).align(Alignment.CenterEnd),
            )
        }
    }
}

@Composable
private fun ModifierButton(symbol: String, description: String, enabled: Boolean, onClick: () -> Unit) {
    FilledIconButton(onClick = onClick, enabled = enabled, modifier = Modifier.size(48.dp)) {
        Text(
            text = symbol,
            modifier = Modifier.clearAndSetSemantics { contentDescription = description },
            style = MaterialTheme.typography.headlineSmall,
        )
    }
}

@Composable
private fun RollRow(icon: DrawableResource, label: String, formula: String, color: Color) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        itemVerticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier.padding(end = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Image(painterResource(icon), contentDescription = null)
            Text(label, style = MaterialTheme.typography.titleMedium)
        }
        Text(
            text = formula,
            color = color,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
        )
    }
}

@Composable
private fun RollBreakdown(state: AttackUiState, modifier: Modifier = Modifier) {
    val attack = state.attackRollFormula
    val damage = state.damageRollFormula
    Surface(modifier, shape = MaterialTheme.shapes.extraLarge) {
        Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = stringResource(Res.string.explain_rolls),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = stringResource(Res.string.hit_bonus),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleMedium,
            )
            BreakdownRow(stringResource(Res.string.dexterity), attack.abilityModifier.signedText())
            BreakdownRow(stringResource(Res.string.proficiency), attack.proficiencyBonus.signedText())
            BreakdownRow(stringResource(Res.string.total), attack.hitBonus.signedText(), total = true)
            HorizontalDivider()
            Text(
                text = stringResource(Res.string.damage_roll),
                color = MaterialTheme.colorScheme.secondary,
                style = MaterialTheme.typography.titleMedium,
            )
            BreakdownRow(stringResource(Res.string.weapon_dice), damage.weapon.diceNotation())
            BreakdownRow(stringResource(Res.string.dexterity), damage.damageBonus.signedText())
            BreakdownRow(stringResource(Res.string.total), damage.displayText(), total = true)
            Text(
                text = stringResource(Res.string.proficiency_hint),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}

@Composable
private fun BreakdownRow(label: String, value: String, total: Boolean = false) {
    val weight = if (total) FontWeight.Bold else FontWeight.Normal
    FlowRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, modifier = Modifier.padding(end = 8.dp), fontWeight = weight)
        Text(value, fontWeight = weight)
    }
}
