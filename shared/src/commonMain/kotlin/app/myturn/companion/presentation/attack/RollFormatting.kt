package app.myturn.companion.presentation.attack

import app.myturn.companion.domain.model.AttackRollFormula
import app.myturn.companion.domain.model.DamageRollFormula
import app.myturn.companion.domain.model.Weapon
import kotlin.math.abs

internal fun AttackRollFormula.displayText(): String = formatRoll("d$diceType", hitBonus)

internal fun DamageRollFormula.displayText(): String = formatRoll(weapon.diceNotation(), damageBonus)

internal fun Weapon.diceNotation(): String = "${diceCount}d$diceType"

internal fun Int.signedText(): String = when {
    this > 0 -> "+$this"
    this < 0 -> "−${abs(this)}"
    else -> "0"
}

private fun formatRoll(dice: String, bonus: Int): String = when {
    bonus > 0 -> "$dice + $bonus"
    bonus < 0 -> "$dice − ${abs(bonus)}"
    else -> dice
}
