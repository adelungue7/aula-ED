package lista;

import modelo.Produto;

public class Lista {

    private No inicio, atual, aux;

    public void inserir(Produto produto) {
        if (inicio == null) {
            inicio = new No(produto, null);
            aux = inicio;
        } else {
            atual = new No(produto, null);
            aux.setProx(atual);
            aux = atual;

        }
    }


    public void exibir() {

        No exibir = inicio;
        System.out.println("Segue lista abaixo: ");
        while (exibir != null) {
            System.out.println(exibir.getProduto());
            exibir = exibir.getProx();
        }
    }

    public Produto pesquisar(int id) {

        No exibir = inicio;

        while (exibir != null) {
            if (id == exibir.getProduto().getId()) {
                System.out.println(exibir.getProduto());
                return exibir.getProduto();
            }
            exibir = exibir.getProx();
        }
        return null;
    }

    public boolean atualizar(double preco, int id) {
        No exibir = inicio;

        while (exibir != null) {
            if (id == exibir.getProduto().getId()) {
                exibir.getProduto().setPreco(preco);
                System.out.println("Preço atualizado com sucesso!" + " \nProduto: " + exibir.getProduto().getName() +
                        "\nNovo valor: R$" + exibir.getProduto().getPreco());
                return true;
            }
            exibir = exibir.getProx();
        }
        System.out.println("Não encontramos o produto por este id.");
        return false;
    }

    public boolean remover(int id) {
        //buscar produto
        No remov = inicio, anterior = inicio;
        while (remov != null) {
            if (id == remov.getProduto().getId()) {
                break;
            }
            anterior = remov;
            remov = remov.getProx();
        }
        if (remov != null) {
            if (remov == inicio) {
                inicio = remov.getProx();
                remov.setProx(null);
            } else if (remov == atual) {
                atual = anterior;
                aux = anterior;
                anterior.setProx(null);
            } else {
                anterior.setProx(remov.getProx());
                remov.setProx(null);
            }
            return true;
        }
        return false;
    }

    public void inverter() {
        {
            if (inicio == null || inicio.getProx() == null) {
                return;
            }

            No anterior = null;
            No atual = inicio;
            No proximo;

            while (atual != null) {

                proximo = atual.getProx();

                atual.setProx(anterior);

                anterior = atual;
                atual = proximo;
            }

            inicio = anterior;
            aux = inicio;
        }
    }
    public void limpar() {
        while (inicio != null) {
            remover(inicio.getProduto().getId());
        }

        System.out.println("produtos removidos.");
    }
}