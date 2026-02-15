import java.util.Scanner;

public class task9 {
    public static void main (String[] args){
        System.out.println("Enter the number");
        Scanner in =new Scanner(System.in);
        int num =in.nextInt();
        if (num%2==0){
            System.out.println(num+"  it is even number");
        }else
            System.out.println(num+"  it is odd  number");
    }
}
