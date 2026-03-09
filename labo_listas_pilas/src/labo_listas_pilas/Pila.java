/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labo_listas_pilas;

/**
 *
 * @author alexe
 */
public class Pila<T> {
    private Nodo<T> cima;
    private int size;

    public Pila() {
        cima = null;
        size = 0;
    }

    public void push(T valor) {

        Nodo<T> nuevo = new Nodo<>(valor);

        nuevo.siguiente = cima;
        cima = nuevo;

        size++;
    }

    public T pop() {

        if (cima == null) {
            throw new RuntimeException("Pila vacía");
        }

        T dato = cima.dato;
        cima = cima.siguiente;

        size--;

        return dato;
    }

    public T peek() {

        if (cima == null) {
            throw new RuntimeException("Pila vacía");
        }

        return cima.dato;
    }

    public boolean isEmpty() {
        return cima == null;
    }

    public int size() {
        return size;
    }

    public String imprimir() {

        String resultado = "[";

        Nodo<T> actual = cima;

        while (actual != null) {

            resultado += actual.dato;

            if (actual.siguiente != null) {
                resultado += " -> ";
            }

            actual = actual.siguiente;
        }

        resultado += "]";

        return resultado;
    }
}
