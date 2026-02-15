import java.util.Scanner;

public class task7 {
    public static void main (String[] args){
        Scanner in = new Scanner(System.in);
        int n = 1;

        while (n<=14) {
            n++;
            if (n%7==0){
                System.out.println(n);
                break;
            }
        }
    }
}
