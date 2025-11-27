import java.util.Scanner;

public class ConversãodeTemperatura {
    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
        
    System.out.print("Digite o grau C: ");
     double C = scanner.nextDouble();  

     Double mult = C * 1.8 ;
     Double soma = mult + 32;
     Double F = soma;
      
     System.out.printf("A temperatura fahrenheit é: %.2f\n"+ F );
     
     scanner.close();

    }
}
