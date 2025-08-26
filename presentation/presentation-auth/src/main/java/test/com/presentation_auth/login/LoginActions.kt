package test.com.presentation_auth.login

import test.com.core.architecture.BaseAction

sealed interface LoginActions: BaseAction {
    data class ValidateFields(
        val email: String,
        val password: String
    ) : LoginActions
    data object Login : LoginActions
}