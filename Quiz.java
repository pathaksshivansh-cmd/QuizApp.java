import java.util.Scanner;

public class Quiz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Create Questions
        Question[] questions = {
            new Question("Which language is used for Android development?",
                new String[]{"Python", "Java", "C++", "Swift"}, 1),

            new Question("Who developed Java?",
                new String[]{"James Gosling", "Dennis Ritchie", "Bjarne Stroustrup", "Guido van Rossum"}, 0),

            new Question("What is the size of int in Java?",
                new String[]{"2 bytes", "4 bytes", "8 bytes", "Depends on OS"}, 1)
        };

        // Step 2: Run Quiz
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            System.out.println("\nQuestion " + (i + 1) + ":");
            questions[i].displayQuestion();

            System.out.print("Your answer (1-4): ");
            int answer = sc.nextInt();

            if (questions[i].isCorrect(answer)) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong!");
            }
        }

        // Step 3: Show Results
        System.out.println("\nQuiz Finished!");
        System.out.println("Your Score: " + score + "/" + questions.length);

        sc.close();
    }
}
