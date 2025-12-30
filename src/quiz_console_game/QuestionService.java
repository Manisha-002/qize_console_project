package quiz_console_game;

import java.util.Scanner;

public class QuestionService {
    String [] selection =new String[5];
    static  int score =0;
    question[] Q=new question[5];
    public QuestionService(){
        Q[0]=new question(1,"size of int","2","3","4","8","4");
        Q[1]=new question(2,"size of double","2","3","4","8","3");
        Q[2]=new question(3,"size of float","2","3","4","8","2");
        Q[3]=new question(4,"size of char","2","3","4","8","3");
        Q[4]=new question(5,"size of byte","2","3","4","8","2");

    }
    public void displayQuestion(){
        int i=0;
        while(i<5) {
            System.out.println("Question " + Q[i].getId() + " : " + Q[i].getQuestion());
            System.out.println(Q[i].getOpt1());
            System.out.println(Q[i].getOpt2());
            System.out.println(Q[i].getOpt3());
            System.out.println(Q[i].getOpt4());
            System.out.println("Choose your answer :  ");
            Scanner sc = new Scanner(System.in);

            String ans=sc.nextLine();
            selection[i] = ans;
            if(Q[i].getAnswer().equals(ans)){
                score++;
            }
            i++;
        }
    } public void AnswerCheck(){
        for(int i=0;i< selection.length;i++) {
            System.out.println(Q[i].getQuestion() + "\n" +"Correct answer : "+Q[i].getAnswer()+"\n"+ "Your answer : " + selection[i]+"\n");
        }
        System.out.print ("Total score: "+score);

    }
}
