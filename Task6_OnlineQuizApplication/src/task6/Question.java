package task6;

import java.util.List;

public class Question {
    private final int id;
    private final String questionText;
    private final List<String> options;
    private final int correctOptionIndex;
    private final String explanation;

    public Question(int id, String questionText, List<String> options, int correctOptionIndex, String explanation) {
        this.id = id;
        this.questionText = questionText;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
        this.explanation = explanation;
    }

    public int getId() {
        return id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectOptionIndex() {
        return correctOptionIndex;
    }

    public String getExplanation() {
        return explanation;
    }

    public boolean isCorrect(int userChoiceIndex) {
        return userChoiceIndex == correctOptionIndex;
    }

    public String getCorrectAnswerLetter() {
        return String.valueOf((char) ('A' + correctOptionIndex));
    }

    public String getOptionText(int index) {
        if (index >= 0 && index < options.size()) {
            return options.get(index);
        }
        return "N/A";
    }

    public void displayQuestion(int questionNumber) {
        System.out.printf("%nQ%d. %s%n", questionNumber, questionText);
        for (int i = 0; i < options.size(); i++) {
            char optionLabel = (char) ('A' + i);
            System.out.printf("   [%c] %s%n", optionLabel, options.get(i));
        }
    }
}
