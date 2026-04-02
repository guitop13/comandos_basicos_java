
import java.util.Scanner;
public class classificacao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pares = 0;
        int impares = 0;
        for (int i = 0; i < 10; i++) {
            System.out.println("Digiite um numero");
            int n = sc.nextInt();

            if (n%2 ==0) {
                System.out.println("seu numero: "+n+ " é par\n");
                pares++;
            } else {
                System.out.println("seu numero: "+n+" é impar\n");
                impares++;
            }
        }
        System.out.println("total de numeros pares: "+ pares);
        System.out.println("total de numeros impares: "+ impares);
        sc.close();
    }
}
