package com.example.a25445.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.a25445.GetLogin
import com.example.a25445.R
import com.example.a25445.databinding.AppStartBinding
import androidx.navigation.fragment.findNavController

class LoginFragment : Fragment() {

    private var _binding: AppStartBinding? = null
    private val binding get() = _binding!!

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
            val username = binding.editUsername.text.toString()
            val password = binding.editPassword.text.toString()

            val validator = GetLogin(username, password)

            if (!validator.logs()) {
                binding.editUsername.error = getString(R.string.error_invalid_username)
            } else if (validator.isSameAsPassword()) {
                binding.editPassword.error = getString(R.string.error_same_as_username)
            } else if (!validator.checkpw()) {
                binding.editPassword.error = getString(R.string.error_invalid_password)
            } else {
                Toast.makeText(requireContext(), getString(R.string.login_ok), Toast.LENGTH_SHORT).show()
            }
        }
        binding.buttonRegister.setOnClickListener {
            val action = LoginFragmentDirections.actionLoginFragmentToRegisterFragment()
            findNavController().navigate(action)
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}