package ahmedsinghzhangstudyhelper;

public class Result {

    private int score;
    private int totalScore;
    private String summary;

    public Result() {
        this.score = 0;
        this.totalScore = 0;
        this.summary = "";
    }

    public Result(int score, int totalScore, String summary) {
        this.score = score;
        this.totalScore = totalScore;
        this.summary = summary;
    }

    public int getScore() {
        return score;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public String getSummary() {
        return summary;
    }
}
