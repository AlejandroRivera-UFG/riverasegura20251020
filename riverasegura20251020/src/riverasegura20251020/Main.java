/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package riverasegura20251020;

/**
 *
 * @author UFG
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Pila miPila = new Pila(5);
        
        System.out.println("La pila esta vacia? " +miPila.estaVacia());
        System.out.println();
        
        System.out.println("Agregando valores con metodo push");
        miPila.push(10);
        miPila.push(20);
        miPila.push(30);
        miPila.push(40);
        miPila.push(50);
        
        System.out.println();
        
        miPila.mostrar();
        System.out.println();
        System.out.println("Tamaño actual de la pila" + " " + miPila.tamano());
        System.out.println();
        
        System.out.println("Agregar elemento con la pila llena");
        miPila.push(60);
        System.out.println();
        
        System.out.println("Verificar ultimo valor agregado");
        System.out.println(miPila.peek());
        
        System.out.println("Extraer valor de la pila");
        System.out.println("Se ha extraido el valor de: " + miPila.pop());//Sacar ultimo
        System.out.println("Se ha extraido el valor de: " + miPila.pop());//Sacarlo otra vez
        
        System.out.println("Mostrando valores de la pila");
        miPila.mostrar();
        System.out.println("Tamaño actual " + miPila.tamano() + " elementos");
        System.out.println();
        
        System.out.println("Se extraen los elementos de la fila");
        /*Se recorren los valores de la pila*/
        while (miPila.estaVacia()) {
            System.out.println("Se ha extraido el valor de: " + miPila.pop());
        }
        System.out.println();
        
        miPila.pop();
        System.out.println();
        
        System.out.println("Verificacion del ultimo valor agregado");
        System.out.println("El elemento de la cima es " + miPila.peek());
        System.out.println();
    }
    
}
