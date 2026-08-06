package com.example.nasaviewer;

import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;

/**
 * AboutActivity displays general information about the application, including version, author, and description.
 */
public class AboutActivity extends BaseActivity {

    /**
     * Initializes the activity and sets up the layout.
     * @param savedInstanceState If the activity is being re-initialized after previously being shut down then this Bundle contains the data it most recently supplied.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);
        setupNavigation();
    }

    /**
     * Displays a help dialog for the About activity.
     */
    @Override
    protected void showHelpDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.help)
                .setMessage(R.string.help_about)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }
}
