import java.util.Scanner;
public class Calculadora {
     public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      System.out.println("Digite um numero inteiro: ");
      int n1 = scanner.nextInt();

      System.out.println("Digite o segundo numero inteiro: ");
      int n2 = scanner.nextInt();
      
      System.out.println("Digite 1 = soma, 2 = subitração, 3 = multiplicação, 4 = divisão. ");
      int operação = scanner.nextInt();

     switch (operação) {
            case 1 :
                int soma = n1 + n2;
                System.out.println(" O resultado da soma de " + n1 + " e " + n2 + " é = " + soma);
                break;
       
            case 2:
            int sub = n1 - n2;
                System.out.println("O resultado da subtração de " + n1 + " e "+ n2 + "é = " + sub);
                break;
            case 3:
                if (n1 == 0 || n2 == 0) {
                System.out.println("Numero 0 não pode ser multiplicado.");
                } else {
                int mult = n1 * n2;
                System.out.println(" O resultado da multiplicação de " + n1 + " e " + n2 + " é = " + mult);
                }
                 break;
            case 4:
                if (n1 == 0 || n2 == 0) {
                    System.out.println("Numero 0 não pode ser dividido.");
                } else {
                int div = n1 / n2;
                System.out.println("O resultado da divisão de " + n1 + " e " + n2 + " é = " + div);
                }
                 break;
        
            default:
            System.out.println("Invalido");
                break;


     }
        scanner.close();
    }
}

