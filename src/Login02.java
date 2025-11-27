// Criar um sistema de login simples
// Dependencias:
    // 1- Scanner para entrada de dados

import java.util.Scanner;
public class Login02 {

    public static void main(String[] args) {
    // Requisitos:
        // 2- Definir um nome de usuario e uma senha predefinidos
        String userDefault = "admin";
        String passwordDefault = "1234";
        // 3 - Pedir o nome de usuario e a senha
 
        // - criar um objeto Scanner para ler a entrada do usuario
        Scanner scanner = new Scanner(System.in);
 
        // - pedir o nome de usuario
        System.out.print("Digite o nome de usuario: ");
        String userInput = scanner.nextLine();
 
        // - pedir a senha
        System.out.print("Digite a senha: ");
        String passwordInput = scanner.nextLine();
 
        // 4 - Verificar se o nome de usuario e a senha estao corretos
        if(userInput.equals(userDefault) && passwordInput.equals(passwordDefault)) {
            // 5 - Se estiverem corretos, exibir uma mensagem de boas-vindas
            System.out.println("Bem-vindo, " + userInput + "!");
        } else {
            //6 - Se estiverem incorretos, exibir uma mensagem de erro
            System.out.println("Erro: Nome de usuario ou senha incorretos.");
        }
        // Fechar o scanner
        scanner.close();
    }
}
