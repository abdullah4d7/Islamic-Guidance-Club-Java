package com.example.igc.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.igc.R;
import com.example.igc.utils.Constants;

public class MediaViewerActivity extends AppCompatActivity {
    private ImageView ivImage;
    private VideoView vvVideo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_media_viewer);

        String mediaUrl = getIntent().getStringExtra("media_url");
        String mediaType = getIntent().getStringExtra("media_type");

        ivImage = findViewById(R.id.ivImage);
        vvVideo = findViewById(R.id.vvVideo);

        if (Constants.MEDIA_IMAGE.equals(mediaType)) {
            ivImage.setVisibility(ImageView.VISIBLE);
            vvVideo.setVisibility(VideoView.GONE);
            Glide.with(this).load(mediaUrl).into(ivImage);
        } else if (Constants.MEDIA_VIDEO.equals(mediaType)) {
            ivImage.setVisibility(ImageView.GONE);
            vvVideo.setVisibility(VideoView.VISIBLE);
            vvVideo.setVideoPath(mediaUrl);
            vvVideo.start();
        }
    }
}
