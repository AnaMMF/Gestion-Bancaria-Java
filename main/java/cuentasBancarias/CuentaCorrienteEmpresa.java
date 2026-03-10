/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuentasBancarias;


/**
 * En esta clase, que hereda de CuentaCorriente, que a su vez hereda de CuentaBancaria, se registra los intereses que tendra este tipo de cuenta por descubierto.
 * @author Ana María Moya Fernández
 */
public class CuentaCorrienteEmpresa extends CuentaCorriente {
    
    private double maximoDescubierto;
    private double tipoInteresDescubierto;
    private double comisiónFijaDescubierto;

    /**
     * Constructor de CuentaCorrienteEmpresa, se llama tambien a los atributos de la cuenta padre
     * @param maximoDescubierto
     * @param tipoInteresDescubierto
     * @param comisiónFijaDescubierto
     * @param listaEntidades
     * @param titular
     * @param saldo
     * @param IBAN 
     */
    public CuentaCorrienteEmpresa(double maximoDescubierto, double tipoInteresDescubierto, double comisiónFijaDescubierto, String listaEntidades, Persona titular, double saldo, String IBAN) {
        super(listaEntidades, titular, saldo, IBAN);
        this.maximoDescubierto = maximoDescubierto;
        this.tipoInteresDescubierto = tipoInteresDescubierto;
        this.comisiónFijaDescubierto = comisiónFijaDescubierto;
    }

    //Getters y Setters
    public double getMaximoDescubierto() {
        return maximoDescubierto;
    }

    public void setMaximoDescubierto(double maximoDescubierto) {
        this.maximoDescubierto = maximoDescubierto;
    }

    public double getTipoInteresDescubierto() {
        return tipoInteresDescubierto;
    }

    public void setTipoInteresDescubierto(double tipoInteresDescubierto) {
        this.tipoInteresDescubierto = tipoInteresDescubierto;
    }

    public double getComisiónFijaDescubierto() {
        return comisiónFijaDescubierto;
    }

    public void setComisiónFijaDescubierto(double comisiónFijaDescubierto) {
        this.comisiónFijaDescubierto = comisiónFijaDescubierto;
    }
    
    /**
     * Metodo que sobreescribe el String de su padre. Se encarga de mostrar la informacion de la cuenta. En este caso titular, saldo, IBAN, y los tipo de interes por descubierto de la cuenta.
     * @return devolverInfoString
     */
    @Override
    public String devolverInfoString(){
        return super.devolverInfoString() + ", maximoDescubierto=" + maximoDescubierto + ", tipoInteresDescubierto=" + tipoInteresDescubierto + ", comisionFijaDescubierto=" + comisiónFijaDescubierto;
    }

    
}
