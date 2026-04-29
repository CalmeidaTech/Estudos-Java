package exercicios.pratica;
// Imprima números de 1 até 30, mas não imprima os múltiplos de 4.
public class Exercicios09EstruturaDeRepeticao {
    public static void main(String[] args) {

        for (int i = 1; i <= 30; i++){
            if( i % 4 == 0){
                continue;
            }
            System.out.println(i);
        }
    }
}