import java.util.Scanner;

class GamePlay {
    private static final int WORD_LENGTH = 5;
    // GamePlay class implementation
    public static void play(int rounds, String answer) {
        Scanner scanner = new Scanner(System.in);
        String target = answer;
        int attempts = 0;
        System.out.println("Welcome to Wordle! Guess the 5-letter word.");
        System.out.println("You have " + rounds + " attempts. Good luck!");
        boolean guessed = false;
        while (attempts < rounds) {
            System.out.print("Attempt " + (attempts + 1) + ": ");
            String guess = scanner.nextLine().toLowerCase();
            if (guess.length() != WORD_LENGTH || !guess.matches("[a-zA-Z]+")) {
                System.out.println("Please enter a valid 5-letter word.");
                continue;
            }
            String feedback = getFeedback(guess, target);
            System.out.println(feedback);
            attempts++;
            if (guess.equals(target)) {
                System.out.println("Congratulations! You guessed the word!");
                guessed = true;
                break;
            }
        }
        if (!guessed && attempts == rounds) {
            System.out.println("Sorry, the word was: " + target);
        }
        scanner.close();
    }
    private static String getFeedback(String guess, String target) {
        StringBuilder feedback = new StringBuilder();
        char[] targetArr = target.toCharArray();
        boolean[] used = new boolean[WORD_LENGTH];
        // First pass: correct position
        for (int i = 0; i < WORD_LENGTH; i++) {
            if (guess.charAt(i) == targetArr[i]) {
                feedback.append("[0]" ); // correct position
                used[i] = true;
            } else {
                feedback.append("_");
            }
        }
        // Second pass: correct letter, wrong position
        for (int i = 0; i < WORD_LENGTH; i++) {
            if (feedback.charAt(i) == '_') {
                boolean found = false;
                for (int j = 0; j < WORD_LENGTH; j++) {
                    if (!used[j] && guess.charAt(i) == targetArr[j]) {
                        found = true;
                        used[j] = true;
                        break;
                    }
                }
                if (found) {
                    feedback.replace(i, i + 1, "(?)" ); // correct letter, wrong position
                } // else leave as '_'
            }
        }
        return feedback.toString();
    }
}