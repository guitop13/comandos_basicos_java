import java.util.Scanner;

public class iversao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("digite o valor de A");
        int a = sc.nextInt();


        System.out.println("digite o valor B");
        int b = sc.nextInt();
        int c = b;
            a=c;
            b=a;
        
        System.out.println("o A agora é "+a+" que era o valor B" +"\n");
        System.out.println("o A agora é "+b+" que era o valor B");
    }
}
