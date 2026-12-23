package app.myturn.companion.domain.model

data class Character(
    val characterClass: String,
    val level: Int,
    val weapon: Weapon,
    val proficiencyBonus: Int,
    val abilityModifier: Int
)
