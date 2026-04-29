package exercicios.pratica;
// Imprima números de 1 até 1000, mas pare quando encontrar o primeiro número divisível por 13.
public class Exercicios08EstruturaDeRepeticao {
    public static void main(String[] args) {
        int i = 1;
        for (i = 1; i <= 1000; i++){
            if(i % 13 == 0){
                System.out.println(i);
                break;
            }
        }
    }
}
