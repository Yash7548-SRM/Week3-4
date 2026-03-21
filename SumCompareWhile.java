import java.util.Scanner;
public class SumCompareWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n > 0) {
            int sumLoop = 0;
            int i = 1;
            while (i <= n) {
                sumLoop += i;
                i++;
            }
            int sumFormula = n * (n + 1) / 2;
            System.out.println(sumLoop);
            System.out.println(sumFormula);
            System.out.println(sumLoop == sumFormula);
        }
    }
}