package app.myturn.companion.domain

import app.myturn.companion.domain.model.AttackRollFormula
import app.myturn.companion.domain.model.Character
import app.myturn.companion.domain.model.DamageRollFormula

class AttackCalculator(
    private val character: Character
) {
    fun calculateHit() : AttackRollFormula{
        return AttackRollFormula(
            diceType = 20,
            abilityModifier = character.abilityModifier,
            proficiencyBonus = character.proficiencyBonus
        )
    }

    fun calculateDamage() : DamageRollFormula {
        return DamageRollFormula(
            weapon = character.weapon,
            damageBonus = character.abilityModifier
        )
    }
}