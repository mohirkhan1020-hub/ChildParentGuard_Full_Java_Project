package com.example.adminapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.adminapp.R;
import com.example.adminapp.activities.ChoreManagerActivity;
import com.example.adminapp.activities.LocationMapActivity;
import com.example.adminapp.activities.OneWayAudioActivity;
import com.example.adminapp.activities.RemoteCameraActivity;
import com.example.adminapp.activities.ScreenMirrorActivity;

public class HomeFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_home, container, false);

        Button btnFreeze = v.findViewById(R.id.btnInstantFreeze);
        Button btnMap = v.findViewById(R.id.btnOpenMap);
        Button btnCam = v.findViewById(R.id.btnOpenCam);
        Button btnMirror = v.findViewById(R.id.btnOpenMirror);
        Button btnAudio = v.findViewById(R.id.btnOpenAudio);
        Button btnChores = v.findViewById(R.id.btnOpenChores);

        btnFreeze.setOnClickListener(view ->
            Toast.makeText(getContext(), "Instant Freeze command sent!", Toast.LENGTH_SHORT).show()
        );
        btnMap.setOnClickListener(view -> startActivity(new Intent(getContext(), LocationMapActivity.class)));
        btnCam.setOnClickListener(view -> startActivity(new Intent(getContext(), RemoteCameraActivity.class)));
        btnMirror.setOnClickListener(view -> startActivity(new Intent(getContext(), ScreenMirrorActivity.class)));
        btnAudio.setOnClickListener(view -> startActivity(new Intent(getContext(), OneWayAudioActivity.class)));
        btnChores.setOnClickListener(view -> startActivity(new Intent(getContext(), ChoreManagerActivity.class)));

        return v;
    }
}
