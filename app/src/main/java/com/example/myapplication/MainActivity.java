package com.example.myapplication;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.ui.main.WelcomeFragment;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // affiche le cadre vide

        if (savedInstanceState == null) {
            // met l'écran d'accueil dans le cadre
            getSupportFragmentManager()
                    .beginTransaction()
                    .add(R.id.fragment_container, new WelcomeFragment())
                    .commit();
        }
    }
}