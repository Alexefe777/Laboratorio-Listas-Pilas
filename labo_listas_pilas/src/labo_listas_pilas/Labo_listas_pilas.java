/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labo_listas_pilas;

/**
 *
 * @author alexe
 */
public class Labo_listas_pilas<T> {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       System.out.println("PRUEBA LISTA SIMPLE");

        ListaSimple<Integer> lista = new ListaSimple<>();

        lista.agregarInicio(10);
        lista.agregarInicio(5);

        System.out.println(lista.imprimir());
        System.out.println("Size: " + lista.size());

        lista.agregarFinal(20);

        System.out.println(lista.imprimir());

        System.out.println("Buscar 10: " + lista.buscarValor(10));
        System.out.println("Buscar 99: " + lista.buscarValor(99));

        System.out.println("Remover: " + lista.removerInicio());
        System.out.println(lista.imprimir());

        System.out.println();



        System.out.println("PRUEBA LISTA DOBLE ");

        DobleLista<String> listaDoble = new DobleLista<>();

        listaDoble.agregarFinal("A");
        listaDoble.agregarFinal("B");
        listaDoble.agregarInicio("Z");

        System.out.println(listaDoble.imprimir());

        System.out.println("Remover final: " + listaDoble.removerFinal());
        System.out.println(listaDoble.imprimir());

        System.out.println("Remover final: " + listaDoble.removerFinal());
        System.out.println("Remover final: " + listaDoble.removerFinal());



        System.out.println();



        System.out.println("PRUEBA PILA ");

        Pila<Integer> pila = new Pila<>();

        pila.push(1);
        pila.push(2);
        pila.push(3);

        System.out.println("Peek: " + pila.peek());

        System.out.println("Pop: " + pila.pop());
        System.out.println("Pop: " + pila.pop());

        System.out.println("¿Está vacía?: " + pila.isEmpty());

        System.out.println("Pop: " + pila.pop());

    }

    
}
