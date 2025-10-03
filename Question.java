public class Question {
    String question;
    String[] options;
    int correctAnswer;  // store index (0-based) of correct option

    // Constructor
    public Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    // Method to display question
    public void displayQuestion() {
        System.out.println(question);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }

    // Method to check answer
    public boolean isCorrect(int answer) {
        return (answer - 1) == correctAnswer;
    }
}
