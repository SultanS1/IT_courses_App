package test.com.presentation_auth.login

import test.com.core.architecture.BaseState

sealed interface LoginStates: BaseState {

    data class LoginFieldsState(
        val enabled: Boolean = false
    ) : LoginStates
    data class Error(
        val message: String
    ): LoginStates
}