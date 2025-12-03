/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package semana_8.Memoria;

/**
 *
 * @author esteb
 */
public class Lista {

    private Nodo inicio = null;
    private int size = 0;

    public boolean isEmpty() {
        return inicio == null;
    }

    public void add(Nodo obj) {
        if (obj == null) {
            return;
        }
        if (isEmpty()) {
            inicio = obj;
        } else {
            Nodo temp = inicio;
            while (temp.sigte != null) {
                temp = temp.sigte;
            }
            temp.sigte = obj;
        }
        size++;
    }

    public void print() {
        Nodo temp = inicio;
        while (temp != null) {
            System.out.println(temp.toString());
            temp = temp.sigte;
        }
    }

    public Nodo get(int code) {
        Nodo temp = inicio;
        while (temp != null) {
            if (temp.codigo == code) {
                return temp;
            }
            temp = temp.sigte;
        }
        return null;
    }

    public boolean remove(int code) {
        if (inicio.codigo == code) {
            inicio = inicio.sigte;
            size--;
            return true;
        }

        Nodo anterior = inicio;
        Nodo actual = inicio.sigte;
        while (actual != null) {
            if (actual.codigo == code) {
                anterior.sigte = actual.sigte;
                size--;
                return true;
            }
            anterior = actual;
            actual = actual.sigte;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public void add(int Index, Nodo obj) {
        if (Index < 0 || Index > size) {
            throw new IndexOutOfBoundsException("Inidice Fuera de Rango bro");
        }
        
        Nodo temp = inicio;
        for (int i = 0; i < Index - 1; i++) {
            temp = temp.sigte;
        }

        obj.sigte = temp.sigte;
        temp.sigte = obj;

        size++;
    }
}
