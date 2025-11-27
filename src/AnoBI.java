import java.util.Scanner;

public class AnoBI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.print("Digite a ano: ");
        int years = scanner.nextInt();
        if (years % 4 == 0 && years % 100 != 00 || years % 400 == 0) {
            System.out.println(years + " um ano bissexto.");
        }else {
            System.out.println(years + "não é bissexto.");
        }
        scanner.close();

    
    }
}
