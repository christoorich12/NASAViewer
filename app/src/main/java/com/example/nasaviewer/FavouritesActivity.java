package com.example.nasaviewer;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertDialog;
import java.util.ArrayList;

/**
 * FavouritesActivity displays a list of NASA items saved by the user.
 * Users can view details of an item by tapping on it, or delete it by long-pressing.
 */
public class FavouritesActivity extends BaseActivity {

    private ListView favouritesList;
    private ArrayList<NASAItem> items;
    private ArrayAdapter<NASAItem> adapter;
    private NASADatabaseHelper dbHelper;

    /**
     * Initializes the activity, sets up the list view and database helper, and loads the favourites.
     * @param savedInstanceState If the activity is being re-initialized after previously being shut down then this Bundle contains the data it most recently supplied.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favourites);
        setupNavigation();

        favouritesList = findViewById(R.id.favourites_list);
        dbHelper = new NASADatabaseHelper(this);
        loadFavourites();

        favouritesList.setOnItemClickListener((parent, view, position, id) -> {
            NASAItem item = items.get(position);
            DetailFragment fragment = DetailFragment.newInstance(
                    item.getTitle(), item.getDate(), item.getExplanation(), item.getUrl(), item.getHdurl(), true);
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.drawer_layout, fragment)
                    .addToBackStack(null)
                    .commit();
        });

        favouritesList.setOnItemLongClickListener((parent, view, position, id) -> {
            showDeleteDialog(items.get(position), position);
            return true;
        });
    }

    /**
     * Loads the favourite NASA items from the database into the list view.
     */
    private void loadFavourites() {
        items = new ArrayList<>();
        Cursor cursor = dbHelper.getAllFavourites();
        if (cursor.moveToFirst()) {
            do {
                items.add(new NASAItem(
                        cursor.getLong(cursor.getColumnIndexOrThrow(NASADatabaseHelper.COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(NASADatabaseHelper.COL_TITLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(NASADatabaseHelper.COL_DATE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(NASADatabaseHelper.COL_EXPLANATION)),
                        cursor.getString(cursor.getColumnIndexOrThrow(NASADatabaseHelper.COL_URL)),
                        cursor.getString(cursor.getColumnIndexOrThrow(NASADatabaseHelper.COL_HDURL))
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
        favouritesList.setAdapter(adapter);
    }

    /**
     * Shows a confirmation dialog to delete a selected NASA item from favourites.
     * @param item The NASAItem to be deleted.
     * @param position The position of the item in the list.
     */
    private void showDeleteDialog(NASAItem item, int position) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.delete_confirm_title)
                .setMessage(R.string.delete_confirm_message)
                .setPositiveButton(R.string.delete, (dialog, which) -> {
                    dbHelper.deleteFavourite(item.getId());
                    items.remove(position);
                    adapter.notifyDataSetChanged();
                })
                .setNegativeButton(android.R.string.cancel, null)
                .show();
    }

    /**
     * Displays a help dialog with instructions for the favourites activity.
     */
    @Override
    protected void showHelpDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.help)
                .setMessage(R.string.help_favourites)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }
}
