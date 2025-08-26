package test.com.presentation_auth.login

import android.content.Intent
import android.net.Uri
import android.text.Editable
import android.text.TextWatcher
import by.kirich1409.viewbindingdelegate.viewBinding
import org.koin.androidx.viewmodel.ext.android.viewModel
import test.com.core.ui.BaseFragment
import test.com.presentation_auth.R
import test.com.presentation_auth.databinding.FragmentLoginBinding

class LoginFragment: BaseFragment<FragmentLoginBinding, LoginStates, LoginActions>(R.layout.fragment_login) {

    override val binding by viewBinding(FragmentLoginBinding::bind)

    override val viewModel: LoginViewModel by viewModel()

    override fun setupUI() {
        with(binding) {
            onFieldsChanged()

            loginButton.setOnClickListener {
                viewModel.submitAction(LoginActions.Login)
            }
            odnoklassnikiButton.setOnClickListener {
                openOdnoklassniki()
            }
            vkButton.setOnClickListener {
                openVk()
            }
            registrationButton.setOnClickListener {
                showErrorDialog("Registration")
            }
            forgotPasswordButton.setOnClickListener {
                showErrorDialog("Forgot password")
            }
        }
    }

    override fun renderState(state: LoginStates) {
        with(binding) {
            when (state) {
                is LoginStates.Error -> showErrorDialog(state.message)
                is LoginStates.LoginFieldsState -> {
                    loginButton.isEnabled = state.enabled
                }
            }
        }
    }

    private fun onFieldsChanged() {
        with(binding) {
            val watcher = object : TextWatcher {
                override fun afterTextChanged(s: Editable?) {
                    val email = emailField.text.toString()
                    val password = passwordField.text.toString()

                    viewModel.submitAction(LoginActions.ValidateFields(email, password))
                }

                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            }

            emailField.addTextChangedListener(watcher)
            passwordField.addTextChangedListener(watcher)
        }
    }

    private fun openOdnoklassniki() {
        val odnoklassnikiPackage = "ru.ok.android"
        val odnoklassnikiUrl = "https://ok.ru/"

        try {
            val intent = requireContext().packageManager.getLaunchIntentForPackage(odnoklassnikiPackage)
            if (intent != null) {
                startActivity(intent)
            } else {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(odnoklassnikiUrl)))
            }
        } catch (e: Exception) {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(odnoklassnikiUrl)))
        }
    }

    private fun openVk() {
        val vkPackage = "com.vkontakte.android"
        val vkUrl = "https://vk.com/"

        try {
            val intent = requireContext().packageManager.getLaunchIntentForPackage(vkPackage)
            if (intent != null) {
                startActivity(intent)
            } else {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(vkUrl)))
            }
        } catch (e: Exception) {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(vkUrl)))
        }
    }
}