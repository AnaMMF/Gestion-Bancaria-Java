/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuentasBancarias;

/**
 * En esta clase, que hereda de CuentaCorriente, se registra la comision por mantenimiento que tendra este tipo de cuenta.
 * @author Ana María Moya Fernández
 */
public class CuentaCorrientePersonal extends CuentaCorriente{
    
    private double comisionMantenimiento;

    /**
     * Constructor de CuentaCorrientePersonal, se llama tambien a los atributos de la cuenta padre.
     * @param comisionMantenimiento
     * @param listaEntidades
     * @param titular
     * @param saldo
     * @param IBAN 
     */
    public CuentaCorrientePersonal(double comisionMantenimiento, String listaEntidades, Persona titular, double saldo, String IBAN) {
        super(listaEntidades, titular, saldo, IBAN);
        this.comisionMantenimiento = comisionMantenimiento;
    }

    //Getter y Setter
    public double getComisionMantenimiento() {
        return comisionMantenimiento;
    }

    public void setComisionMantenimiento(double comisionMantenimiento) {
        this.comisionMantenimiento = comisionMantenimiento;
    }
    
    /**
     * Metodo que sobreescribe el String de su padre. Se encarga de mostrar la informacion de la cuenta. En este caso titular, saldo, IBAN, y el tipo de comision de mantenimiento de la cuenta.
     * @return devolverInfoString
     */
    @Override
    public String devolverInfoString(){
        return super.devolverInfoString() + ", comisionMantenimiento=" + comisionMantenimiento;
    }
    

    
}
