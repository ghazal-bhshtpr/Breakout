package storage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class FileScoreStorage implements HighScoreStorage{

    private final String fileName;

    public FileScoreStorage(String newFileName){
        fileName = newFileName;
    }

    @Override
    public int loadHighScore(){

        try{
            Scanner input = new Scanner(new File(fileName));

            int score = 0;

            if (input.hasNextInt()){
                score = input.nextInt();
            }

            input.close();

            return Math.max(0, score);
        }

        catch (FileNotFoundException e){
            return 0;
        }
    }

    @Override
    public void saveHighScore(int score){

        try{
            PrintWriter writer = new PrintWriter(fileName);

            writer.println(score);

            writer.close();
        }

        catch (FileNotFoundException e){
            System.out.println("Could not save high score.");
        }
    }
}