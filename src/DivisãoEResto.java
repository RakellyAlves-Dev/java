import java.util.Scanner;

public class DivisãoEResto {
    public static void main(String[] args) {
     Scanner scanner = new Scanner (System.in);   

     System.out.println("Digite um numero inteiro: ");
     int n1 = scanner.nextInt();

     System.out.println("Digite o segundo numero inteiro: ");
     int n2 = scanner.nextInt();
     
     //Condicional
     if (n2 != 0) {
     int div = (n1/n2);
     System.out.println("O resultado é:" + div);

    int resto = n1 % n2;
    System.out.println("O resto da divisão de " + n1 + " % " + n2 + " é " + resto);
     } else {
     System.out.println ("Erro: divisão por zero não é permitido!");
     };
    scanner.close();
    }
}
