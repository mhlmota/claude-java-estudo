import java.util.*;

public class CollectionStreamAPI {

    public static List<Integer> apenasPares(List<Integer> numeros) {
        List<Integer> resultado = new ArrayList<Integer>();
        for( Integer num : numeros) {
            if( num % 2 == 0 ) {
                resultado.add(num);
            }
        }
        return resultado;
    }

    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<Integer>();
        for( int i=1; i<=20; i++ ) {
            numeros.add(i);
        }


        List<Integer> resultado = CollectionBasico.apenasPares(numeros);
        for( Integer num : resultado) {
            System.out.print(num);
            System.out.print(" ");
        }
    }
}