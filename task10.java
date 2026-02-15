import java.util.Arrays;
import java.util.Scanner;

public class task10 {
    public static void main (String[] args){
        Scanner s =new Scanner(System.in);
        int row = s.nextInt();
        int column=s.nextInt();
        int [][] matrix =new int[row][column];
        for (int i=1; i<5; i++){
            for (int j =1; j<5; j++){
                System.out.print("\t"+j*i);
            }
            System.out.println();
        }
        for (int[] num :matrix ){
            System.out.println(Arrays.deepToString(matrix));
        }

    }
}
