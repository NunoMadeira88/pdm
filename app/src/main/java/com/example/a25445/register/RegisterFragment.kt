package com.example.a25445.register

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.a25445.RegisterValidator
import com.example.a25445.databinding.AccountRegisterBinding
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.example.a25445.R

class RegisterFragment : Fragment() {

    private var _binding: AccountRegisterBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = AccountRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonRegister.setOnClickListener {
            val email = binding.email.text.toString().trim()
            val username = binding.editUsername.text.toString().trim()
            val password = binding.editPassword.text.toString()
            val confirmation = binding.editConfirmPassword.text.toString()

            val validator = RegisterValidator(email, username, password, confirmation)

            if (!validator.isEmailValid()) {
                binding.email.error = getString(R.string.error_register_email)
            } else if (!validator.isUsernameValid()) {
                binding.editUsername.error = getString(R.string.error_register_username)
            } else if (!validator.isPasswordValid()) {
                binding.editPassword.error = getString(R.string.error_register_password)
            } else if (!validator.isPasswordConfirmed(password, confirmation)) {
                binding.editConfirmPassword.error = getString(R.string.error_password_mismatch)
            } else {
                Toast.makeText(requireContext(), getString(R.string.register_ok), Toast.LENGTH_SHORT).show()
                findNavController().popBackStack()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}