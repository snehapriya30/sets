package SetA;
import java.util.Scanner;
public class Logic{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        num = Math.abs(num);
        int count = 0;
        if (num == 0) {
            count = 1;
        }
        while (num > 0) {
            count++;
            num = num / 10;
        }
        System.out.println("Number of digits = " + count);
    }
}
