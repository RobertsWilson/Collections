package org.example.collections;

import org.example.enums.Marca;
import org.example.model.Auto;

import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

public class EjMaps {
  public static void main(String[] args) {
    Auto auto1 = new Auto("ABC123JV", "Rojo", 2020, 14000, "Focus", Marca.FORD);
    Auto auto2 = new Auto("AG012BB", "Azul", 2024, 15000, "C3", Marca.CITROEN);
    Auto auto3 = new Auto("AA123KK", "Negro", 2022, 130000, "C4", Marca.CITROEN);
    Auto auto4 = new Auto("AB123LL", "Gris", 2023, 125000, "Ecosport", Marca.FORD);
    Auto auto5 = new Auto("AB123NN", "Blanco", 2023, 125000, "Gold Trend", Marca.VW);
    Auto auto6 = new Auto("AA123NN", "Gris", 2020, 150000, "Corolla", Marca.TOYOTA);
    Auto auto7 = new Auto("AG124AA", "Rojo", 2024, 25000, "Yaris", Marca.TOYOTA);

    //Mapa de doble entrada: clave : Integer, Valor : List<Auto>
        //<clave, valor> las claves no se pueden repetir, los valores pueden repetirse
    HashMap<Integer, List<Auto>> mapaAutos = new HashMap<>();

    HashMap<String, Auto> mapaAutosPorPatente = new HashMap<>();

    mapaAutosPorPatente.put("AG012BB", auto2);
    mapaAutosPorPatente.put("AA123KK", auto3);
    mapaAutosPorPatente.put("AG124AA", auto7);

    //para obtener un valor del mapa por clave
    System.out.println("Esta el auto con patente AA123NN? ");
    mapaAutosPorPatente.containsKey("AA123NN");

    //PARA VER SI EXISTE UN AUTO ESTA EN EL MAPA POR PATENTE
    System.out.println("Esta el auto2? ");
    System.out.println(mapaAutosPorPatente.containsValue(auto2));

    //obgtener un auto por patente(clave) y mostrarlo
    System.out.println(mapaAutosPorPatente.get("AG012BB").toString());

    //Para recorrer el pmapa (pares atributo - valor)
    //por cada put que usea tengo una entrada en el mapa (1 par atributo - valor)

    for (Entry<String, Auto> fila : mapaAutosPorPatente.entrySet()){
      //PUEDO MOSTRAR EL ATRIBUTO CLAVE
      System.out.println("Clave: Patente: " + fila.getKey());
      //PUEDO MOSTRAR EL VALOR
      System.out.println("El valor del auto es: " + fila.getValue());
    }
  }
}
