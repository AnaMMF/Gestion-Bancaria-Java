/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuentasBancarias;

/**
 * En esta clase, que hereda de CuentaBancaria, se registra el interes que tendra este tipo de cuenta.
 * @author Ana María Moya Fernández
 */
public class CuentaAhorro extends CuentaBancaria {
    
    private double tipoInteresAnual;

    /**
     * Constructor de CuentaAhorro, se llama tambien a los atributos de la cuenta padre.
     * @param tipoInteresAnual
     * @param titular
     * @param saldo
     * @param IBAN 
     */
    public CuentaAhorro(double tipoInteresAnual, Persona titular, double saldo, String IBAN) {
        super(titular, saldo, IBAN);
        this.tipoInteresAnual = tipoInteresAnual;
    }

    //Getter y Setter
    public double getTipoInteresAnual() {
        return tipoInteresAnual;
    }

    public void setTipoInteresAnual(double tipoInteresAnual) {
        this.tipoInteresAnual = tipoInteresAnual;
    }
    
    /**
     * Metodo que sobreescribe el String de su padre. Se encarga de mostrar la informacion de la cuenta. En este caso titular, saldo, IBAN, y el tipo de interes anual de la cuenta.
     * @return devolverInfoString
     */
    @Override
    public String devolverInfoString(){
        return super.devolverInfoString() + ", tipoInteresAnual=" + tipoInteresAnual;
    }
    
}