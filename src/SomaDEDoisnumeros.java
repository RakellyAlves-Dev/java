import java.util.Scanner;

public class SomaDEDoisnumeros {
    public static void main(String[] args) {
       Scanner scanner= new Scanner (System.in);
       
       //solicita o primeiro numero
       System.out.print("Digite um numero inteiro: ");
       int numero1 = scanner.nextInt();

       // Solicita o segundo numero
       System.out.print("Digite o segundo numero inteiro: ");
       int numero2 = scanner.nextInt();

       //Calculo
       int resul = numero1 + numero2;

       System.out.println("A soma de" + numero1 + " + " + numero2  +" é " +resul);
       
       scanner.close();
    }
}
