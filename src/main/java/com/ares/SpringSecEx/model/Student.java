package com.ares.SpringSecEx.model;

/**
 * Student
 */
public class Student {

  private String genero;
  private Integer edad;
  private String nombre;

  public Student(String genero, Integer edad, String nombre) {
    this.genero = genero;
    this.edad = edad;
    this.nombre = nombre;
  }

  public String getGenero() {
    return genero;
  }

  public void setGenero(String genero) {
    this.genero = genero;
  }

  public Integer getEdad() {
    return edad;
  }

  public void setEdad(Integer edad) {
    this.edad = edad;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

}
