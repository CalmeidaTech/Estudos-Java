package exercicios.pratica;
// Imprima a tabuada do 8
public class Exercicios05EstruturaDeRepeticao {
    public static void main(String[] args) {
        int tab = 8;
        for (int i = 1; i <= 10; i++){
            int resultado = tab * i;
            System.out.println(tab+" x "+i+" = "+resultado);
        }
    }
}
