
import java.util.*;

public class QuizApp {
    static class Question {
        String text;
        String[] options;
        int correctIndex; 

        Question(String text, String[] options, int correctIndex) {
            this.text = text;
            this.options = options;
            this.correctIndex = correctIndex;
        }

        boolean isCorrect(int choiceIndex) {
            return choiceIndex == correctIndex;
        }
    }

    static class Quiz {
        List<Question> questions;
        int score = 0;
        int attempted = 0;

        Quiz(List<Question> questions) {
            this.questions = new ArrayList<>(questions);
        }

        void start(Scanner sc, int numQuestions) {
            if (numQuestions <= 0) numQuestions = questions.size();
            Collections.shuffle(questions);
            List<Question> toAsk = questions.subList(0, Math.min(numQuestions, questions.size()));
            score = 0;
            attempted = 0;

            for (int i = 0; i < toAsk.size(); i++) {
                Question q = toAsk.get(i);
                System.out.println();
                System.out.printf("Q%d. %s%n", i + 1, q.text);
                for (int j = 0; j < q.options.length; j++) {
                    System.out.printf("  %d) %s%n", j + 1, q.options[j]);
                }

                int choice = -1;
                while (true) {
                    System.out.print("Your answer (enter option number): ");
                    String line = sc.nextLine().trim();
                    try {
                        choice = Integer.parseInt(line) - 1;
                        if (choice >= 0 && choice < q.options.length) break;
                    } catch (NumberFormatException e) { /* ignore */ }
                    System.out.println("Invalid input. Please enter a valid option number.");
                }

                attempted++;
                if (q.isCorrect(choice)) {
                    System.out.println("Correct!");
                    score++;
                } else {
                    System.out.printf("Wrong. Correct answer: %s%n", q.options[q.correctIndex]);
                }
            }

            showResult();
        }

        void showResult() {
            System.out.println("\n--- Quiz Result ---");
            System.out.printf("Attempted: %d%n", attempted);
            System.out.printf("Score: %d/%d%n", score, attempted);
            double percent = attempted == 0 ? 0.0 : (score * 100.0 / attempted);
            System.out.printf("Percentage: %.2f%%%n", percent);
            if (percent == 100) System.out.println("Excellent!");
            else if (percent >= 75) System.out.println("Great job!");
            else if (percent >= 50) System.out.println("Good effort!");
            else System.out.println("Keep practicing!");
        }
    }

    static List<Question> sampleQuestions() {
        List<Question> list = new ArrayList<>();
        list.add(new Question(
                "Which keyword is used to create a subclass in Java?",
                new String[] { "implements", "extends", "inherits", "subclass" },
                1
        ));
        list.add(new Question(
                "What is the size of int in Java (in bits)?",
                new String[] { "16", "32", "64", "8" },
                1
        ));
        list.add(new Question(
                "Which collection allows duplicate elements?",
                new String[] { "Set", "Map", "List", "Tree" },
                2
        ));
        list.add(new Question(
                "Which method is the entry point for a Java application?",
                new String[] { "start()", "main()", "run()", "init()" },
                1
        ));
        list.add(new Question(
                "Which keyword prevents method overriding in Java?",
                new String[] { "static", "final", "private", "abstract" },
                1
        ));
        list.add(new Question(
                "Which exception is thrown when dividing by zero (integer) in Java?",
                new String[] { "ArithmeticException", "NullPointerException", "IndexOutOfBoundsException", "IOException" },
                0
        ));
        list.add(new Question(
                "Which of these is NOT a primitive type in Java?",
                new String[] { "int", "String", "double", "char" },
                1
        ));
        return list;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Question> questions = sampleQuestions();
        Quiz quiz = new Quiz(questions);

        System.out.println("=== Simple Java Quiz Application ===");
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("  1) Start quiz");
            System.out.println("  2) Start quiz (choose number of questions)");
            System.out.println("  3) Add a new question (session only)");
            System.out.println("  4) List questions (session only)");
            System.out.println("  5) Exit");
            System.out.print("Choose an option: ");
            String opt = sc.nextLine().trim();

            if (opt.equals("1")) {
                quiz.start(sc, questions.size());
            } else if (opt.equals("2")) {
                System.out.print("How many questions do you want? ");
                String line = sc.nextLine().trim();
                int n = questions.size();
                try { n = Integer.parseInt(line); } catch (NumberFormatException e) { System.out.println("Invalid number. Using full set."); }
                quiz.start(sc, n);
            } else if (opt.equals("3")) {
                System.out.print("Enter question text: ");
                String qtext = sc.nextLine();
                List<String> opts = new ArrayList<>();
                for (int i = 1; i <= 4; i++) {
                    System.out.printf("Option %d: ", i);
                    opts.add(sc.nextLine());
                }
                int correct = -1;
                while (true) {
                    System.out.print("Enter correct option number (1-4): ");
                    String c = sc.nextLine().trim();
                    try {
                        correct = Integer.parseInt(c) - 1;
                        if (correct >= 0 && correct < 4) break;
                    } catch (NumberFormatException e) {}
                    System.out.println("Invalid input.");
                }
                questions.add(new Question(qtext, opts.toArray(new String[0]), correct));
                System.out.println("Question added (in current session).");
            } else if (opt.equals("4")) {
                System.out.println("\nQuestions in session:");
                for (int i = 0; i < questions.size(); i++) {
                    System.out.printf("%d) %s%n", i + 1, questions.get(i).text);
                }
            } else if (opt.equals("5")) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }
}
