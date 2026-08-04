import java.util.Scanner;
public class Calculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        System.out.println("Add :"+(a+b));
        System.out.println("Sub :"+(a-b));
        if (b!=0)
            System.out.println(a/b);
        else
            System.out.println("Cannot divide");
    }
}
