import java.util.Scanner;
import java.util.ArrayList;

public class QuizGame {

    /**
     * Inner static class to represent a single quiz question.
     */
    private static class Question {
        private String questionText;
        private String[] options;
        private int correctOptionIndex; // Index of the correct option (0, 1, 2, or 3)

        public Question(String questionText, String[] options, int correctOptionIndex) {
            this.questionText = questionText;
            this.options = options;
            this.correctOptionIndex = correctOptionIndex;
        }

        public String getQuestionText() {
            return questionText;
        }

        // This method prints the question and options to the console
        public void displayQuestion() {
            System.out.println("\n--------------------------------------------------");
            System.out.println(this.questionText);
            for (int i = 0; i < options.length; i++) {
                // Options are displayed as 1), 2), 3), 4)
                System.out.println((i + 1) + ") " + options[i]);
            }
            System.out.println("--------------------------------------------------");
        }

        // Checks if the user's answer (1, 2, 3, or 4) matches the correct index
        public boolean checkAnswer(int userAnswer) {
            // The user input is 1-based, but the array index is 0-based.
            return (userAnswer - 1) == correctOptionIndex;
        }

        public int getCorrectOptionNumber() {
            // Return the correct answer as a 1-based number for display
            return correctOptionIndex + 1;
        }
    }

    // --- Main Game Logic Fields ---
    private ArrayList<Question> questions;
    private Scanner scanner;
    private int score;

    public QuizGame() {
        this.questions = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        this.score = 0;
        loadQuestions(); // Setup the quiz content
    }

    // Method to populate the list with questions
    private void loadQuestions() {
        questions.add(new Question(
            "What is the capital of France?",
            new String[]{"Berlin", "Madrid", "Paris", "Rome"},
            2
        ));

        questions.add(new Question(
            "Which company created Java?",
            new String[]{"Microsoft", "Sun Microsystems", "Oracle", "Google"},
            1
        ));

        questions.add(new Question(
            "What is 7 multiplied by 8?",
            new String[]{"56", "49", "64", "72"},
            0
        ));

        questions.add(new Question(
            "In Java, which keyword is used to prevent method overriding?",
            new String[]{"static", "abstract", "final", "transient"},
            2
        ));
    }

    // Method to run the entire quiz
    public void startQuiz() {
        System.out.println("--- Welcome to the Core Knowledge Quiz! ---");

        for (Question q : questions) {
            q.displayQuestion();
            int userAnswer = getUserAnswer();

            if (q.checkAnswer(userAnswer)) {
                System.out.println("CORRECT!");
                score++;
            } else {
                System.out.println("INCORRECT.");
                System.out.println("The correct answer was option: " + q.getCorrectOptionNumber());
            }
        }

        showResults();
        scanner.close();
    }

    // Helper method to handle user input and validation
    private int getUserAnswer() {
        int answer = -1;
        boolean isValid = false;

        while (!isValid) {
            System.out.print("Enter your choice (1, 2, 3, or 4): ");
            if (scanner.hasNextInt()) {
                answer = scanner.nextInt();
                // Consume the newline character left in the buffer
                scanner.nextLine(); 
                if (answer >= 1 && answer <= 4) {
                    isValid = true;
                } else {
                    System.out.println("Invalid input. Please enter a number between 1 and 4.");
                }
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.next(); // Consume the invalid token to prevent an infinite loop
            }
        }
        return answer;
    }

    // Method to display the final score
    private void showResults() {
        System.out.println("\n=============================================");
        System.out.println("          Quiz Finished! Your Results:");
        System.out.println("=============================================");
        System.out.println("Total Questions: " + questions.size());
        System.out.println("Your Score: " + score + " / " + questions.size());

        if (score == questions.size()) {
            System.out.println("EXCELLENT! A perfect score!");
        } else if (score >= questions.size() / 2) {
            System.out.println("Good job! You passed the quiz.");
        } else {
            System.out.println("Keep studying and try again!");
        }
        System.out.println("=============================================");
    }

    public static void main(String[] args) {
        QuizGame game = new QuizGame();
        game.startQuiz();
    }
}