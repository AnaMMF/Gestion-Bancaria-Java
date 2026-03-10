/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuentasBancarias;

/**
 * En esta clase, que hereda de CuentaBancaria, se registra entidades autorizadas para cobrar recibos de la cuenta.
 * @author Ana María Moya Fernández
 */
public abstract class CuentaCorriente extends CuentaBancaria {
    
    private String listaEntidades;

    /**
     * Constructor de CuentaCorriente, se llama tambien a los atributos de la cuenta padre.
     * @param listaEntidades
     * @param titular
     * @param saldo
     * @param IBAN 
     */
    public CuentaCorriente(String listaEntidades, Persona titular, double saldo, String IBAN) {
        super(titular, saldo, IBAN);
        this.listaEntidades = listaEntidades;
    }
    
    //Getter y Setter
    public String getListaEntidades() {
        return listaEntidades;
    }

    public void setListaEntidades(String listaEntidades) {
        this.listaEntidades = listaEntidades;
    }
    
    /**
     * Metodo que sobreescribe el String de su padre. Se encarga de mostrar la informacion de la cuenta. En este caso titular, saldo, IBAN, y una lista de entidades.
     * @return devolverInfoString
     */
    @Override
    public String devolverInfoString(){
        return super.devolverInfoString() + ", listaEntidades=" + listaEntidades;
    }

}
