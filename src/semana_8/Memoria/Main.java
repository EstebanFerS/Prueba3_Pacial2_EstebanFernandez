/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package semana_8.Memoria;

import java.util.Scanner;

/**
 *
 * @author esteb
 */
public class Main {

    public static void main(String[] args) throws InterruptedException {
        Scanner lea = new Scanner(System.in);
        Lista lista = new Lista();
        int opc = 0;
        do {
            System.out.print("\n");
            System.out.println("-------Menu Insano-------");
            System.out.println("1. Agregar Nodo");
            System.out.println("2. Buscar Nodo");
            System.out.println("3. Eliminar Nodo");
            System.out.println("4. Ver Lista de Nodos");
            System.out.println("5. Size");
            System.out.println("6. Agregar Nodo por Index");
            System.out.println("7. Salir");
            System.out.print("Ingrese una opcion: ");
            opc = lea.nextInt();
            System.out.print("\n");
            switch (opc) {
                case 1:
                    System.out.print("Ingrese el codigo: ");
                    int code = lea.nextInt();
                    System.out.print("Ingrese el nombre: ");
                    String name = lea.next();
                    lista.add(new Nodo(code, name));
                    System.out.println("Anadido Correctamente");
                    Thread.sleep(1200);
                    break;
                case 2:
                    System.out.print("Ingrese el codigo a buscar: ");
                    int codeBuscar = lea.nextInt();
                    Nodo nodoEncontrado = lista.get(codeBuscar);
                    if (nodoEncontrado != null) {
                        System.out.println(nodoEncontrado);
                    } else {
                        System.out.println("No existe nodo con dicho codigo");
                    }
                    Thread.sleep(1200);
                    break;
                case 3:
                    System.out.print("Ingrese el codido a eliminar: ");
                    int codeEliminar = lea.nextInt();
                    if (lista.remove(codeEliminar)) {
                        System.out.println("Eliminado Correctamente");
                    } else {
                        System.out.println("No existe nodo con dicho codigo");
                    }
                    break;
                case 4:
                    if (!lista.isEmpty()) {
                        System.out.println("Lista Completa de Nodos");
                        lista.print();

                    } else {
                        System.out.println("Lista Vacia");
                    }
                    Thread.sleep(1200);
                    break;
                case 5:
                    System.out.println("Tamanio Actual: " + lista.size());
                    Thread.sleep(1200);
                    break;
                case 6:
                    System.out.print("Ingrese una posicion de la lista: ");
                    int posc = lea.nextInt();
                    System.out.print("Ingrese el codigo: ");
                    int codeIndex = lea.nextInt();
                    System.out.print("Ingrese el nombre: ");
                    String nameIndex = lea.next();
                    try {

                        lista.add(posc, new Nodo(codeIndex, nameIndex));
                        System.out.println("Nodo insertado correctamente en la posicion " + posc);
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    Thread.sleep(1200);
                    break;
                case 7:
                    System.out.println("Saliendo");
                    Thread.sleep(2000);
                    break;
                default:
                    System.out.println("Opcion no valida del menu ekisde");
                    break;
            }
        } while (opc != 7);
    }

}
