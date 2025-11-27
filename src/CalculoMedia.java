import java.util.Scanner;

public class CalculoMedia {
    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
     
     //leitura das três notas
     System.out.print("Digite a primeira nota: ");
     double nota1 = scanner.nextDouble();
    
     System.out.print("Digite a segunda nota: ");
     double nota2 = scanner.nextDouble();
     
     System.out.print("Digite a terceira nota: ");
     double nota3 = scanner.nextDouble();
     
     //Calculo da média aritmética
    double media = (nota1 + nota2 + nota3) / 3;

    //Exibição do resultado
    System.out.printf("A média das três notas é: %.2f\n", media );
    
    scanner.close();
    }
    
}
