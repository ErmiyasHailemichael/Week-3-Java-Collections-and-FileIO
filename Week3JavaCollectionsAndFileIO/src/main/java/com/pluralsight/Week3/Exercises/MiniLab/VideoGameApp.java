package com.pluralsight.Week3.Exercises.MiniLab;

import java.io.*;
import java.util.ArrayList;

/**
 * Create a new VideoGame in code (your choice of game).
 * Open videogames.csv for appending using BufferedWriter.
 * Write a newline and then the game as a CSV row (use your helper from step 1).
 * Re-run your reader to confirm the file now has one more row
 */
public class VideoGameApp {
    public static void main(String[] args) throws FileNotFoundException {
        ArrayList<VideoGame> videoGames = new ArrayList<>();

        try{
            BufferedReader br = new BufferedReader(new FileReader("data/videogames.csv"));

            String headerLine = br.readLine();
            System.out.println("Header: " + headerLine);

            String line;
            while((line = br.readLine()) != null){
                if (line.trim().isEmpty()){
                    continue;
                }
                String[] parts = line.split(",");
                if(parts.length != 5){
                    System.out.println("Invalid line format");
                    continue;
                }

                String title = parts[0].trim();
                String platform = parts[1].trim();
                String genre = parts[2].trim();
                int year = Integer.parseInt(parts[3].trim());
                double rating = Double.parseDouble(parts[4].trim());

                VideoGame game = new VideoGame(title, platform, genre, year, rating);
                videoGames.add(game);
            }
            br.close();
            System.out.println("\nLoaded " + videoGames.size() + " videogames");

            // Finding average
            double sumForAverage = 0;

            // The oldest release year
            int oldestYear = videoGames.get(0).getYear();

            // The number of PC titles
            int pcGameCount = 0;

            for(int i=0 ; i<videoGames.size(); i++){
                sumForAverage += videoGames.get(i).getRating();
                if(videoGames.get(i).getYear() < oldestYear) {
                    oldestYear = videoGames.get(i).getYear();
                }
                    if (videoGames.get(i).getPlatform().equals("PC")){
                        pcGameCount++;
                    }

            }
            double average = sumForAverage / videoGames.size();
            System.out.println("\nAverage rating: " + average);
            System.out.println("\nOldest release year: " + oldestYear);
            System.out.println("\nThe number of PC games: " + pcGameCount);



        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        addNewVideoGame();
    }
    // method - title,platform,genre,year,rating
    public static void addNewVideoGame(){
        VideoGame video = new VideoGame("FIFA","PC","Football",2019,9.9);

        try{
            BufferedWriter writer =  new BufferedWriter(new FileWriter("data/videogames.csv", true));
            writer.write(video.toCsvString()+"\n");
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
