package com.example.nasaviewer;

import android.content.ContentValues;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/**
 * Fragment that displays details of a NASA item, including its title, date, and explanation.
 * It also provides links to view the image or HD image and an option to save to favourites.
 */
public class DetailFragment extends Fragment {

    private String title, date, explanation, url, hdurl;
    private boolean isFromFavourites;

    /**
     * Factory method to create a new instance of this fragment using the provided parameters.
     * @param title The title of the NASA item.
     * @param date The date of the NASA item.
     * @param explanation The explanation text.
     * @param url The standard image URL.
     * @param hdurl The high-definition image URL.
     * @param isFromFavourites Whether this item is already in favourites (hides the save button).
     * @return A new instance of fragment DetailFragment.
     */
    public static DetailFragment newInstance(String title, String date, String explanation, String url, String hdurl, boolean isFromFavourites) {
        DetailFragment fragment = new DetailFragment();
        Bundle args = new Bundle();
        args.putString("title", title);
        args.putString("date", date);
        args.putString("explanation", explanation);
        args.putString("url", url);
        args.putString("hdurl", hdurl);
        args.putBoolean("isFromFavourites", isFromFavourites);
        fragment.setArguments(args);
        return fragment;
    }

    /**
     * Called to do initial creation of a fragment.
     * @param savedInstanceState If the fragment is being re-created from a previous saved state, this is the state.
     */
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            title = getArguments().getString("title");
            date = getArguments().getString("date");
            explanation = getArguments().getString("explanation");
            url = getArguments().getString("url");
            hdurl = getArguments().getString("hdurl");
            isFromFavourites = getArguments().getBoolean("isFromFavourites");
        }
    }

    /**
     * Called to have the fragment instantiate its user interface view.
     */
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        TextView titleView = view.findViewById(R.id.detail_title);
        TextView dateView = view.findViewById(R.id.detail_date);
        TextView explanationView = view.findViewById(R.id.detail_explanation);
        TextView urlView = view.findViewById(R.id.detail_url);
        TextView hdurlView = view.findViewById(R.id.detail_hdurl);
        Button saveButton = view.findViewById(R.id.save_button);

        titleView.setText(getString(R.string.title_label, title));
        dateView.setText(getString(R.string.date_label, date));
        explanationView.setText(explanation);
        urlView.setText(getString(R.string.url_label, url));
        hdurlView.setText(getString(R.string.hdurl_label, hdurl));

        urlView.setOnClickListener(v -> openUrl(url));
        hdurlView.setOnClickListener(v -> openUrl(hdurl));

        if (isFromFavourites) {
            saveButton.setVisibility(View.GONE);
        } else {
            saveButton.setOnClickListener(v -> saveToFavourites());
        }

        return view;
    }

    /**
     * Opens the provided URL in an external browser.
     * @param urlString The URL to open.
     */
    private void openUrl(String urlString) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(urlString));
        startActivity(intent);
    }

    /**
     * Saves the current NASA item to the favourites database.
     */
    private void saveToFavourites() {
        NASADatabaseHelper dbHelper = new NASADatabaseHelper(getContext());
        ContentValues values = new ContentValues();
        values.put(NASADatabaseHelper.COL_TITLE, title);
        values.put(NASADatabaseHelper.COL_DATE, date);
        values.put(NASADatabaseHelper.COL_EXPLANATION, explanation);
        values.put(NASADatabaseHelper.COL_URL, url);
        values.put(NASADatabaseHelper.COL_HDURL, hdurl);

        long id = dbHelper.insertFavourite(values);
        if (id != -1) {
            Toast.makeText(getContext(), R.string.toast_success, Toast.LENGTH_SHORT).show();
        }
    }
}
