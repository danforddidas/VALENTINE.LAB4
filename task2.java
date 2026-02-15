import java.util.Scanner;

public class task2 {
    public static void main (String[] args){
        int  num1,num2 ,operators ;

        System.out.println("1.+\n 2.-\n 3.*\n 4./\n");
        System.out.print("enter your choose");
        Scanner input = new Scanner(System.in);
        num1 = input.nextInt();
        System.out.println("enter your first number ");
        num2 = input.nextInt();
        System.out.println("enter your second number ");
        operators =input.nextInt();
        int result= 0;
        switch(operators){
            case 1:
                result =num1+num2;
                break;


            case 2:
                result =num1-num2;
                break;

            case 3:
                result =num1*num2;
                break;

            case 4:
                result=num1/num2;
                break;
            default:
                System.out.println("the operation is invalid");

        }
        System.out.println("  result is  "+result);
    }
}
