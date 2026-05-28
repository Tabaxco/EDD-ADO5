package listadinamica;

import arvorebuscabinaria.ArvoreBinaria;

public class ListaDinamica {
    private Node inicio = null;

    private boolean listaVazia() {
        return (this.inicio == null);
    }

    private int tamanhoLista() {
        if(listaVazia()) return 0;
        Node temp = this.inicio;
        int tamanhoLista = 0;
        while (temp != null) {
            tamanhoLista += 1;
            temp = temp.getProximo();
        }
        return tamanhoLista;
    }

    private void insereInicio(String valor) {
        Node novoNo = new Node(valor);

        if(listaVazia()) {
            this.inicio = novoNo;
        } else {
            novoNo.setProximo(this.inicio);
            this.inicio = novoNo;
        }

    }

    private void insereFim(String valor) {
        Node aux = this.inicio;

        while(aux.getProximo() != null) {
            aux = aux.getProximo();
        }

        Node novoNo = new Node(valor);
        aux.setProximo(novoNo);
    }

    private void insereMeio(String valor, int pos) {
        Node aux = this.inicio;

        for(int i = 1; i < pos; i++) {
            aux = aux.getProximo();
        }

        Node novoNo = new Node(valor);
        novoNo.setProximo(aux.getProximo());
        aux.setProximo(novoNo);
    }

    public boolean insere(String valor, int pos) {

        if(pos == 0 && listaVazia()) {
            insereInicio(valor);
            return true;
        }

        if(pos == 0) {
            insereInicio(valor);
            return true;
        }

        if(pos == tamanhoLista()) {
            insereFim(valor);
            return true;
        }

        if(pos > 0 && pos < tamanhoLista()) {
            insereMeio(valor, pos);
            return true;
        }

        return false;
    }

    private void deletarInicio() {
        if(listaVazia()) {
            System.out.println("Lista já está vazia.");
        } else {
            this.inicio = this.inicio.getProximo();
        }
    }

    private void deletarFim() {
        Node aux = this.inicio;
        Node aux2 = null;

        while(aux.getProximo() != null) {
            aux2 = aux;
            aux = aux.getProximo();
        }
        aux2.setProximo(null);
    }

    private void deletarMeio(int pos) {
        Node aux = this.inicio;
        int i = 0;

        while (i != pos-1) {
            aux = aux.getProximo();
            i++;
        }

        aux.setProximo(aux.getProximo().getProximo());
    }

    public boolean deletar(int pos) {
        if(listaVazia()) return false;

        if(pos < 0) {
            System.out.println("Posição inválida");
            return false;
        }

        if(pos == 0) {
            deletarInicio();
            return true;
        }

        if (pos > 0 && pos < tamanhoLista()-1) {
            deletarMeio(pos);
            return true;
        }

        if(pos == tamanhoLista()-1) {
            deletarFim();
            return true;
        }
        return false;
    }

    public void imprimir() {
        Node aux = this.inicio;
        int i = 0;
        while(aux != null) {
            System.out.println(aux.getValor());
            System.out.println(i);
            System.out.println("");
            i++;
            aux = aux.getProximo();
        }
    }

    public void transferir(ArvoreBinaria arvore) {
        Node aux = this.inicio;
        while (aux != null) {
            arvore.inserir(aux.getValor());
            aux = aux.getProximo();
        }
    }

    public void limpar() {
        this.inicio = null;
    }

}
