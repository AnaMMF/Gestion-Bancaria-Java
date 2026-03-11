/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ana.bank.models;

import com.ana.bank.interfaces.Printable;

/**
 * En esta clase, que implementa la interfaz Imprimible, se registran los datos del titular asociado a la cuenta.
 * @author Ana María Moya Fernández
 */
public class Persona implements Printable {

    private String nombre;
    private String apellidos;
    private String DNI;
/**
 * Metodo constructor de la clase Persona.
 * @param nombre
 * @param apellidos
 * @param DNI 
 */
    public Persona(String nombre, String apellidos, String DNI) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.DNI = DNI;
    }

    //Getter y Setter
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    /**
     * Metodo que se encarga de mostrar la informacion de la cuenta. En este caso titular, saldo e IBAN del titular de la cuenta.
     * @return returnInfoString
     */
    @Override
    public String returnInfoString() {
        return "Nombre=" + nombre + ", Apellidos=" + apellidos + ", DNI=" + DNI;
    }
    
}
