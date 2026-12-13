package com.example.a25445.register

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

import com.example.a25445.databinding.AccountRegisterBinding
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle

import com.example.a25445.R
import com.example.a25445.RegisterResult
import com.example.a25445.RegisterViewModel
import kotlinx.coroutines.launch
import androidx.navigation.fragment.findNavController

class RegisterFragment : Fragment() {
    private var _binding: AccountRegisterBinding? = null
    private val binding get() = _binding!!
    private val viewModel: RegisterViewModel by viewModels()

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
            viewModel.register(email,username,password,confirmation)
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { result ->
                    when (result) {
                        RegisterResult.IDLE -> { }
                        RegisterResult.INVALID_EMAIL ->
                            binding.email.error = getString(R.string.error_register_email)
                        RegisterResult.INVALID_USERNAME ->
                            binding.editUsername.error = getString(R.string.error_register_username)
                        RegisterResult.INVALID_PASSWORD ->
                            binding.editPassword.error = getString(R.string.error_register_password)
                        RegisterResult.PASSWORD_MISMATCH ->
                            binding.editConfirmPassword.error = getString(R.string.error_password_mismatch)
                        RegisterResult.EMAIL_TAKEN ->
                            binding.email.error = getString(R.string.error_email_taken)
                            RegisterResult.SUCCESS -> {
                            Toast.makeText(requireContext(), getString(R.string.register_ok), Toast.LENGTH_SHORT).show()
                            findNavController().popBackStack()
                        }
                        RegisterResult.USERNAME_TAKEN ->
                            binding.editUsername.error = getString(R.string.error_username_taken)
                    }
                    viewModel.resetState()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
