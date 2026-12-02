package com.example.englishapp1;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;

public class MusicService extends Service {
    private static final int[] TRACKS = {
            R.raw.music0, R.raw.music1, R.raw.music2, R.raw.music3, R.raw.music4, R.raw.music5
    };

    private MediaPlayer player;
    private final Handler progressHandler = new Handler(Looper.getMainLooper());
    private final Runnable progressUpdate = new Runnable() {
        @Override
        public void run() {
            if (player == null) {
                return;
            }
            Message message = MusicActicity.handler.obtainMessage();
            Bundle progress = new Bundle();
            progress.putInt("duration", player.getDuration());
            progress.putInt("currentPosition", player.getCurrentPosition());
            message.setData(progress);
            message.sendToTarget();
            if (player.isPlaying()) {
                progressHandler.postDelayed(this, 250);
            }
        }
    };

    @Override
    public IBinder onBind(Intent intent) {
        return new MusicControl();
    }

    private void updateProgress() {
        progressHandler.removeCallbacks(progressUpdate);
        progressUpdate.run();
    }

    private void releasePlayer() {
        progressHandler.removeCallbacks(progressUpdate);
        if (player != null) {
            player.release();
            player = null;
        }
    }

    class MusicControl extends Binder {
        boolean play(int index) {
            if (index < 0 || index >= TRACKS.length) {
                return false;
            }
            releasePlayer();
            player = MediaPlayer.create(MusicService.this, TRACKS[index]);
            if (player == null) {
                return false;
            }
            player.setOnCompletionListener(finished -> updateProgress());
            player.start();
            updateProgress();
            return true;
        }

        void pausePlay() {
            if (player != null && player.isPlaying()) {
                player.pause();
                updateProgress();
            }
        }

        boolean continuePlay() {
            if (player == null) {
                return false;
            }
            player.start();
            updateProgress();
            return true;
        }

        void seekTo(int position) {
            if (player != null) {
                player.seekTo(position);
                updateProgress();
            }
        }
    }

    @Override
    public void onDestroy() {
        releasePlayer();
        super.onDestroy();
    }
}
