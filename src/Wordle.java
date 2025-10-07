// package wordlegame;

import java.util.*;

public class Wordle {
    
    
    

    public static void main(String[] args) {
        int rounds = GameSet.roundSet();
        String answer = GameSet.chooseAnswer();
        GamePlay.play(rounds, answer);
    }

    // private static String chooseWord() {
    //     Random rand = new Random();
    //     return WORD_LIST[rand.nextInt(WORD_LIST.length)];
    // }

    // private static String getFeedback(String guess, String target) {
    //     StringBuilder feedback = new StringBuilder();
    //     char[] targetArr = target.toCharArray();
    //     boolean[] used = new boolean[WORD_LENGTH];
    //     // First pass: correct position
    //     for (int i = 0; i < WORD_LENGTH; i++) {
    //         if (guess.charAt(i) == targetArr[i]) {
    //             feedback.append("[" + guess.charAt(i) + "]"); // correct position
    //             used[i] = true;
    //         } else {
    //             feedback.append("_");
    //         }
    //     }
    //     // Second pass: correct letter, wrong position
    //     for (int i = 0; i < WORD_LENGTH; i++) {
    //         if (feedback.charAt(i) == '_') {
    //             boolean found = false;
    //             for (int j = 0; j < WORD_LENGTH; j++) {
    //                 if (!used[j] && guess.charAt(i) == targetArr[j]) {
    //                     found = true;
    //                     used[j] = true;
    //                     break;
    //                 }
    //             }
    //             if (found) {
    //                 feedback.setCharAt(i, '(' + String.valueOf(guess.charAt(i)) + ')'.charAt(0)); // correct letter, wrong position
    //             } else {
    //                 feedback.setCharAt(i, guess.charAt(i)); // not in word
    //             }
    //         }
    //     }
    //     return feedback.toString();
    // }
}
