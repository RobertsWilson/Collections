package org.example.model;

import org.example.enums.Marca;

import java.util.Objects;

public class Auto implements Comparable{
  private String patente;
  private String color;
  private int anio;
  private int kilometraje;
  private String modelo;
  private Marca marca;

  //Sobrecarga de metodos constructores
  public Auto(String patente) {
    this.patente = patente;
  }

  public Auto(String patente, String color, int anio, int kilometraje, String modelo, Marca marca) {
    this.patente = patente;
    this.color = color;
    this.anio = anio;
    this.kilometraje = kilometraje;
    this.modelo = modelo;
    this.marca = marca;
  }

  //getters and setters

  public String getPatente() {
    return patente;
  }

  public void setPatente(String patente) {
    this.patente = patente;
  }

  public String getColor() {
    return color;
  }

  public void setColor(String color) {
    this.color = color;
  }

  public int getAnio() {
    return anio;
  }

  public void setAnio(int anio) {
    this.anio = anio;
  }

  public int getKilometraje() {
    return kilometraje;
  }

  public void setKilometraje(int kilometraje) {
    this.kilometraje = kilometraje;
  }

  public String getModelo() {
    return modelo;
  }

  public void setModelo(String modelo) {
    this.modelo = modelo;
  }

  public Marca getMarca() {
    return marca;
  }

  public void setMarca(Marca marca) {
    this.marca = marca;
  }

  @Override
  public String toString() {
    return "Auto: " +
        " patente='" + patente + '\'' +
        ", color='" + color + '\'' +
        ", anio=" + anio +
        ", kilometraje=" + kilometraje +
        ", modelo='" + modelo + '\'' +
        ", marca=" + marca +
        '.';
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Auto auto)) return false;
    return Objects.equals(getPatente(), auto.getPatente()) &&
        Objects.equals(getModelo(), auto.getModelo()) &&
        getMarca() == auto.getMarca();
  }

  @Override
  public int hashCode() {
    return Objects.hash(getPatente(), getModelo(), getMarca());
  }

  @Override
  public int compareTo(Object o) {
    //El entero que devuelve esta funcion puede ser: -1: menor  0: igual  1: mayor
    Auto auto = (Auto) o;
    int resultado = Integer.compare(this.anio, auto.anio);
    if (resultado==0){
      resultado = Integer.compare(this.kilometraje, auto.kilometraje);
    }
    return resultado;
  }
}
