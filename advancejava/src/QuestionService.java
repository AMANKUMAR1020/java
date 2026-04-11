import java.util.Scanner;

public class QuestionService{
    Question[] questions = new Question[5];
    String selection[] = new String[5];

    public QuestionService(){
        questions[0] = new Question(1, "size of int", "2", "6", "4", "8", "1");
        questions[1] = new Question(2, "size of double", "1", "2", "3", "4", "2");
        questions[2] = new Question(3, "size of char", "4", "3", "2", "1", "3");
        questions[3] = new Question(4, "size of long", "2", "3", "4", "1", "4");
        questions[4] = new Question(5, "size of boolean", "1", "2", "4", "3", "1");
    }
    int i=0,score=0;
    public void playQuiz(){
        for(Question q : questions){
            System.out.println("Question no. : " + q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1()+" "+q.getOpt2()+" "+q.getOpt3()+" "+q.getOpt4());
//            System.out.println(q.getAnswer())
            Scanner sc = new Scanner(System.in);
            selection[i++] = sc.nextLine();
        }

        for(int i=0; i<selection.length; i++){
            String val1 = questions[i].getAnswer();
            String val2 = selection[i];
            if(val1.equals(val2)){
                score++;
            }
        }

        System.out.println("total score "+ score + " out of " + questions.length);
    }


//    public void displayQuestion(){
//        for(Question q : questions){
//            System.out.println(q.getQuestion());
//            System.out.println(q.getOpt1()+" "+q.getOpt2()+" "+q.getOpt3()+" "+q.getOpt4());
////            System.out.println(q.getAnswer())
//        }
//    }
}



//public class QuestionService {
//    Question[] question = new Question[5];
//
//    public void displayQuestion(){
//        System.out.println(question); //[LQuestion;@8efb846
//        System.out.println(question[0]); //null
//        System.out.println(question[0].getQuestion()); // NullPointerException
//
//    }
//}
