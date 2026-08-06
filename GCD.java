
import java.util.Scanner;
public class GCD {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("First number: "+ a);
        int b = sc.nextInt();
        System.out.println("Second number: "+ b);
        while(b!=0){
            int temp =b;
            b = a % b;
            a = temp;
        }
        System.out.println("GCD : "+a);
        sc.close();
    }
    
}
