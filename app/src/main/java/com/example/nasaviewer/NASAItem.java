package com.example.nasaviewer;

/**
 * Model class representing a NASA Astronomy Picture of the Day item.
 */
public class NASAItem {
    private long id;
    private String title;
    private String date;
    private String explanation;
    private String url;
    private String hdurl;

    /**
     * Constructor for NASAItem.
     * @param id The database ID of the item.
     * @param title The title of the image.
     * @param date The date of the image.
     * @param explanation The explanation text.
     * @param url The standard URL of the image.
     * @param hdurl The high-definition URL of the image.
     */
    public NASAItem(long id, String title, String date, String explanation, String url, String hdurl) {
        this.id = id;
        this.title = title;
        this.date = date;
        this.explanation = explanation;
        this.url = url;
        this.hdurl = hdurl;
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public String getDate() { return date; }
    public String getExplanation() { return explanation; }
    public String getUrl() { return url; }
    public String getHdurl() { return hdurl; }

    @Override
    public String toString() {
        return date + " - " + title;
    }
}
