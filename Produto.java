import java.util.*;
import java.util.stream.*;

public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }

    @Override
    public String toString() {
        return nome + " (R$ " + preco + ")";
    }

    public static List<String> nomesDosCarosOrdenados(List<Produto> produtos) {
        return produtos.stream()
            .filter(item -> item.preco > 100)
            //.sorted((item1, item2) -> Double.compare(item1.preco, item2.preco))
            .sorted((item1, item2) -> Double.compare(item2.preco, item1.preco))
            //.sorted(Comparator.comparingDouble(item -> item.preco))
            //.sorted(Comparator.comparingDouble(Produto::getPreco).reversed())
            .map(item -> item.toString())
            .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        Produto p1 = new Produto("P1", 100.00);
        Produto p2 = new Produto("P2", 105.00);
        Produto p3 = new Produto("P3", 100.01);
        List<Produto> produtos = new ArrayList<>();
        produtos.add(p1);
        produtos.add(p2);
        produtos.add(p3);

        Produto.nomesDosCarosOrdenados(produtos).forEach(item -> System.out.println(item));
    }
}