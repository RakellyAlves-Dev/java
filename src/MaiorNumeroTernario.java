import java.util.Scanner;

public class MaiorNumeroTernario {
   public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);

     System.out.println("Digite o primeiro numero: ");
     Double n1 = scanner.nextDouble();
    
     System.out.println("Digite o primeiro numero: ");
     Double n2 = scanner.nextDouble();
     
     //Ternario
     String resultado = (n1 > n2)? "O amior numero é " + n1 : "O maior numero é " + n2;
        System.out.println(resultado);
        scanner.close();
    }
}
