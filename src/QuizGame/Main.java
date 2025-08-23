package QuizGame;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QuestionService service = new QuestionService();
        service.playQuiz();
        System.out.println("Congrats you got " + service.correctAns() + " answers correct and won " + service.prizeMoney() + "$");
    }
}
