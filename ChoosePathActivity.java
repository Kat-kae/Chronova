package com.example.chronovaapp; // Make sure this matches your package name

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

public class ChoosePathActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // This line links the Java file to the XML layout file
        setContentView(R.layout.activity_choose_path);
    }
}