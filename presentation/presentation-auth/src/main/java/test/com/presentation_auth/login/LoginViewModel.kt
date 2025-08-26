package test.com.presentation_auth.login

import android.util.Patterns
import test.com.common.navigation.FeatureNavigationEvent
import test.com.common.navigation.NavigationManager
import test.com.core.architecture.BaseViewModel

class LoginViewModel(
    private val featureNavManager: NavigationManager
): BaseViewModel<LoginStates, LoginActions>(initialState = LoginStates.LoginFieldsState()) {

    override fun submitAction(action: LoginActions) {
        when(action) {
            is LoginActions.ValidateFields -> {
                _state.value =
                    LoginStates.LoginFieldsState(validEmailAddress(action.email) && action.password.isNotEmpty())
            }
            LoginActions.Login -> launch { featureNavManager.navigate(FeatureNavigationEvent.OpenFeatureMain) }
        }
    }

    private fun validEmailAddress(email: String): Boolean {
        return when {
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> false
            else -> true
        }
    }
}