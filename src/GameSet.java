import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

class GameSet{
    public static int roundSet(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please set the play round");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter an integer:");
            scanner.next();
        }
        int round = scanner.nextInt();
        System.out.println("Game will be played for " + round + " rounds.");
        return round;
    }

    public static String chooseAnswer() {
        ArrayList<String> words = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("src/Answer.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    words.add(line.trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading Answer.txt: " + e.getMessage());
            return null;
        }
        if (words.isEmpty()) return null;
        Random rand = new Random();
        return words.get(rand.nextInt(words.size()));
    }
}