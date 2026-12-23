package app.myturn.companion.presentation.attack

sealed interface AttackIntent {
    data object DecreaseModifier : AttackIntent
    data object IncreaseModifier : AttackIntent
}
