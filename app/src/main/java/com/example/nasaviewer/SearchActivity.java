package com.example.nasaviewer;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import com.google.android.material.snackbar.Snackbar;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * SearchActivity allows the user to select a date and fetch the NASA APOD for that date.
 * It also saves the last searched date using SharedPreferences.
 */
public class SearchActivity extends BaseActivity implements FetchNASAData.OnDataFetchedListener {

    private DatePicker datePicker;
    private Button searchButton;
    private ProgressBar progressBar;
    private SharedPreferences sharedPreferences;

    /**
     * Initializes the activity, sets up the UI, and loads the last searched date.
     * @param savedInstanceState If the activity is being re-initialized after previously being shut down then this Bundle contains the data it most recently supplied.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);
        setupNavigation();

        datePicker = findViewById(R.id.date_picker);
        searchButton = findViewById(R.id.search_button);
        progressBar = findViewById(R.id.progress_bar);

        sharedPreferences = getSharedPreferences("NASA_PREFS", Context.MODE_PRIVATE);
        String lastDate = sharedPreferences.getString("last_date", "");
        if (!lastDate.isEmpty()) {
            String[] parts = lastDate.split("-");
            if (parts.length == 3) {
                datePicker.updateDate(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]) - 1, Integer.parseInt(parts[2]));
            }
        }

        searchButton.setOnClickListener(v -> {
            int year = datePicker.getYear();
            int month = datePicker.getMonth() + 1;
            int day = datePicker.getDayOfMonth();
            String dateString = String.format("%04d-%02d-%02d", year, month, day);

            // Save last searched date
            sharedPreferences.edit().putString("last_date", dateString).apply();

            new FetchNASAData(this).execute(dateString);
        });
    }

    /**
     * Shows the progress bar before starting the data fetch.
     */
    @Override
    public void onPreExecute() {
        progressBar.setVisibility(View.VISIBLE);
    }

    /**
     * Handles the fetched JSON result, parses it, and displays the details in a fragment.
     * @param result The JSON result string from the NASA API.
     */
    @Override
    public void onPostExecute(String result) {
        progressBar.setVisibility(View.GONE);
        try {
            JSONObject json = new JSONObject(result);
            String title = json.getString("title");
            String date = json.getString("date");
            String explanation = json.getString("explanation");
            String url = json.getString("url");
            String hdurl = json.optString("hdurl", url);

            DetailFragment fragment = DetailFragment.newInstance(title, date, explanation, url, hdurl, false);
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();

            Toast.makeText(this, R.string.toast_success, Toast.LENGTH_SHORT).show();

        } catch (JSONException e) {
            onError();
        }
    }

    /**
     * Displays a snackbar message if the data fetch fails.
     */
    @Override
    public void onError() {
        progressBar.setVisibility(View.GONE);
        Snackbar.make(findViewById(android.R.id.content), R.string.snackbar_error, Snackbar.LENGTH_LONG).show();
    }

    /**
     * Displays a help dialog with instructions for the search activity.
     */
    @Override
    protected void showHelpDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.help)
                .setMessage(R.string.help_search)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }
}
