package app.myturn.companion.presentation.attack

import androidx.lifecycle.ViewModel
import app.myturn.companion.domain.AttackCalculator
import app.myturn.companion.domain.model.Character
import app.myturn.companion.domain.model.Weapon
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

private val sampleRogue = Character(
    characterClass = "Плут",
    level = 2,
    weapon = Weapon(name = "Рапира", diceType = 8, diceCount = 1),
    proficiencyBonus = 2,
    abilityModifier = 3,
)

class AttackViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(createUiState(sampleRogue))
    val uiState: StateFlow<AttackUiState> = _uiState.asStateFlow()

    fun onIntent(intent: AttackIntent) {
        _uiState.update { current ->
            reduce(current, intent)
        }
    }

    private fun reduce(current: AttackUiState, intent: AttackIntent): AttackUiState {
        val delta = when (intent) {
            AttackIntent.DecreaseModifier -> -1
            AttackIntent.IncreaseModifier -> 1
        }

        val character = current.character
        val newModifier = character.abilityModifier + delta
        if (newModifier !in modifierRange) return current

        return createUiState(character.copy(abilityModifier = newModifier))
    }

    private fun createUiState(character: Character): AttackUiState {
        val calculator = AttackCalculator(character)
        return AttackUiState(
            character = character,
            attackRollFormula = calculator.calculateHit(),
            damageRollFormula = calculator.calculateDamage(),
        )
    }
}
