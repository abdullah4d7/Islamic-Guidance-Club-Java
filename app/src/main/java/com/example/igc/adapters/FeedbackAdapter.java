package com.example.igc.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.igc.R;
import com.example.igc.models.Feedback;
import com.example.igc.utils.Constants;

import java.util.List;

public class FeedbackAdapter extends RecyclerView.Adapter<FeedbackAdapter.FeedbackViewHolder> {
    private List<Feedback> feedbackList;
    private Context context;

    public FeedbackAdapter(List<Feedback> feedbackList, Context context) {
        this.feedbackList = feedbackList;
        this.context = context;
    }

    @NonNull
    @Override
    public FeedbackViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_feedback, parent, false);
        return new FeedbackViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FeedbackViewHolder holder, int position) {
        Feedback feedback = feedbackList.get(position);
        holder.tvMessage.setText(feedback.getMessage());
        holder.tvTimestamp.setText(feedback.getTimestamp());
        String type = feedback.getType() != null ? feedback.getType() : Constants.TYPE_FEEDBACK;
        holder.tvType.setText(type.equals(Constants.TYPE_SUGGESTION) ? "Suggestion" : "Feedback");

        String name = feedback.getUserName() != null ? feedback.getUserName() : "Unknown";
        String email = feedback.getUserEmail() != null ? feedback.getUserEmail() : "Unknown";
        holder.tvUserName.setText("User: " + name);
        holder.tvUserEmail.setText("Email: " + email);
    }

    @Override
    public int getItemCount() {
        return feedbackList.size();
    }

    static class FeedbackViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        TextView tvMessage, tvUserName, tvUserEmail, tvTimestamp, tvType;

        FeedbackViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            tvMessage = itemView.findViewById(R.id.tvMessage);
            tvUserName = itemView.findViewById(R.id.tvUserName);
            tvUserEmail = itemView.findViewById(R.id.tvUserEmail);
            tvTimestamp = itemView.findViewById(R.id.tvTimestamp);
            tvType = itemView.findViewById(R.id.tvType);
        }
    }
}
