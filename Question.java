// ─────────────────────────────────────────────
//  Question.java  — Data model for one question
// ─────────────────────────────────────────────

public class Question {

    private String   questionText;
    private String[] options;       // Always 4 options
    private int      correctIndex;  // 0-based index of correct option
    private String   category;
    private String   explanation;

    // Constructor
    public Question(String questionText, String[] options,
                    int correctIndex, String category, String explanation) {
        this.questionText = questionText;
        this.options      = options;
        this.correctIndex = correctIndex;
        this.category     = category;
        this.explanation  = explanation;
    }

    // Getters
    public String   getQuestionText() { return questionText; }
    public String[] getOptions()      { return options;      }
    public int      getCorrectIndex() { return correctIndex; }
    public String   getCategory()     { return category;     }
    public String   getExplanation()  { return explanation;  }

    // Check if a given answer index is correct
    public boolean isCorrect(int answerIndex) {
        return answerIndex == correctIndex;
    }

    // Display the question nicely in terminal
    public void display(int questionNumber) {
        System.out.println();
        System.out.println("  Category : " + category);
        System.out.println("  Q" + questionNumber + ". " + questionText);
        System.out.println();
        char label = 'A';
        for (String opt : options) {
            System.out.println("     [" + label + "] " + opt);
            label++;
        }
        System.out.println();
    }
}
