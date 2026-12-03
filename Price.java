import java.util.*;
public class Price {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter cost price:");
        double cp=sc.nextDouble();
        System.out.println("enter profit % :");
        double pp=sc.nextDouble();
        double sp=cp+(cp*pp)/100;
        System.out.println("selling price:"+sp);
    }
    
}
