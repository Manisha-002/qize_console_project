package quiz_console_game;

public class Main {
    public static void main(String[] args) {
        QuestionService que=new QuestionService();
        que.displayQuestion();

        que.AnswerCheck();
    }
}
