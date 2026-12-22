package com.example.adminapp.activities;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.adminapp.R;

public class SettingsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feature_placeholder);
        TextView tv = findViewById(R.id.tvFeatureTitle);
        tv.setText("Settings (PIN, Remote Update, Logout)");
    }
}
