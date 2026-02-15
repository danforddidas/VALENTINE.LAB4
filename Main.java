import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner in =new Scanner(System.in);
        int score = in.nextInt();
        System.out.println(score);

        if (score>=70 && score <=100){
            System.out.println("Grade A");

        } else if (score >=60 && score <=69) {
            System.out.println("Grade B");


        } else if (score >=50 && score<=59) {
            System.out.println("Grade C");


        } else if (score >=40 && score <=49) {
            System.out.println("Grade D");


        } else if (score >=0 && score <=39) {
            System.out.println("Grade F");

        }
        else
            System.out.println("invalid numbers");
    }
}
