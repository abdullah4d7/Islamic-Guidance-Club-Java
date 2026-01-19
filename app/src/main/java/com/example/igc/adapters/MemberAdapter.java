package com.example.igc.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.igc.R;
import com.example.igc.models.Member;

import java.util.List;

public class MemberAdapter extends RecyclerView.Adapter<MemberAdapter.MemberViewHolder> {
    private List<Member> members;
    private Context context;

    public MemberAdapter(List<Member> members, Context context) {
        this.members = members;
        this.context = context;
    }

    @NonNull
    @Override
    public MemberViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_member, parent, false);
        return new MemberViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MemberViewHolder holder, int position) {
        Member member = members.get(position);
        holder.tvName.setText(member.getName());
        holder.tvRole.setText(member.getRole());
        holder.tvContact.setText(member.getContact());
        holder.tvDescription.setText(member.getDescription());

        if (member.getImageUrl() != null && !member.getImageUrl().isEmpty()) {
            Glide.with(context)
                    .load(member.getImageUrl())
                    .placeholder(R.drawable.ic_profile)
                    .into(holder.ivMemberImage);
        }
    }

    @Override
    public int getItemCount() {
        return members.size();
    }

    static class MemberViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        ImageView ivMemberImage;
        TextView tvName, tvRole, tvContact, tvDescription;

        MemberViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            ivMemberImage = itemView.findViewById(R.id.ivMemberImage);
            tvName = itemView.findViewById(R.id.tvName);
            tvRole = itemView.findViewById(R.id.tvRole);
            tvContact = itemView.findViewById(R.id.tvContact);
            tvDescription = itemView.findViewById(R.id.tvDescription);
        }
    }
}
