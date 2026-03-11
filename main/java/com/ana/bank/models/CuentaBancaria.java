/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ana.bank.models;

import com.ana.bank.interfaces.Printable;

/**
 * En esta clase, que es clase padre, se implementa la interfaz Imprimible.
 * @author Ana María Moya Fernández
 */
public abstract class CuentaBancaria implements Printable {
    
    private Persona titular;
    private double saldo;
    private String IBAN;    
    
    /**
     * Constructor de CuentaBancaria
     * @param titular
     * @param saldo
     * @param IBAN 
     */
    public CuentaBancaria(Persona titular, double saldo, String IBAN) {
        this.titular = titular;
        this.saldo = saldo;
        this.IBAN = IBAN;
    }
    //Getters y Setters
    public Persona getTitular() {
        return titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getIBAN() {
        return IBAN;
    }

    public void setIBAN(String IBAN) {
        this.IBAN = IBAN;
    }
    
    /**
     * Metodo String que hace uso de Imprimible y se encarga de devolver los datos almacenados en los atributos de la clase CuentaBancaria.
     * @return returnInfoString
     */
    @Override
    public String returnInfoString(){
        return "titular=" + titular.returnInfoString() + ", saldo=" + saldo + ", IBAN=" + IBAN;
    }

}
