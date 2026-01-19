package com.example.igc.services;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;

import androidx.core.app.NotificationCompat;

import com.example.igc.R;
import com.example.igc.activities.MainActivity;

public class NaatService extends Service {
    private static final String CHANNEL_ID = "NAAT_PLAYER_CHANNEL";
    private static final int NOTIFICATION_ID = 2;
    private MediaPlayer mediaPlayer;
    private final IBinder binder = new LocalBinder();
    private boolean isPlaying = false;
    private String currentNaatUrl;

    public class LocalBinder extends Binder {
        NaatService getService() {
            return NaatService.this;
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return binder;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null) {
            String action = intent.getAction();
            if ("PAUSE".equals(action)) {
                pauseNaat();
            } else if ("STOP".equals(action)) {
                stopNaat();
            } else if (intent.hasExtra("naat_url")) {
                String naatUrl = intent.getStringExtra("naat_url");
                playNaat(naatUrl);
            }
        }
        return START_STICKY;
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Naat Player",
                    NotificationManager.IMPORTANCE_LOW
            );
            channel.setDescription("Background Naat player");
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

    public void playNaat(String naatUrl) {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }

        try {
            mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(naatUrl);
            mediaPlayer.prepareAsync();
            mediaPlayer.setOnPreparedListener(mp -> {
                mp.start();
                isPlaying = true;
                updateNotification(true);
            });
            mediaPlayer.setOnCompletionListener(mp -> {
                isPlaying = false;
                updateNotification(false);
            });
            currentNaatUrl = naatUrl;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void pauseNaat() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            isPlaying = false;
            updateNotification(false);
        }
    }

    public void resumeNaat() {
        if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
            mediaPlayer.start();
            isPlaying = true;
            updateNotification(true);
        }
    }

    public void stopNaat() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
            isPlaying = false;
            stopForeground(true);
            stopSelf();
        }
    }

    public boolean isPlaying() {
        return isPlaying && mediaPlayer != null && mediaPlayer.isPlaying();
    }

    private void updateNotification(boolean playing) {
        Intent notificationIntent = new Intent(this, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                this, 0, notificationIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        Intent pauseIntent = new Intent(this, NaatService.class);
        pauseIntent.setAction("PAUSE");
        PendingIntent pausePendingIntent = PendingIntent.getService(
                this, 0, pauseIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        Intent stopIntent = new Intent(this, NaatService.class);
        stopIntent.setAction("STOP");
        PendingIntent stopPendingIntent = PendingIntent.getService(
                this, 0, stopIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_logo)
                .setContentTitle("Naat Player")
                .setContentText(playing ? "Playing Naat" : "Paused")
                .setContentIntent(pendingIntent)
                .setOngoing(true)
                .addAction(R.drawable.ic_profile, playing ? "Pause" : "Play",
                        playing ? pausePendingIntent : pendingIntent)
                .addAction(R.drawable.ic_profile, "Stop", stopPendingIntent);

        startForeground(NOTIFICATION_ID, builder.build());
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
