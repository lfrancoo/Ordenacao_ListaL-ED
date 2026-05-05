package model;

public class Main {
    public static void main(String[] args) throws Exception {

        Lista<Integer> lista = new Lista<>();

        lista.addLast(10);
        lista.addLast(5);
        lista.addLast(8);
        lista.addLast(1);
        lista.addLast(9);
        lista.addLast(2);
        lista.addLast(4);
        lista.addLast(7);
        lista.addLast(3);
        lista.addLast(6);

        System.out.print("Lista original: ");
        lista.imprimir();

        lista.quickSort();

        System.out.print("\nLista ordenada: ");
        lista.imprimir();
    }
}