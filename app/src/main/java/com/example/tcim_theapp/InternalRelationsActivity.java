package com.example.tcim_theapp;

import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.ui.PlayerView;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;



public class InternalRelationsActivity extends AppCompatActivity {
    private SimpleExoPlayer player1;
    private ImageButton btn1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_internal_relations);



        PlayerView view1 = findViewById(R.id.firma2Video);
        btn1 = findViewById(R.id.btnPlayPause1);


        File f1 = copyAssetToCache("firma2.mp4");
        File f2 = copyAssetToCache("firma1.mp4");

        player1 = new SimpleExoPlayer.Builder(this).build();

        view1.setPlayer(player1);

        player1.setMediaItem(MediaItem.fromUri(Uri.fromFile(f1)));

        player1.prepare();

        btn1.setOnClickListener(v -> togglePlayback(player1, btn1));






    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }


    private void togglePlayback(SimpleExoPlayer player, ImageButton button) {
        if (player == player1) {
            if (player1.isPlaying()) {
                player1.pause();
                button.setImageResource(R.drawable.ic_play_circle);
            } else {
                player1.play();
                button.setImageResource(R.drawable.ic_pause_circle);
            }
        }
    }


    private File copyAssetToCache(String filename) {
        File file = new File(getCacheDir(), filename);
        try (InputStream inputStream = getAssets().open(filename);
             OutputStream outputStream = new FileOutputStream(file)) {
            byte[] buffer = new byte[1024];
            int read;
            while ((read = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, read);
            }
            outputStream.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return file;
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (player1 != null) {
            player1.release();
            player1 = null;
        }

    }


}
