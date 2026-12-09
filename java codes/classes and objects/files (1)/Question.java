public class Question {
    private int questionNumber;
    private String questionText;
    private String correctAnswer;
    private String submittedAnswer;

    public Question(int questionNumber, String questionText, String correctAnswer) {
        this.questionNumber = questionNumber;
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
        this.submittedAnswer = null;
    }

    public boolean submitAnswer(String answer) {
        this.submittedAnswer = answer;
        return true;
    }

    public boolean isCorrect() {
        return submittedAnswer != null && submittedAnswer.equalsIgnoreCase(correctAnswer);
    }

    public int getQuestionNumber() {
        return questionNumber;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getSubmittedAnswer() {
        return submittedAnswer;
    }
}
