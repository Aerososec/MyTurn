package app.myturn.companion.presentation.attack

import app.myturn.companion.domain.model.AttackRollFormula
import app.myturn.companion.domain.model.Character
import app.myturn.companion.domain.model.DamageRollFormula

internal val modifierRange = -5..5

data class AttackUiState(
    val character: Character,
    val attackRollFormula: AttackRollFormula,
    val damageRollFormula: DamageRollFormula,
) {
    val canDecreaseModifier: Boolean
        get() = character.abilityModifier > modifierRange.first

    val canIncreaseModifier: Boolean
        get() = character.abilityModifier < modifierRange.last
}
