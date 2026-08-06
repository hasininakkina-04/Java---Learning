import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int k = a;
        int reverse = 0;
        while(a>0){
            int n = a%10;
            reverse = reverse *10 + n;
            a/= 10;
        }
        if(k== reverse){
            System.out.println("palindrome");
        }else{
            System.out.println("Not palindrome");
        }
    }
    
}
