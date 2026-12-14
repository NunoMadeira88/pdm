package com.example.a25445.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.a25445.R
import com.example.a25445.databinding.AppStartBinding
import androidx.navigation.fragment.findNavController
import com.example.a25445.LoginViewModel
import kotlinx.coroutines.launch
import com.example.a25445.LoginResult

class LoginFragment : Fragment() {
    private var _binding: AppStartBinding? = null
    private val binding get() = _binding!!
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = AppStartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonLogin.setOnClickListener {
            val username = binding.editUsername.text.toString().trim()
            val password = binding.editPassword.text.toString()
            viewModel.login(username,password)



        }
        binding.buttonRegister.setOnClickListener {
            findNavController().navigate(LoginFragmentDirections.actionLoginFragmentToRegisterFragment())

        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { result ->
                    when (result) {
                        LoginResult.IDLE -> { }
                        LoginResult.INVALID_USERNAME ->
                            binding.editUsername.error = getString(R.string.error_invalid_username)
                        LoginResult.SAME_AS_USERNAME ->
                            binding.editPassword.error = getString(R.string.error_same_as_username)
                        LoginResult.INVALID_PASSWORD ->
                            binding.editPassword.error = getString(R.string.error_invalid_password)
                        LoginResult.WRONG_CREDENTIALS ->
                            binding.editPassword.error = getString(R.string.error_wrong_credentials)
                        LoginResult.SUCCESS -> {
                            Toast.makeText(requireContext(), getString(R.string.login_ok), Toast.LENGTH_SHORT).show()
                            findNavController().navigate(LoginFragmentDirections.actionLoginFragmentToHomefragment())
                        }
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
