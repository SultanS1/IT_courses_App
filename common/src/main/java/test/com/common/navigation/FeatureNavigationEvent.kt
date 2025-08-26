package test.com.common.navigation

sealed interface FeatureNavigationEvent {
    data object OpenFeatureOnboarding : FeatureNavigationEvent
    data object OpenFeatureAuth : FeatureNavigationEvent
    data object OpenFeatureMain : FeatureNavigationEvent
    data object PopUp : FeatureNavigationEvent
}