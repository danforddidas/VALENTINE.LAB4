import java.util.Scanner;

public class task5 {
    public static void main(String[] args){
        Scanner in =new Scanner(System.in );

        System.out.println("3.Say Hello\n4.show Current year\n 5.Exis\n");
        String input ="";
       // while (input.equals("exist"));
       // input =in .next().toLowerCase();
       // System.out.println(input);
        do {
            System.out.print("input :  ");
            input=in.nextLine();
            System.out.println(input);
        }while (!input.equals("exist"));
    }
}
