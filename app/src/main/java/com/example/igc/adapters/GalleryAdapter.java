package com.example.igc.adapters;

import android.content.Context;
import android.content.Intent;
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
import com.example.igc.activities.MediaViewerActivity;
import com.example.igc.models.EventMedia;
import com.example.igc.utils.Constants;

import java.util.List;

public class GalleryAdapter extends RecyclerView.Adapter<GalleryAdapter.GalleryViewHolder> {
    private List<EventMedia> mediaList;
    private Context context;

    public GalleryAdapter(List<EventMedia> mediaList, Context context) {
        this.mediaList = mediaList;
        this.context = context;
    }

    @NonNull
    @Override
    public GalleryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_gallery, parent, false);
        return new GalleryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GalleryViewHolder holder, int position) {
        EventMedia media = mediaList.get(position);
        
        if (Constants.MEDIA_IMAGE.equals(media.getMediaType())) {
            holder.ivPlayIcon.setVisibility(View.GONE);
            if (media.getMediaUrl() != null && !media.getMediaUrl().isEmpty()) {
                Glide.with(context)
                        .load(media.getMediaUrl())
                        .placeholder(R.drawable.ic_event)
                        .into(holder.ivMedia);
            }
        } else if (Constants.MEDIA_VIDEO.equals(media.getMediaType())) {
            holder.ivPlayIcon.setVisibility(View.VISIBLE);
            // For video, you might want to load a thumbnail
            Glide.with(context)
                    .load(media.getMediaUrl())
                    .placeholder(R.drawable.ic_event)
                    .into(holder.ivMedia);
        }

        if (media.getCaption() != null && !media.getCaption().isEmpty()) {
            holder.tvCaption.setText(media.getCaption());
            holder.tvCaption.setVisibility(View.VISIBLE);
        } else {
            holder.tvCaption.setVisibility(View.GONE);
        }

        holder.cardView.setOnClickListener(v -> {
            // Open full screen media viewer
            Intent intent = new Intent(context, MediaViewerActivity.class);
            intent.putExtra("media_url", media.getMediaUrl());
            intent.putExtra("media_type", media.getMediaType());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return mediaList.size();
    }

    static class GalleryViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        ImageView ivMedia, ivPlayIcon;
        TextView tvCaption;

        GalleryViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            ivMedia = itemView.findViewById(R.id.ivMedia);
            ivPlayIcon = itemView.findViewById(R.id.ivPlayIcon);
            tvCaption = itemView.findViewById(R.id.tvCaption);
        }
    }
}
