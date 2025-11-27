import java.util.Scanner;

public class IntervaloNumérico {
    public static void main(String[] args) {
       Scanner scanner= new Scanner (System.in); 
       
       System.out.print("Digite um numero inteiro: ");
       int n1 = scanner.nextInt();
       
       if ( n1 >= 10  && n1 <= 100 ) {
       System.out.println("O numero está entre 10 e 100");
       } else {
        System.out.println("O numero não está entre 10 e 100");
       }
       scanner.close();
    }
}
