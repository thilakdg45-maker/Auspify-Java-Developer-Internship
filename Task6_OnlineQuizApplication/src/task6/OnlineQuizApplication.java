package task6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * Task 6 (Advanced) – Online Quiz Application
 * Console-based MCQ Quiz system with scoring functionality, answer evaluation,
 * custom quiz creation, and detailed performance breakdown.
 */
public class OnlineQuizApplication {

    private final Scanner scanner = new Scanner(System.in);
    private final List<Quiz> quizList = new ArrayList<>();

    public static void main(String[] args) {
        OnlineQuizApplication app = new OnlineQuizApplication();
        app.loadDefaultQuizzes();
        app.run();
    }

    private void loadDefaultQuizzes() {

        Quiz javaQuiz = new Quiz("Java & OOP Master Quiz", "Java Programming");
        javaQuiz.addQuestion(new Question(
                1,
                "Which concept of OOP focuses on hiding internal details and showing only functionality?",
                Arrays.asList("Polymorphism", "Encapsulation", "Inheritance", "Abstraction"),
                3,
                "Abstraction hides the implementation details and only reveals the essential features."));
        javaQuiz.addQuestion(new Question(
                2,
                "Which collection class in Java allows storing key-value pairs without allowing duplicate keys?",
                Arrays.asList("ArrayList", "HashMap", "HashSet", "LinkedList"),
                1,
                "HashMap stores data in key-value pairs where keys must be unique."));
        javaQuiz.addQuestion(new Question(
                3,
                "What is the default value of a boolean variable in Java when declared as an instance field?",
                Arrays.asList("true", "false", "null", "0"),
                1,
                "Instance boolean fields default to false in Java."));
        javaQuiz.addQuestion(new Question(
                4,
                "Which keyword is used by a class to inherit from an interface in Java?",
                Arrays.asList("extends", "inherits", "implements", "using"),
                2,
                "In Java, a class uses 'implements' to adhere to an interface contract."));
        javaQuiz.addQuestion(new Question(
                5,
                "Which exception is thrown when attempting to access an array with an invalid index?",
                Arrays.asList("NullPointerException", "ArrayIndexOutOfBoundsException", "IllegalArgumentException",
                        "ClassCastException"),
                1,
                "ArrayIndexOutOfBoundsException indicates that an array was accessed with an illegal index."));

        Quiz dsaQuiz = new Quiz("Data Structures & Algorithms Basics", "DSA");
        dsaQuiz.addQuestion(new Question(
                1,
                "What is the average time complexity of searching an element in a balanced Binary Search Tree (BST)?",
                Arrays.asList("O(1)", "O(n)", "O(log n)", "O(n log n)"),
                2,
                "Balanced BST search cuts the search space in half each step: O(log n)."));
        dsaQuiz.addQuestion(new Question(
                2,
                "Which data structure operates on a Last-In-First-Out (LIFO) principle?",
                Arrays.asList("Queue", "Stack", "Array", "Linked List"),
                1,
                "A Stack follows LIFO order for push and pop operations."));
        dsaQuiz.addQuestion(new Question(
                3,
                "Which algorithm is known for a divide-and-conquer approach with O(n log n) worst-case time complexity?",
                Arrays.asList("Bubble Sort", "Insertion Sort", "Merge Sort", "Selection Sort"),
                2,
                "Merge Sort guarantees O(n log n) across best, average, and worst cases."));

        quizList.add(javaQuiz);
        quizList.add(dsaQuiz);
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readIntInRange("Enter your choice (1-4): ", 1, 4);
            switch (choice) {
                case 1 -> startQuizFlow();
                case 2 -> createCustomQuiz();
                case 3 -> browseAvailableQuizzes();
                case 4 -> {
                    System.out
                            .println("\nThank you for practicing with the Online Quiz Application! Happy Learning! 🎓");
                    running = false;
                }
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n=============================================");
        System.out.println("         🎓 ONLINE QUIZ APPLICATION          ");
        System.out.println("=============================================");
        System.out.println(" 1. Take a Quiz");
        System.out.println(" 2. Create Custom Quiz / Add Questions");
        System.out.println(" 3. View Available Quizzes");
        System.out.println(" 4. Exit");
        System.out.println("=============================================");
    }

    private void browseAvailableQuizzes() {
        System.out.println("\n--- Available Quizzes ---");
        for (int i = 0; i < quizList.size(); i++) {
            Quiz q = quizList.get(i);
            System.out.printf(" %d. %s [%s] - %d Question(s)%n",
                    (i + 1), q.getTitle(), q.getCategory(), q.size());
        }
    }

    private void startQuizFlow() {
        if (quizList.isEmpty()) {
            System.out.println("  No quizzes currently available.");
            return;
        }

        browseAvailableQuizzes();
        int selection = readIntInRange("Select a quiz to start (1-" + quizList.size() + "): ", 1, quizList.size());
        Quiz selectedQuiz = quizList.get(selection - 1);

        if (selectedQuiz.size() == 0) {
            System.out.println("  This quiz currently has no questions. Please add questions first.");
            return;
        }

        System.out.println("\n=============================================");
        System.out.println(" Starting: " + selectedQuiz.getTitle());
        System.out.println(" Category: " + selectedQuiz.getCategory());
        System.out.println(" Total Questions: " + selectedQuiz.size());
        System.out.println("=============================================");
        System.out.println("Instructions: Enter letter A, B, C, or D for each question.");

        int score = 0;
        List<Question> questions = selectedQuiz.getQuestions();
        int[] userAnswers = new int[questions.size()];

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);

            q.displayQuestion(i + 1);

            int answerIndex = readUserOption();
            userAnswers[i] = answerIndex;

            if (q.isCorrect(answerIndex)) {
                score++;
                System.out.println("    Answer saved.");
            } else {
                System.out.println("    Answer saved.");
            }
        }

        displayQuizResults(selectedQuiz, score, userAnswers);
    }

    private void displayQuizResults(Quiz quiz, int score, int[] userAnswers) {
        int totalQuestions = quiz.size();
        double percentage = ((double) score / totalQuestions) * 100.0;

        System.out.println("\n=================================================");
        System.out.println("               QUIZ SCORECARD                  ");
        System.out.println("=================================================");
        System.out.println("Quiz Title    : " + quiz.getTitle());
        System.out.println("Total Question: " + totalQuestions);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers  : " + (totalQuestions - score));
        System.out.printf("Final Score    : %d / %d (%.1f%%)%n", score, totalQuestions, percentage);

        String grade;
        String remarks;
        if (percentage >= 90) {
            grade = "A+ (Outstanding)";
            remarks = "Excellent mastery of the subject matter! ";
        } else if (percentage >= 75) {
            grade = "A (Very Good)";
            remarks = "Solid conceptual understanding! Keep it up! ";
        } else if (percentage >= 50) {
            grade = "B (Satisfactory)";
            remarks = "Good attempt! Review the explanations below to improve. ";
        } else {
            grade = "Needs Improvement";
            remarks = "Consider reviewing the core topics and re-taking the quiz. ";
        }

        System.out.println("Grade Rating  : " + grade);
        System.out.println("Remarks       : " + remarks);
        System.out.println("=================================================");

        System.out.println("\n--- 🔍 Detailed Answer Review & Explanations ---");
        List<Question> questions = quiz.getQuestions();
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            int userChoice = userAnswers[i];
            boolean isCorrect = q.isCorrect(userChoice);

            char userLetter = (char) ('A' + userChoice);
            char correctLetter = q.getCorrectAnswerLetter().charAt(0);

            System.out.printf("%nQ%d: %s%n", (i + 1), q.getQuestionText());
            if (isCorrect) {
                System.out.printf("  Status:  CORRECT%n");
                System.out.printf("  Your Answer   : [%c] %s%n", userLetter, q.getOptionText(userChoice));
            } else {
                System.out.printf("  Status:  INCORRECT%n");
                System.out.printf("  Your Answer   : [%c] %s%n", userLetter, q.getOptionText(userChoice));
                System.out.printf("  Correct Answer: [%c] %s%n", correctLetter,
                        q.getOptionText(q.getCorrectOptionIndex()));
            }
            System.out.printf("  Explanation   : %s%n", q.getExplanation());
        }
        System.out.println("\n-------------------------------------------------");
    }

    private void createCustomQuiz() {
        System.out.println("\n---  Create Custom Quiz ---");
        System.out.print("Enter Quiz Title: ");
        String title = scanner.nextLine().trim();
        while (title.isEmpty()) {
            System.out.print(" Title cannot be empty. Enter Quiz Title: ");
            title = scanner.nextLine().trim();
        }

        System.out.print("Enter Category (e.g. Java, Web, SQL): ");
        String category = scanner.nextLine().trim();
        if (category.isEmpty())
            category = "General";

        Quiz customQuiz = new Quiz(title, category);

        int numQuestions = readIntInRange("How many questions would you like to add? (1-10): ", 1, 10);
        for (int i = 1; i <= numQuestions; i++) {
            System.out.println("\nAdding Question #" + i + ":");
            System.out.print("Enter Question prompt: ");
            String prompt = scanner.nextLine().trim();
            while (prompt.isEmpty()) {
                System.out.print(" Question prompt cannot be empty: ");
                prompt = scanner.nextLine().trim();
            }

            List<String> options = new ArrayList<>();
            for (char opt = 'A'; opt <= 'D'; opt++) {
                System.out.print(" Enter option [" + opt + "]: ");
                String optText = scanner.nextLine().trim();
                while (optText.isEmpty()) {
                    System.out.print("  Option cannot be empty. Enter option [" + opt + "]: ");
                    optText = scanner.nextLine().trim();
                }
                options.add(optText);
            }

            int correctIdx = readUserOptionPrompt("Select correct answer (A, B, C, or D): ");
            System.out.print("Enter brief explanation: ");
            String explanation = scanner.nextLine().trim();
            if (explanation.isEmpty())
                explanation = "No explanation provided.";

            customQuiz.addQuestion(new Question(i, prompt, options, correctIdx, explanation));
            System.out.println("Question #" + i + " added!");
        }

        quizList.add(customQuiz);
        System.out.println("\n🎉 Custom quiz '" + customQuiz.getTitle() + "' created successfully with " + numQuestions
                + " questions!");
    }

    private int readUserOption() {
        return readUserOptionPrompt("Enter your answer (A, B, C, or D): ");
    }

    private int readUserOptionPrompt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.length() == 1) {
                char ch = input.charAt(0);
                if (ch >= 'A' && ch <= 'D') {
                    return ch - 'A';
                }
            }
            System.out.println(" Invalid input. Please enter A, B, C, or D.");
        }
    }

    private int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int val = Integer.parseInt(input);
                if (val >= min && val <= max)
                    return val;
                System.out.println(" Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input! Please enter a valid whole number.");
            }
        }
    }
}
