package ahmedsinghzhangstudyhelper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class Quiz {

    private ArrayList<Question> questions;
    private Result result;
    private int currentQuestion;
    private boolean active;
    
    public Quiz(String filepath) {
        loadQuestions(filepath);
        this.result = new Result();
        this.currentQuestion = 0;
        this.active = true;
    }
    
    public Quiz(ArrayList<Question> questions) {
        this.questions = questions;
        this.result = new Result();
        this.currentQuestion = 0;
        this.active = true;
    }
    
    public void loadQuestions(String filepath) {
        questions.clear();
        try {
            InputStream f = Quiz.class.getResourceAsStream(filepath);
            Scanner s = new Scanner(f);
            
            while(s.hasNextLine()) {
                String title = s.nextLine();
                int answerIdx = Integer.parseInt(s.nextLine());
                String questionText = s.nextLine();
                String[] answers = new String[4];
                
                for (int i = 0; i < 4; i++) {
                    answers[i] = s.nextLine();
                }
                
                questions.add(new Question(title, questionText, answers, answerIdx));
            }
        } catch(Exception e) {
            System.err.println(e);
        }
    }

    public void displayResult() {
        
    }

    public void displayQuestion(int index) {
        
    }

}
