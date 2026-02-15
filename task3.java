import java.util.Scanner;

public class task3 {
    public static void main (String[] args){
        Scanner input =new Scanner(System.in);
        int num1;
        int num2;
        System.out.println("enter num1");
        num1 =input.nextInt();
        System.out.println("Enter the num2 ");
        num2 = input.nextInt();

            for (int i =1; i<=144; i++){
                i =num1*num2;//we use input.nextline in order to reduce repetation of results
                input.nextLine();

                if (num1*num2>=144){
                    System.out.println("invalid value");
                }else
                    System.out.println("result is " +i);


            }


    }
}
