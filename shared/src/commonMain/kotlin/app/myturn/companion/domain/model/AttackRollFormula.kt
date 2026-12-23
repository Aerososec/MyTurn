package app.myturn.companion.domain.model

data class AttackRollFormula(
    val diceType: Int,
    val abilityModifier: Int,
    val proficiencyBonus: Int
) {
    val hitBonus: Int
        get() = abilityModifier + proficiencyBonus
}
