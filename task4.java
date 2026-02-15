import java.util.Scanner;

public class task4 {
    public static void main(String[] args){
        System.out.print("enter your number ");
        Scanner in = new Scanner(System.in);
        int  n = in .nextInt();
        //print number from 1 to 10
        while (n<1 || n>10){
            System.out.println(n+"   not between 1 and 10");
            n =in.nextInt();
        }
        System.out.println(n+"     it is between 1 and 10");

    }
}
