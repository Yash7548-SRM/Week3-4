import java.util.Scanner;
public class Friends {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int aAge = sc.nextInt();
        int bAge = sc.nextInt();
        int cAge = sc.nextInt();
        int aHeight = sc.nextInt();
        int bHeight = sc.nextInt();
        int cHeight = sc.nextInt();

        if (aAge < bAge && aAge < cAge) {
            System.out.println("Amar is youngest");
        } else if (bAge < aAge && bAge < cAge) {
            System.out.println("Akbar is youngest");
        } else {
            System.out.println("Anthony is youngest");
        }

        if (aHeight > bHeight && aHeight > cHeight) {
            System.out.println("Amar is tallest");
        } else if (bHeight > aHeight && bHeight > cHeight) {
            System.out.println("Akbar is tallest");
        } else {
            System.out.println("Anthony is tallest");
        }
    }
}