import java.util.*;
import java.util.stream.*;

public class CollectionStreamAPI {

    public static List<Integer> apenasPares(List<Integer> numeros) {
        List<Integer> resultado = new ArrayList<Integer>();


        return numeros.stream()    // Transforma numeros em uma stream
            .filter(num -> num % 2 == 0)        // declara num que será um item dentro da lista... testa a condição de cada item
            .collect(Collectors.toList());      // gera o resultado final, no caso coletar o que foi filtrado para uma lista
    }

    public static void main(String[] args) {
        List<Integer> numeros = IntStream.rangeClosed(1, 20)
            .boxed()
            .collect(Collectors.toList());

        List<Integer> resultado = CollectionStreamAPI.apenasPares(numeros);
        resultado.stream()
            .forEach(item -> {
                System.out.print(item);
                System.out.print(" ");
            });
    }
}