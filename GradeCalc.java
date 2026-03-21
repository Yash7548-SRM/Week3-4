import java.util.Scanner;
public class GradeCalc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double p = sc.nextDouble();
        double c = sc.nextDouble();
        double m = sc.nextDouble();
        double avg = (p + c + m) / 3;

        String grade;
        String remark;

        if (avg >= 80) {
            grade = "A";
            remark = "Level 4";
        } else if (avg >= 70) {
            grade = "B";
            remark = "Level 3";
        } else if (avg >= 60) {
            grade = "C";
            remark = "Level 2";
        } else if (avg >= 50) {
            grade = "D";
            remark = "Level 1";
        } else if (avg >= 40) {
            grade = "E";
            remark = "Below Level 1";
        } else {
            grade = "R";
            remark = "Remedial";
        }

        System.out.println(avg);
        System.out.println(grade);
        System.out.println(remark);
    }
}