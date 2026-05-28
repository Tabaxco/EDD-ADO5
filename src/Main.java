import arvorebuscabinaria.ArvoreBinaria;
import listadinamica.ListaDinamica;

public class Main {
    void main() {
        ListaDinamica listaDinamica = new ListaDinamica();
        listaDinamica.insere("oi", 0);
        listaDinamica.insere("jonas", 1);
        listaDinamica.imprimir();
        ArvoreBinaria arvore = new ArvoreBinaria();
        listaDinamica.transferir(arvore);
        arvore.ordenar(listaDinamica);
        listaDinamica.imprimir();


    }
}
