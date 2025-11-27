import java.util.Scanner;

public class MaiorNumero {
   public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);

     System.out.println("Digite o primeiro numero: ");
     Double n1 = scanner.nextDouble();

     System.out.println("Digite o segundo numero: ");
     Double n2 = scanner.nextDouble();

     if ( n1 > n2) {
        System.out.println("Numero" + n1 + "é maior que o " + n2);
     } else if ( n2 > n1)  {
        System.out.println(" Numero " + n2 + " é maior que o " + n1);
     } else {
        System.out.println("Os numeros são iguais");
     }
     scanner.close();
   } 

}