package ahmedsinghzhangstudyhelper;

public class Question {

    private String title;
    private String questionText;
    private String[] answers;
    private int answerIdx;

    public Question() {
        title = "blank";
        questionText = "blank";
        answers = new String[]{"blank","blank", "blank", "blank"};
        answerIdx = 0;
    }

    public Question(String title, String questionText, String[] answers, int answerIdx) {
        this();
        this.title = title;
        this.questionText = questionText;
        this.answers = answers;
        this.answerIdx = answerIdx;
    }

    public String getTitle() {
        return title;
    }

    public String getQuestionText() {
        return questionText;
    }
    
    public int getAnswerIdx() {
        return answerIdx;
    }

}
