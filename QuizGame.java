import java.util.Scanner;

/**
 * QuizGame.java
 * A text-based Java Knowledge Quiz using conditional statements for all game logic.
 *
 * HOW TO RUN:
 *   javac QuizGame.java
 *   java QuizGame
 */
public class QuizGame {

    // =========================================================
    //  QUESTION BANK  (10 Java questions)
    // =========================================================
    static String[] questions = {
        "1. What is the size of an 'int' in Java?",
        "2. Which keyword is used to inherit a class in Java?",
        "3. What does JVM stand for?",
        "4. Which of these is NOT a primitive data type in Java?",
        "5. What is the output of:  System.out.println(10 / 3);",
        "6. Which method is the entry point of a Java program?",
        "7. What does the 'static' keyword mean?",
        "8. Which operator is used for string concatenation in Java?",
        "9. What is the default value of a boolean variable in Java?",
        "10. Which collection does NOT allow duplicate elements?"
    };

    static String[][] options = {
        {"A) 8 bits",       "B) 16 bits",    "C) 32 bits",          "D) 64 bits"},
        {"A) implements",   "B) extends",    "C) inherits",         "D) super"},
        {"A) Java Virtual Memory", "B) Java Visual Machine",
         "C) Java Virtual Machine","D) Java Variable Method"},
        {"A) int",          "B) float",      "C) String",           "D) boolean"},
        {"A) 3.33",         "B) 3",          "C) 3.0",              "D) Error"},
        {"A) start()",      "B) run()",      "C) init()",           "D) main(String[] args)"},
        {"A) Variable belongs to an object",
         "B) Variable/method belongs to the class itself",
         "C) Variable is constant",
         "D) Method cannot be overridden"},
        {"A) &",            "B) +",          "C) *",                "D) ||"},
        {"A) true",         "B) false",      "C) 0",                "D) null"},
        {"A) ArrayList",    "B) LinkedList", "C) HashSet",          "D) Vector"}
    };

    // Correct answer for each question (index-matched)
    static char[] answers = {'C','B','C','C','B','D','B','B','B','C'};

    // Explanation shown after each answer
    static String[] explanations = {
        "An 'int' in Java is always 32 bits (4 bytes), regardless of platform.",
        "'extends' is for class inheritance. 'implements' is used for interfaces.",
        "JVM = Java Virtual Machine - it executes compiled Java bytecode.",
        "'String' is a class (reference type), NOT a primitive data type.",
        "Integer division in Java truncates decimals - 10 / 3 = 3.",
        "main(String[] args) is the standard entry point for every Java program.",
        "'static' means the member belongs to the class, not to any instance.",
        "The '+' operator concatenates Strings in Java.",
        "The default value of a boolean in Java is 'false'.",
        "HashSet implements Set, which does NOT allow duplicate elements."
    };

    // =========================================================
    //  GAME STATE
    // =========================================================
    static int    score      = 0;
    static int    hintsLeft  = 3;
    static String playerName = "Player";

    // =========================================================
    //  ENTRY POINT
    // =========================================================
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // --- Welcome banner ---
        printBanner();

        System.out.print("  Enter your name : ");
        String name = sc.nextLine().trim();
        if (!name.isEmpty()) playerName = name;   // conditional: use default if blank

        printRules();

        System.out.print("\n  Press ENTER to begin...");
        sc.nextLine();

        // =========================================================
        //  MAIN QUIZ LOOP
        // =========================================================
        for (int i = 0; i < questions.length; i++) {

            boolean answered = false;

            while (!answered) {   // keep looping until a valid A/B/C/D is given

                printDivider();
                System.out.printf("  Question %d / %d   Score: %d   Hints left: %d%n",
                                   i + 1, questions.length, score, hintsLeft);
                printDivider();
                System.out.println("  " + questions[i]);
                System.out.println();
                for (String opt : options[i]) {
                    System.out.println("    " + opt);
                }
                System.out.println();
                System.out.print("  Your answer (A/B/C/D)  |  H = hint  |  Q = quit : ");

                String raw   = sc.nextLine().trim();
                String input = raw.toUpperCase();

                // --- Conditional: quit ---
                if (input.equals("Q")) {
                    System.out.println("\n  You chose to quit.");
                    printFinalScore(i);    // score up to the question before quit
                    sc.close();
                    return;
                }

                // --- Conditional: hint request ---
                if (input.equals("H")) {
                    if (hintsLeft > 0) {
                        hintsLeft--;
                        // Reveal one wrong option to eliminate
                        char correct  = answers[i];
                        char eliminate = (correct != 'A') ? 'A' : 'B';
                        System.out.println("\n  [HINT] Option " + eliminate
                                + " is NOT the correct answer.  "
                                + "(" + hintsLeft + " hints remaining)\n");
                    } else {
                        System.out.println("\n  [HINT] No hints left!\n");
                    }
                    continue;   // re-display question
                }

                // --- Conditional: validate input ---
                if (!input.equals("A") && !input.equals("B")
                 && !input.equals("C") && !input.equals("D")) {
                    System.out.println("\n  [!] Invalid input. Enter A, B, C, D, H, or Q.\n");
                    continue;
                }

                // --- Conditional: check answer ---
                char userAns    = input.charAt(0);
                char correctAns = answers[i];

                if (userAns == correctAns) {
                    score++;
                    System.out.println("\n  [CORRECT]  Well done, " + playerName + "!");
                } else {
                    System.out.println("\n  [WRONG]    The correct answer was: " + correctAns);
                }

                // Always show explanation
                System.out.println("  [INFO]     " + explanations[i]);
                System.out.print("\n  Press ENTER for next question...");
                sc.nextLine();

                answered = true;   // exit the while-loop for this question
            }
        }

        // All 10 questions done
        printFinalScore(questions.length);
        sc.close();
    }

    // =========================================================
    //  HELPER METHODS
    // =========================================================

    static void printBanner() {
        System.out.println();
        System.out.println("  +------------------------------------------------+");
        System.out.println("  |        JAVA KNOWLEDGE QUIZ GAME                |");
        System.out.println("  |        Text-Based Edition  -  Java SE          |");
        System.out.println("  +------------------------------------------------+");
        System.out.println();
    }

    static void printRules() {
        System.out.println();
        System.out.println("  +--------- GAME RULES ----------------------------+");
        System.out.println("  |  10 questions about core Java programming       |");
        System.out.println("  |  Answer each with A, B, C, or D                |");
        System.out.println("  |  Type H for a hint  (3 hints total)            |");
        System.out.println("  |  Type Q to quit early                          |");
        System.out.println("  |  +1 point for correct, 0 for wrong             |");
        System.out.println("  |  Explanation shown after every answer          |");
        System.out.println("  +-------------------------------------------------+");
    }

    static void printDivider() {
        System.out.println("  -------------------------------------------------");
    }

    /**
     * Prints the final score and a grade.
     * All grade bands are decided with if-else conditional statements.
     *
     * @param attempted  number of questions actually answered
     */
    static void printFinalScore(int attempted) {
        System.out.println();
        printDivider();
        System.out.println("  *** QUIZ FINISHED - FINAL RESULTS ***");
        printDivider();
        System.out.println("  Player   : " + playerName);
        System.out.println("  Score    : " + score + " / " + attempted);

        // Conditional block: calculate percentage and assign grade
        if (attempted == 0) {
            System.out.println("  No questions were answered.");
        } else {
            double pct = (score * 100.0) / attempted;
            System.out.printf("  Accuracy : %.1f%%%n", pct);
            System.out.print("  Grade    : ");

            if (pct == 100.0) {
                System.out.println("S  -  Perfect! You are a Java Master!");
            } else if (pct >= 80) {
                System.out.println("A  -  Excellent! Strong Java knowledge.");
            } else if (pct >= 60) {
                System.out.println("B  -  Good job! Keep practising.");
            } else if (pct >= 40) {
                System.out.println("C  -  Average. Review the Java basics.");
            } else {
                System.out.println("F  -  Keep studying - you will get there!");
            }
        }

        System.out.println("  Hints used : " + (3 - hintsLeft) + " / 3");
        printDivider();
        System.out.println("  Thanks for playing, " + playerName + "! Goodbye.");
        System.out.println();
    }
}