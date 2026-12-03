import java.util.*;
public class Digit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int num=sc.nextInt();
        num=Math.abs(num);
        int first=num;
        int last=num%10;
        while(first>=10){
            first=first/10;
        }
        System.out.println("first:"+first);
        System.out.println("last:"+last);

    }
    
}
