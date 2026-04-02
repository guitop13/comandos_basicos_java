import java.util.Scanner;

public class calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--CALCULADORA-- \n" );

        System.out.println("ESCOLHA UMA OPERÇÃO QUE DESEJA FAZER\n");
        System.out.println("DIVISÃO = 1");
        System.out.println("SOMA = 2");
        System.out.println("SUBTRACAO = 3");
        System.out.println("MULTIPLICAÇÃO = 4\n");
        int escolha = sc.nextInt();
        

        switch (escolha) {
            case 1 -> {
                System.out.println("Digite seu primeiro numero");
                Float n1 = sc.nextFloat();
                System.out.println("Digite seu primeriro numero");
                Float n2 = sc.nextFloat();

                float result = n1 / n2;

                System.out.println(result);
            }

            case 2 -> {
                System.out.println("Digite seu primeiro numero");
                Float n3 = sc.nextFloat();
                System.out.println("Digite seu primeriro numero");
                Float n4 = sc.nextFloat();

                Float resultadosoma = n3 + n4;
                System.out.println(resultadosoma);
            }

            case 3 -> {
                System.out.println("Digite seu primeiro numero");
                Float n5 = sc.nextFloat();
                System.out.println("Digite seu primeriro numero");
                Float n6 = sc.nextFloat();

                Float resultadosub = n5 - n6;
                System.out.println(resultadosub);
            }
            case 4 -> {
                System.out.println("Digite seu primeiro numero");
                Float n7 = sc.nextFloat();
                System.out.println("Digite seu primeriro numero");
                Float n8 = sc.nextFloat();

                Float resultadomult = n7 * n8;
                System.out.println(resultadomult);
            }

                default -> {
            }
        }
        
    }
}
