package com.example.nasaviewer;

import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;

/**
 * The main entry activity of the application.
 */
public class MainActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setupNavigation();
    }

    @Override
    protected void showHelpDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.help)
                .setMessage(R.string.help_home)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }
}
