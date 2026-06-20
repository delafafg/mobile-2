package ru.mirea.nefimov.securitymonitor.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

import ru.mirea.nefimov.securitymonitor.R;
import ru.mirea.nefimov.securitymonitor.domain.model.SecurityIncident;

public class IncidentAdapter extends RecyclerView.Adapter<IncidentAdapter.IncidentViewHolder> {
    public interface OnIncidentClickListener {
        void onIncidentClick(SecurityIncident incident);
    }

    private final List<SecurityIncident> items = new ArrayList<>();
    private final OnIncidentClickListener onIncidentClickListener;

    public IncidentAdapter(OnIncidentClickListener onIncidentClickListener) {
        this.onIncidentClickListener = onIncidentClickListener;
    }

    public void submitItems(List<SecurityIncident> incidents) {
        items.clear();
        if (incidents != null) {
            items.addAll(incidents);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public IncidentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_incident, parent, false);
        return new IncidentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull IncidentViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    class IncidentViewHolder extends RecyclerView.ViewHolder {
        private final TextView titleView;
        private final TextView riskView;
        private final TextView sourceView;
        private final TextView timeView;
        private final ImageView previewView;

        IncidentViewHolder(@NonNull View itemView) {
            super(itemView);
            titleView = itemView.findViewById(R.id.textIncidentTitle);
            riskView = itemView.findViewById(R.id.textIncidentRisk);
            sourceView = itemView.findViewById(R.id.textIncidentSource);
            timeView = itemView.findViewById(R.id.textIncidentTime);
            previewView = itemView.findViewById(R.id.imageIncident);
        }

        void bind(SecurityIncident incident) {
            titleView.setText(incident.getTitle());
            riskView.setText(itemView.getContext().getString(
                    R.string.incident_risk_template,
                    incident.getRiskLevel().name())
            );
            sourceView.setText(itemView.getContext().getString(
                    R.string.incident_source_template,
                    incident.getSource())
            );
            timeView.setText(incident.getEventTime());

            if (incident.getImageUrl() != null && !incident.getImageUrl().isEmpty()) {
                Glide.with(itemView.getContext())
                        .load(incident.getImageUrl())
                        .centerCrop()
                        .placeholder(R.drawable.bg_placeholder)
                        .into(previewView);
            } else {
                previewView.setImageResource(R.drawable.bg_placeholder);
            }

            itemView.setOnClickListener(v -> onIncidentClickListener.onIncidentClick(incident));
        }
    }
}
