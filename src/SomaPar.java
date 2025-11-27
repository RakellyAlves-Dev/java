public class SomaPar {
    public static void main(String[] args) {
        int [] numero = {1 , 2 ,3 ,4 , 5 ,6};
        int soma = 0;
        for (int n : numero){ //Para ir atras de numeros dentro da variavel
         if(n % 2 == 0){  //Identifica se é par ou não dividise por 2
          soma +=n; // soma e atribuir a soma
         }
        }
        System.out.println("A soma dos números pares é: " + soma);
        }
    }

