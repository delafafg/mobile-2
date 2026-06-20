package ru.mirea.nefimov.securitymonitor.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;

import ru.mirea.nefimov.securitymonitor.R;
import ru.mirea.nefimov.securitymonitor.databinding.FragmentIncidentDetailsBinding;
import ru.mirea.nefimov.securitymonitor.domain.model.SecurityIncident;
import ru.mirea.nefimov.securitymonitor.ui.viewmodel.IncidentDetailsViewModel;

public class IncidentDetailsFragment extends Fragment {
    private static final String ARG_INCIDENT_ID = "incidentId";

    private FragmentIncidentDetailsBinding binding;
    private IncidentDetailsViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        binding = FragmentIncidentDetailsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(IncidentDetailsViewModel.class);
        viewModel.observeIncident().observe(getViewLifecycleOwner(), this::renderIncident);

        Bundle args = getArguments();
        if (args != null) {
            String incidentId = args.getString(ARG_INCIDENT_ID, "");
            viewModel.loadIncident(incidentId);
        }
    }

    private void renderIncident(SecurityIncident incident) {
        if (incident == null) {
            binding.textTitle.setText(R.string.incident_not_found);
            return;
        }
        binding.textTitle.setText(incident.getTitle());
        binding.textDescription.setText(incident.getDescription());
        binding.textRisk.setText(getString(R.string.incident_risk_template, incident.getRiskLevel().name()));
        binding.textSource.setText(getString(R.string.incident_source_template, incident.getSource()));
        binding.textTime.setText(incident.getEventTime());
        binding.textStatus.setText(incident.isResolved() ? R.string.status_resolved : R.string.status_active);
        Glide.with(requireContext())
                .load(incident.getImageUrl())
                .placeholder(R.drawable.bg_placeholder)
                .centerCrop()
                .into(binding.imageIncident);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
