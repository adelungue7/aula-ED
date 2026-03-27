package modelo;

public class Produto {

    private static int contador = 1;
    private String name;
    private double preco;
    private int id;

    public Produto(String name, double preco) {
        this.name = name;
        this.preco = preco;
        this.id = contador++;
    }

    public Produto() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getId() {
        return id;
    }


    @Override
    public String toString() {
        return "Produto{" +
                "name='" + name + '\'' +
                ", preco=" + preco +
                ", id=" + id +
                '}';
    }
}
