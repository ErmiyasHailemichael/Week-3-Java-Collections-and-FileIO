package com.pluralsight.Week3.Exercises.MiniLab;

public class VideoGame {
    private String title;
    private String platform;
    private String genre;
    private int year;
    private double rating;

    public VideoGame(String title, String platform, String genre, int year, double rating) {
        this.title = title;
        this.platform = platform;
        this.genre = genre;
        this.year = year;
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    // method
    // A method that can turn the object back into a CSV row in the same column order
    // as the header (toCsvString in Employee class Maaike's example)
    public String toCsvString() {
        return title + "," + platform + "," + genre + "," + year + "," + rating;
    }
}
