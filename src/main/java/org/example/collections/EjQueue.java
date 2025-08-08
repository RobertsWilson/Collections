package org.example.collections;

import org.example.enums.Marca;
import org.example.model.Auto;

import java.util.*;

public class EjQueue {
  public static void main(String[] args) {
    Auto auto1 = new Auto("ABC123JV", "Rojo", 2020, 14000, "Focus", Marca.FORD);
    Auto auto2 = new Auto("AG012BB", "Azul", 2024, 15000, "C3", Marca.CITROEN);
    Auto auto3 = new Auto("AA123KK", "Negro", 2022, 130000, "C4", Marca.CITROEN);
    Auto auto4 = new Auto("AB123LL", "Gris", 2023, 125000, "Ecosport", Marca.FORD);
    Auto auto5 = new Auto("AB123NN", "Blanco", 2023, 125000, "Gold Trend", Marca.VW);
    Auto auto6 = new Auto("AA123NN", "Gris", 2020, 150000, "Corolla", Marca.TOYOTA);
    Auto auto7 = new Auto("AG124AA", "Rojo", 2024, 25000, "Yaris", Marca.TOYOTA);

    PriorityQueue<Auto> queueAutos = new PriorityQueue<>(Collections.reverseOrder());
    //para agregar elementod uso add(collections)
    queueAutos.add(auto1);


    //parar agregar elementos uso offer (Queue)
    queueAutos.offer(auto2);
    queueAutos.offer(auto3);
    queueAutos.offer(auto4);

    /*para agregar elementos al principio de la cola
    queueAutos.offerFirst(auto5);
    queueAutos.offerFirst(auto6);

     */

    /*para agregar elementos al final de la cola
    queueAutos.offerLast(auto7);

     */

    //Auto auto8 = null
    //NO SE PIUEDEN AGREGAR OBJETOS NULL
    //queueAutos.offer(auto8);

    //toma el primer elemento que tiene la cola
    System.out.println("Element:" + queueAutos.element().toString());

    System.out.println("Peek:" + queueAutos.peek().toString());
    /*System.out.println("Peek Primero:" + queueAutos.peekFirst().toString());
    System.out.println("Peek Segundo:" + queueAutos.peekLast().toString());
     */
    //El ´primero que se agrego es el primero que se elimina
    while (!queueAutos.isEmpty()){
      //poll saca elementos de la cola
      System.out.println("Elimino con Poll: " + queueAutos.poll().toString());
    }

    System.out.println("Esta vacioa?" + " " + queueAutos.isEmpty());

    /*for (Auto auto : queueAutos){
      System.out.println(auto.toString());
    }

     */
  }


}
