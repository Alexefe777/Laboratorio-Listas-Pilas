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
        // TODO code application logic here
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
    }
    
}
