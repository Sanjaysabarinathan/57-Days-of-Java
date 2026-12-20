import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double principal = sc.nextDouble();
        double interest = sc.nextDouble();
        double time = sc.nextDouble();
        double si = (principal * interest * time) / 100;
        double tot = principal + si;
        System.out.println("Simple Interest: " + si);
        System.out.println("Total Amount: " + tot);
    }
}
