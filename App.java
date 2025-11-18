import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("       QUIZ       ");
        int score = 0;

        // Question 1
        System.out.print("1. Who was the first President of the United States? ");
        String a1 = input.nextLine().trim().toLowerCase();
        if (a1.contains("washington")) score++;

        // Question 2
        System.out.print("2. In what year did World War II end? ");
        String a2 = input.nextLine().trim();
        if (a2.equals("1945")) score++;

        // Question 3
        System.out.print("3. What ancient civilization built the pyramids? ");
        String a3 = input.nextLine().trim().toLowerCase();
        if (a3.contains("egypt")) score++;

        // Results
        System.out.println("              RESULTS            ");
        System.out.println("You scored: " + score + "/3");

        if (score == 3) {
            System.out.println("You know basic history.");
        } else if (score == 2) {
            System.out.println("Could have done better.");
        } else {
            System.out.println("Go to History class.");
        }

        input.close();
    }
}