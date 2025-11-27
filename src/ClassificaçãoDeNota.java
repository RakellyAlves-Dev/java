import java.util.Scanner;
public class ClassificaçãoDeNota {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in); 
       
       System.out.print("Digite a nota: ");
     double nota = scanner.nextDouble();

     if (nota >= 0 && nota <= 4) {

        System.out.println(" Voce foi reprovado!");

     }else if (nota > 4 && nota < 5) {

        System.out.println(" Voce foi reprovado!");

     } else if ( nota >= 5 && nota <= 6 ) {

      System.out.println(" Vai pra recuperação!");

     }else if ( nota > 6 && nota < 7 ) {

      System.out.println(" Vai pra recuperação!");

    }else if ( nota >= 7 && nota <= 8 ) {

        System.out.println(" Aprovado!");

     } else if ( nota > 8 && nota < 9) {

       System.out.println(" Aprovado!");

     }else if ( nota >= 9 && nota <= 10) {

       System.out.println(" Excelente!");
     }
     
     scanner.close();
    }
}
