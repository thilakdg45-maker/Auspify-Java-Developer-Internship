package task6;

import java.util.ArrayList;
import java.util.List;

public class Quiz {
    private final String title;
    private final String category;
    private final List<Question> questions;

    public Quiz(String title, String category) {
        this.title = title;
        this.category = category;
        this.questions = new ArrayList<>();
    }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public int size() {
        return questions.size();
    }
}
