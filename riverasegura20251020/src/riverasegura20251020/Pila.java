/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package riverasegura20251020;

/**
 *
 * @author UFG
 */
public class Pila {
    private int[] elementos;
    private int cima;
    private int capacidad;
    
    /*Metodo construcot rde la clase pila, al instanciar la nueva variable de tipo
    pila, entonces se creara en memoria un objecto con los atributos que estan dentro
    de este constructor*/
    public Pila(int tamano){
        this.capacidad = tamano; //cantidad de elementos que se van a almacenar en la pila
        this.elementos = new int[this.capacidad]; //se crea un nuevo arreglo 
        this.cima = -1; //el valor por defecto es -1 (vacia)
    }
    
    /*Metodo para verificar si la pila esta vacia, es decis, si no hay elementos
    apilados*/
    public boolean estaVacia(){
        if (this.cima == -1) {
            //el valor es -1, esta vacia
            return true;
        }else{ //el valor de la pila es un numero diferente de -1, hay elementos
            return false;
        }
    }
    
    /*Metodo para verificar si la pila esta llena, de esta manera tomar la decision
    de no seguir alimentando la pila*/
    public boolean estaLlena(){
        if (this.cima == this.capacidad - 1) {
            //El valor de la cima es igual a la cantidad de elementos
            return true;
        }else{
            //El valor de la cima es diferente a la cantidad de elementos
            return false;
        }
    }
    
    /*Devuelve el valor de la cima, es decir el valor del ultimo elemento insertado
    al arreglo*/
    public int tamano(){
        return this.cima + 1;
    }
    
    
    /*Metodo para agregar elementos a la pila, primero verificamos el tamaño,
    luego se puede agregar el elemento*/
    public void push(int elemento){
        if (estaLlena()) {
            System.out.println("La pila esta llena, no puede agregar el valor: " + elemento);
            //return;
        }else{
            this.cima++; //Se incrementa el valor de la cima
            this.elementos[this.cima] = elemento;//Se agrega el nuevo elemento a la pila
            System.out.println("El valor: " + elemento + " fue agregado a la pila.");
        }
    }
    
    /*Metodo para extraer un elementos de la fila (ultimo insertado)*/
    public int pop(){
        
        //Se verifica que no esta vacia para extraer elemento
        if (estaVacia()) {
            System.out.println("La pila esta vacia, no se puede extraer el elemento");
            //No se realiza ninguna accion
            return -1;
        }else{
            //Si hay elementos que extraer, se crea una nueva variable para almacenarlo
            int elementoExtraido = this.elementos[this.cima]; //La nueva variable posee el valor del
            //del ultimo elemento
            this.cima--;//Se reduce el valor de la cima ya que se extrajo un elemento
            return elementoExtraido;//Se devuelve al usuario el valor extraido
        }
    }
    
    /*Metodo para verificar el ultimo valor insertado, el valor que se puede extrar*/
    public int peek(){
        if (estaVacia()) {
            //Si esta vacia, se muestra mensaje
            System.out.println("La pila esta vacia");
            return -1;
        }else{
            //Se devuelve el ultimo valor insertado y que es extraible;
            return this.elementos[this.cima];
        }
    }
    
    /*Metodo para imprimir los valores que posee una fila, es decir, imprimir todos los valores del array, del ultimo a primero agregado*/
   public void mostrar(){
       //Se verifica que no te vacia
       if (estaVacia()) {
           //Si ta vacia, no pasa nada
           System.out.println("Ta vacia");
       }else{
           //Print salida al usuario
           System.out.println("Contenido de la pila, desde cima hasta base");
           System.out.print("[");
           /*Se recorre iniciando desde el valor de la cima, es decir el ultimo,
           mientras i sea mayor que 0 (aun no llega a la base) i se resta hasta llegar a 0*/
           for (int i = this.cima; i > 0; i--) {
               System.out.print(this.elementos[i]);
               //Se verifica que sea > 0 para imprimir una ,
               if (i>0) {
                   System.out.print(",");
               }
           }
           System.out.print("]");
       }
   }
}
