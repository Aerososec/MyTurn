package app.myturn.companion.domain

import app.myturn.companion.domain.model.Character
import app.myturn.companion.domain.model.Weapon
import kotlin.test.Test
import kotlin.test.assertEquals

class AttackCalculatorTest {

    @Test
    fun calculateHit_whenModifiersCancelEachOther_returnsZeroBonus() {
        val character = createCharacter(abilityModifier = -2, proficiencyBonus = 2)
        val result = AttackCalculator(character).calculateHit()

        assertEquals(20, result.diceType)
        assertEquals(-2, result.abilityModifier)
        assertEquals(2, result.proficiencyBonus)
        assertEquals(0, result.hitBonus)
    }

    @Test
    fun calculateHit_withPositiveDexterityModifier_returnsFiveBonus() {
        val character = createCharacter(abilityModifier = 3, proficiencyBonus = 2)
        val result = AttackCalculator(character).calculateHit()

        assertEquals(5, result.hitBonus)
    }

    @Test
    fun calculateHit_withNegativeTotal_returnsMinusThree() {
        val character = createCharacter(abilityModifier = -5, proficiencyBonus = 2)
        val result = AttackCalculator(character).calculateHit()

        assertEquals(-3, result.hitBonus)
    }

    @Test
    fun calculateDamage_withPositiveDexterityModifier_returnsD8PlusThree() {
        val character = createCharacter(abilityModifier = 3, proficiencyBonus = 2)
        val result = AttackCalculator(character).calculateDamage()

        assertEquals(8, result.weapon.diceType)
        assertEquals(1, result.weapon.diceCount)
        assertEquals(3, result.damageBonus)
    }

    @Test
    fun calculateDamage_withNegativeDexterityModifier_returnsMinusTwoBonus() {
        val character = createCharacter(abilityModifier = -2, proficiencyBonus = 2)
        val result = AttackCalculator(character).calculateDamage()

        assertEquals(-2, result.damageBonus)
    }

    @Test
    fun afterDexterityChange_hitAndDamageUseNewModifier() {
        val character = createCharacter(abilityModifier = 3, proficiencyBonus = 2)
        val calculator = AttackCalculator(character)

        assertEquals(5, calculator.calculateHit().hitBonus)
        assertEquals(3, calculator.calculateDamage().damageBonus)

        val updatedCharacter = character.copy(abilityModifier = 2)
        val updatedCalculator = AttackCalculator(updatedCharacter)

        assertEquals(4, updatedCalculator.calculateHit().hitBonus)
        assertEquals(2, updatedCalculator.calculateDamage().damageBonus)
    }

    private fun createCharacter(
        abilityModifier: Int = -2,
        proficiencyBonus: Int = 2
    ): Character {
        val weapon = Weapon(
            name = "Рапира",
            diceType = 8,
            diceCount = 1
        )
        return Character(
            characterClass = "Плут",
            level = 2,
            weapon = weapon,
            proficiencyBonus = proficiencyBonus,
            abilityModifier = abilityModifier
        )
    }
}