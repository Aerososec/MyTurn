package app.myturn.companion.presentation.attack

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AttackViewModelTest {
    @Test
    fun initialState_showsLevelTwoRogueWithRapier() {
        val state = AttackViewModel().uiState.value

        assertEquals("Плут", state.character.characterClass)
        assertEquals(2, state.character.level)
        assertEquals("Рапира", state.character.weapon.name)
        assertEquals(3, state.character.abilityModifier)
        assertEquals("d20 + 5", state.attackRollFormula.displayText())
        assertEquals("1d8 + 3", state.damageRollFormula.displayText())
        assertTrue(state.canDecreaseModifier)
        assertTrue(state.canIncreaseModifier)
    }

    @Test
    fun decreaseModifier_updatesBothFormulasAndKeepsPreviousSnapshot() {
        val viewModel = AttackViewModel()
        val before = viewModel.uiState.value

        viewModel.decreaseModifier()

        val after = viewModel.uiState.value
        assertEquals(before.character.copy(abilityModifier = 2), after.character)
        assertEquals(2, after.attackRollFormula.abilityModifier)
        assertEquals(2, after.attackRollFormula.proficiencyBonus)
        assertEquals("d20 + 4", after.attackRollFormula.displayText())
        assertEquals("1d8 + 2", after.damageRollFormula.displayText())
        assertEquals(3, before.character.abilityModifier)
        assertEquals(5, before.attackRollFormula.hitBonus)
        assertEquals(3, before.damageRollFormula.damageBonus)

        viewModel.increaseModifier()
        assertEquals(before, viewModel.uiState.value)
    }

    @Test
    fun decreaseModifier_omitsZeroBonusesAndKeepsBreakdown() {
        val viewModel = AttackViewModel()

        repeat(3) { viewModel.decreaseModifier() }
        val zeroDexterity = viewModel.uiState.value
        assertEquals("0", zeroDexterity.character.abilityModifier.signedText())
        assertEquals("d20 + 2", zeroDexterity.attackRollFormula.displayText())
        assertEquals("1d8", zeroDexterity.damageRollFormula.displayText())

        repeat(2) { viewModel.decreaseModifier() }
        val zeroHitBonus = viewModel.uiState.value
        assertEquals("−2", zeroHitBonus.attackRollFormula.abilityModifier.signedText())
        assertEquals("+2", zeroHitBonus.attackRollFormula.proficiencyBonus.signedText())
        assertEquals("0", zeroHitBonus.attackRollFormula.hitBonus.signedText())
        assertEquals("d20", zeroHitBonus.attackRollFormula.displayText())
        assertEquals("1d8 − 2", zeroHitBonus.damageRollFormula.displayText())
    }

    @Test
    fun increaseModifier_atMaximum_ignoresExtraPressesAndAllowsDecrease() {
        val viewModel = AttackViewModel()
        repeat(2) { viewModel.increaseModifier() }
        val maximum = viewModel.uiState.value

        assertEquals(5, maximum.character.abilityModifier)
        assertEquals("d20 + 7", maximum.attackRollFormula.displayText())
        assertEquals("1d8 + 5", maximum.damageRollFormula.displayText())
        assertFalse(maximum.canIncreaseModifier)
        assertTrue(maximum.canDecreaseModifier)
        repeat(3) { viewModel.increaseModifier() }
        assertEquals(maximum, viewModel.uiState.value)

        viewModel.decreaseModifier()
        assertEquals(4, viewModel.uiState.value.character.abilityModifier)
        assertTrue(viewModel.uiState.value.canIncreaseModifier)
    }

    @Test
    fun decreaseModifier_atMinimum_ignoresExtraPressesAndAllowsIncrease() {
        val viewModel = AttackViewModel()
        repeat(8) { viewModel.decreaseModifier() }
        val minimum = viewModel.uiState.value

        assertEquals(-5, minimum.character.abilityModifier)
        assertEquals("d20 − 3", minimum.attackRollFormula.displayText())
        assertEquals("1d8 − 5", minimum.damageRollFormula.displayText())
        assertTrue(minimum.canIncreaseModifier)
        assertFalse(minimum.canDecreaseModifier)
        repeat(3) { viewModel.decreaseModifier() }
        assertEquals(minimum, viewModel.uiState.value)

        viewModel.increaseModifier()
        assertEquals(-4, viewModel.uiState.value.character.abilityModifier)
        assertTrue(viewModel.uiState.value.canDecreaseModifier)
    }
}
