import java.util.Scanner;
public class Quizgame {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);
        String[] questions = {"Which keyword is used to inherit a class in Java?",
                                "Which of these is not a Java primitive data type?",
                                "What does JVM stand for?",
                                "Which symbol is used to end a statement in Java?",
                                "Which data structure uses FIFO order?"};
        String[][] options= {{"1.implement","2.inherits","3.extends","4.super"},
                {"1.int","2.float","3.String","4.char"},
                {"1.Java Variable Method","2.Java Virtual Machine","3.Joint Virtual Memory","4.Java Visual Model"},
                {"1..","2.:","3.;","4.,"},
                {"1.Stack","2.Tree","3.Queue","4.Graph"}};
        int[] answers={3,3,2,3,3};
        int guess;
        int score=0;
        System.out.println("**********************");
        System.out.println("Welcome to Quiz Game:");
        System.out.println("**********************");

        for(int i=0;i< questions.length;i++){
            System.out.println(questions[i]);

            for(String option:options[i]){
                System.out.println(option);
            }
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();
             if(guess == answers[i]){
                 System.out.println("**********************");
                System.out.println("Correct Option");
                 System.out.println("**********************");
                 score++;
            }
             else{
                 System.out.println("**********************");
                 System.out.println("Wrong");
                 System.out.println("**********************");
             }

        }

        System.out.println("Your Final score is: "+score);


        scanner.close();
    }
}
