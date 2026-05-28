import arvorebuscabinaria.ArvoreBinaria;
import listadinamica.ListaDinamica;

public class Main {
    void main() {
        ListaDinamica listaDinamica = new ListaDinamica();
        listaDinamica.insere("zonas", 0);
        listaDinamica.insere("abacaxi", 1);
        listaDinamica.insere("manga", 2);
        listaDinamica.insere("banana", 3);
        listaDinamica.imprimir();
        ArvoreBinaria arvore = new ArvoreBinaria();
        listaDinamica.transferir(arvore);
        arvore.ordenar(listaDinamica);
        listaDinamica.imprimir();
    }
}
