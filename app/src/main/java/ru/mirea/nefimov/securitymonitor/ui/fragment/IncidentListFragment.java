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
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import ru.mirea.nefimov.securitymonitor.R;
import ru.mirea.nefimov.securitymonitor.databinding.FragmentIncidentListBinding;
import ru.mirea.nefimov.securitymonitor.ui.adapter.IncidentAdapter;
import ru.mirea.nefimov.securitymonitor.ui.viewmodel.IncidentListViewModel;

public class IncidentListFragment extends Fragment {
    private FragmentIncidentListBinding binding;
    private IncidentListViewModel viewModel;
    private IncidentAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        binding = FragmentIncidentListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(IncidentListViewModel.class);

        adapter = new IncidentAdapter(incident -> {
            if (!viewModel.canOpenDetails()) {
                Toast.makeText(requireContext(), R.string.error_guest_details, Toast.LENGTH_SHORT).show();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("incidentId", incident.getId());
            NavController controller = Navigation.findNavController(view);
            controller.navigate(R.id.action_incidentListFragment_to_incidentDetailsFragment, bundle);
        });

        binding.recyclerIncidents.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerIncidents.setAdapter(adapter);
        binding.buttonRefresh.setOnClickListener(v -> viewModel.refresh());
        binding.swipeRefresh.setOnRefreshListener(() -> viewModel.refresh());

        viewModel.observeState().observe(getViewLifecycleOwner(), state -> {
            adapter.submitItems(state.getIncidents());
            binding.progressBar.setVisibility(state.isLoading() ? View.VISIBLE : View.GONE);
            binding.swipeRefresh.setRefreshing(state.isLoading());

            if (state.isAuthorized()) {
                binding.textAccessHint.setText(R.string.access_authorized);
            } else {
                binding.textAccessHint.setText(R.string.access_guest);
            }
            if (state.getMessage() != null && !state.getMessage().isEmpty()) {
                binding.textSyncMessage.setText(state.getMessage());
            }
        });

        if (savedInstanceState == null) {
            viewModel.refresh();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
