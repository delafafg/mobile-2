package ru.mirea.nefimov.securitymonitor.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import ru.mirea.nefimov.securitymonitor.R;
import ru.mirea.nefimov.securitymonitor.databinding.FragmentProfileBinding;
import ru.mirea.nefimov.securitymonitor.ui.viewmodel.AuthViewModel;

public class ProfileFragment extends Fragment {
    private FragmentProfileBinding binding;
    private AuthViewModel authViewModel;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        authViewModel = new ViewModelProvider(requireActivity()).get(AuthViewModel.class);

        authViewModel.observeSession().observe(getViewLifecycleOwner(), session -> {
            if (session == null) {
                return;
            }
            binding.textUsername.setText(getString(R.string.profile_username_template, session.getUsername()));
            binding.textRole.setText(getString(R.string.profile_role_template, session.getRole().name()));
            binding.textAccessState.setText(session.isAuthorized()
                    ? R.string.access_authorized
                    : R.string.access_guest);
            binding.buttonLogout.setEnabled(session.isAuthorized());
        });

        binding.buttonLogout.setOnClickListener(v -> authViewModel.logout());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
