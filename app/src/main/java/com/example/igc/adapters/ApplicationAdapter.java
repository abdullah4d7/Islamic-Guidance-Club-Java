package com.example.igc.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.igc.R;
import com.example.igc.models.Application;
import com.example.igc.utils.Constants;

import java.util.List;

public class ApplicationAdapter extends RecyclerView.Adapter<ApplicationAdapter.ApplicationViewHolder> {
    private List<Application> applications;
    private Context context;
    private OnApproveListener onApproveListener;
    private OnRejectListener onRejectListener;

    public interface OnApproveListener {
        void onApprove(Application application, int position);
    }

    public interface OnRejectListener {
        void onReject(Application application, int position);
    }

    public ApplicationAdapter(List<Application> applications, Context context) {
        this.applications = applications;
        this.context = context;
    }

    public void setOnApproveListener(OnApproveListener listener) {
        this.onApproveListener = listener;
    }

    public void setOnRejectListener(OnRejectListener listener) {
        this.onRejectListener = listener;
    }

    @NonNull
    @Override
    public ApplicationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_application, parent, false);
        return new ApplicationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ApplicationViewHolder holder, int position) {
        Application application = applications.get(position);
        holder.tvName.setText(application.getUserName());
        holder.tvEmail.setText(application.getUserEmail());
        holder.tvPosition.setText(application.getPosition());
        holder.tvMessage.setText(application.getMessage());
        holder.tvStatus.setText(application.getStatus());
        holder.tvTimestamp.setText(application.getTimestamp());

        if (Constants.STATUS_PENDING.equals(application.getStatus())) {
            holder.btnApprove.setVisibility(View.VISIBLE);
            holder.btnReject.setVisibility(View.VISIBLE);
        } else {
            holder.btnApprove.setVisibility(View.GONE);
            holder.btnReject.setVisibility(View.GONE);
        }

        holder.btnApprove.setOnClickListener(v -> {
            if (onApproveListener != null) {
                onApproveListener.onApprove(application, position);
            }
        });

        holder.btnReject.setOnClickListener(v -> {
            if (onRejectListener != null) {
                onRejectListener.onReject(application, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return applications.size();
    }

    static class ApplicationViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        TextView tvName, tvEmail, tvPosition, tvMessage, tvStatus, tvTimestamp;
        Button btnApprove, btnReject;

        ApplicationViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            tvName = itemView.findViewById(R.id.tvName);
            tvEmail = itemView.findViewById(R.id.tvEmail);
            tvPosition = itemView.findViewById(R.id.tvPosition);
            tvMessage = itemView.findViewById(R.id.tvMessage);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvTimestamp = itemView.findViewById(R.id.tvTimestamp);
            btnApprove = itemView.findViewById(R.id.btnApprove);
            btnReject = itemView.findViewById(R.id.btnReject);
        }
    }
}
