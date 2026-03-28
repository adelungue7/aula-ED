package principal;

import lista.Lista;
import modelo.Produto;

public class UsaLista {
    public static void main(String[] args) {

        Produto p1 = new Produto("Dolly", 500);
        Produto p2 = new Produto("Fanta", 250);
        Produto p3 = new Produto("Pepsi", 370);

        Lista listaProduto = new Lista();
        listaProduto.inserir(p1);
        listaProduto.inserir(p2);
        listaProduto.inserir(p3);

        listaProduto.exibir();

        listaProduto.inverter();

        System.out.println();

        listaProduto.exibir();

        System.out.println("REMOÇÃO");
        if(listaProduto.remover(2)) {
            System.out.println("Produto removido!");
            listaProduto.exibir();
        }
        else {
            System.out.println("Esse produto não existe (id não encontrado)");
        }
        listaProduto.limpar();
        System.out.println();
        listaProduto.exibir();
    }
}
