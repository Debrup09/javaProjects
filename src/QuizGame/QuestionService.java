package QuizGame;

import java.util.Scanner;

public class QuestionService {
    Scanner sc = new Scanner(System.in);
    Question[] questions = new Question[4];
    String[] ans = new String[4];

    public QuestionService() {
        questions[0] = new Question(1,"What is the Capital of India?", "A. Kolkata", "B. Delhi", "C. New Delhi", "D. Bombay", "C");
        questions[1] = new Question(2,"When was Java invented?", "A. 2001", "B. 1997", "C. 1992", "D. 1995", "D");
        questions[2] = new Question(3,"What does the E stand for in E20 Petrol", "A. Earth", "B. Energy", "C. Ethanol", "D. Efficiency", "C");
        questions[3] = new Question(4,"What type of Inheritance is not available in Java?", "A. Single", "B. Multiple", "C. Multi Level", "D. Hybrid", "B");
    }

    int prizeMoneyPromised = 10;
    public String prizeMoneyPromised(int qsNum) {
        if (qsNum == 0) {
            return "For " + prizeMoneyPromised + "$,";
        } else if (qsNum == 1) {
            prizeMoneyPromised *= 2;
            return "For " + prizeMoneyPromised + "$,";
        } else if (qsNum == 2) {
            prizeMoneyPromised *= 2;
            return "For " + prizeMoneyPromised + "$,";
        } else if (qsNum == 3) {
            prizeMoneyPromised *= 2;
            return "For " + prizeMoneyPromised + "$,";
        }

        return "Out of Budget!";
    }

    public int count = 0;
    public int correctAns() {
        for (int i=0; i< questions.length; i++) {
            if (questions[i].getAnswer().equals(ans[i])) {
                count++;
            }
        }
        return count;
    }

    public void playQuiz() {
        int i=0;
        for (Question q : questions) {
            System.out.println(prizeMoneyPromised(i));
            System.out.println("Question " + q.getId() + ": " + q.getQuestion());
            System.out.println(q.getOpt1() + "\t\t\t" + q.getOpt3());
            System.out.println(q.getOpt2() + "\t\t\t" + q.getOpt4());
            System.out.println("Your Choice: ");
            ans[i] = sc.nextLine();
            i++;
        }
    }

    int prizeMoney = 0;
    public int prizeMoney() {
        int initialPrizeMoney = 10;
        for (int i=0; i< questions.length; i++) {
            if (questions[i].getAnswer().equals(ans[i])) {
                prizeMoney += initialPrizeMoney;
                initialPrizeMoney *= 2;
            }
        }
        return prizeMoney;
    }

//    public boolean checkAnswer(String ans) {
//        return ans == questions[0].getAnswer();
//    }
}
