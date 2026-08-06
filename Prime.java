import java.util.Scanner;
public class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        boolean prime = true;
        if (a<=1)
            prime = false;
        for(int i=2;i<a;i++){
            if(a%i==0){
                prime = true;
                break;
            }
        }
        if(prime)
            System.out.println("Prime");
        else
            System.out.println("Not Prime");
    }
}
