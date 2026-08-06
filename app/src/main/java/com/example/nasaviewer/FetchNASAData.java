package com.example.nasaviewer;

import android.os.AsyncTask;
import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * AsyncTask to fetch NASA data from the APOD API.
 * This class handles the network request and parses the JSON response.
 */
public class FetchNASAData extends AsyncTask<String, Integer, String> {

    private OnDataFetchedListener listener;

    /**
     * Interface to communicate results back to the caller.
     */
    public interface OnDataFetchedListener {
        /**
         * Called on the UI thread before the task starts.
         */
        void onPreExecute();

        /**
         * Called on the UI thread after the task completes successfully.
         * @param result The JSON string result from the API.
         */
        void onPostExecute(String result);

        /**
         * Called on the UI thread if an error occurs.
         */
        void onError();
    }

    /**
     * Constructor for FetchNASAData.
     * @param listener The listener to handle callbacks.
     */
    public FetchNASAData(OnDataFetchedListener listener) {
        this.listener = listener;
    }

    @Override
    protected void onPreExecute() {
        if (listener != null) listener.onPreExecute();
    }

    /**
     * Performs the network request in the background.
     * @param params The date for which to fetch data (format: YYYY-MM-DD).
     * @return The JSON response string or null if an error occurred.
     */
    @Override
    protected String doInBackground(String... params) {
        String date = params[0];
        String apiKey = "DgPLcIlnmN0Cwrzcg3e9NraFaYLIDI68Ysc6Zh3d";
        String urlString = "https://api.nasa.gov/planetary/apod?api_key=" + apiKey + "&date=" + date;

        HttpURLConnection urlConnection = null;
        try {
            URL url = new URL(urlString);
            urlConnection = (HttpURLConnection) url.openConnection();
            BufferedReader reader = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));
            StringBuilder result = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                result.append(line);
            }
            return result.toString();
        } catch (Exception e) {
            Log.e("FetchNASAData", "Error fetching data", e);
            return null;
        } finally {
            if (urlConnection != null) {
                urlConnection.disconnect();
            }
        }
    }

    /**
     * Handles the result of the background task on the UI thread.
     * @param result The result string from doInBackground.
     */
    @Override
    protected void onPostExecute(String result) {
        if (result != null) {
            if (listener != null) listener.onPostExecute(result);
        } else {
            if (listener != null) listener.onError();
        }
    }
}
