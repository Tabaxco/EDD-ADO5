package arvorebuscabinaria;

import listadinamica.ListaDinamica;

public class ArvoreBinaria {
    private No raiz;
    private int posAtual = 0;

    private boolean arvoreVazia() {
        return (this.raiz == null);
    }

    private int grau(No no) {
        if((no.getEsquerda() == null) && (no.getDireita() == null)) return 0;
        if((no.getEsquerda() != null) && (no.getDireita() == null)) return 1;
        if((no.getEsquerda() == null) && (no.getDireita() != null)) return 1;
        return 2;
    }

    public boolean inserir(String valor) {
        No novoNo = new No(valor);

        if(arvoreVazia()) {
            this.raiz = novoNo;
            return true;
        }

        No auxNo = this.raiz;
        No tempNo = null;
        while (auxNo != null) {
            tempNo = auxNo;
            if (auxNo.getValor().compareToIgnoreCase(valor) < 0) {
                auxNo = auxNo.getDireita();
            } else {
                auxNo = auxNo.getEsquerda();
            }
        }

        if(tempNo.getValor().compareToIgnoreCase(valor) < 0) {
            tempNo.setDireita(novoNo);
        } else {
            tempNo.setEsquerda(novoNo);
        }
        return true;
    }

    private void incurso(No aux, ListaDinamica listaDinamica) {
        if(aux.getEsquerda() != null) incurso(aux.getEsquerda(), listaDinamica);
        listaDinamica.insere(aux.getValor(), posAtual);
        posAtual++;
        if (aux.getDireita() != null) incurso(aux.getDireita(), listaDinamica);
    }

    public void ordenar(ListaDinamica listaDinamica) {
        System.out.println("Incurso: ");
        listaDinamica.limpar();
        incurso(this.raiz, listaDinamica);
        System.out.println("");
    }
}
