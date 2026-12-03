import java.util.*;
public class Employee {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter working hrs:");
        int hr=sc.nextInt();
        int salary;
        if(hr<=40){
            salary=hr*200;
        }
        else{
            int regularsalary=40*200;
            int overtime=hr-40;
            int oversalary=overtime*300;
            salary =regularsalary+oversalary;
        }
        System.out.println("weekly salary:"+salary);
    }
}
