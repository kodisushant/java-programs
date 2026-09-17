import java.util.ArrayList;
import java.util.List;

public class Quiz extends LearningContent {
    private List<Question> questions;
    private double passPercentage;
    private double score;
    private boolean started;

    public Quiz(int contentId, String title, int durationMinutes, double passPercentage) {
        super(contentId, title, durationMinutes);
        this.questions = new ArrayList<>();
        this.passPercentage = passPercentage;
        this.score = 0.0;
        this.started = false;
    }

    @Override
    public void open() {
        System.out.println("Opening quiz: " + getTitle());
    }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public void startQuiz() {
        started = true;
        System.out.println("Quiz \"" + getTitle() + "\" started with " + questions.size() + " questions.");
    }

    public boolean submitAnswer(int questionNumber, String answer) {
        for (Question q : questions) {
            if (q.getQuestionNumber() == questionNumber) {
                return q.submitAnswer(answer);
            }
        }
        return false;
    }

    public double calculateScore() {
        if (questions.isEmpty()) {
            score = 0.0;
            return score;
        }
        long correctCount = questions.stream().filter(Question::isCorrect).count();
        score = (correctCount * 100.0) / questions.size();
        if (score >= passPercentage) {
            markCompleted();
        }
        return score;
    }

    public boolean hasPassed() {
        return score >= passPercentage;
    }

    public double getScore() {
        return score;
    }

    public int getQuestionCount() {
        return questions.size();
    }

    @Override
    public String getContentType() {
        return "Quiz";
    }

    @Override
    public String getDetails() {
        return "Quiz#" + getContentId() + " \"" + getTitle() + "\" Questions=" + questions.size()
                + " Score=" + score + "% Completed=" + isCompleted();
    }
}
