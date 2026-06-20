package ru.mirea.nefimov.securitymonitor.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import ru.mirea.nefimov.securitymonitor.R;
import ru.mirea.nefimov.securitymonitor.databinding.FragmentLoginBinding;
import ru.mirea.nefimov.securitymonitor.ui.viewmodel.AuthViewModel;

public class LoginFragment extends Fragment {
    private FragmentLoginBinding binding;
    private AuthViewModel authViewModel;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        binding = FragmentLoginBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        authViewModel = new ViewModelProvider(requireActivity()).get(AuthViewModel.class);

        binding.textMockHint.setText(getString(R.string.mock_credentials_hint));
        binding.buttonLogin.setOnClickListener(v -> authViewModel.login(
                binding.inputUsername.getText() != null ? binding.inputUsername.getText().toString() : "",
                binding.inputPassword.getText() != null ? binding.inputPassword.getText().toString() : ""
        ));
        binding.buttonGuestMode.setOnClickListener(v -> {
            authViewModel.logout();
            Toast.makeText(requireContext(), R.string.working_as_guest, Toast.LENGTH_SHORT).show();
        });

        authViewModel.observeAuthMessage().observe(getViewLifecycleOwner(), message -> {
            if (message != null && !message.isEmpty()) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
            }
        });
        authViewModel.observeSession().observe(getViewLifecycleOwner(), session -> {
            if (session != null) {
                binding.textSessionState.setText(getString(
                        R.string.current_session_template,
                        session.getUsername(),
                        session.getRole().name()
                ));
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
