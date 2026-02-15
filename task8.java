import java.util.Arrays;
import java.util.Scanner;

public class task8 {
    public static void main(String[] args){
            int [][]marks = {
                    {65,70,80},
                    {55,60,75},
                    {90,85,88}

            };
        Scanner in =new Scanner(System.in);
            int sum =0;
            for (int i =0;i<marks.length; i++){
                for (int j =0; j<marks.length;j++){
                    System.out.println("\t  "+marks[i][j]);

                    sum+=marks[i][j];
                    System.out.println("\t "+sum);
                    int average = 0;
                    average =sum/2;
                    System.out.println("the average of matrix is   "+average);
                }
            }


                for (int[] num:marks) {
                    System.out.println(Arrays.deepToString(marks));
            }


    }
}
