/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ana.bank.logic;

import com.ana.bank.models.CuentaBancaria;

/**
 * Esta clase almacena las cuentas registradas en un array. Contiene metodos para buscar en las posiciones 
 * del array una concreta, insertar datos en posiciones, modificarlas y mostrar la informacion que contienen.
 * @author Ana María Moya Fernández
 */
public class Banco {
    private CuentaBancaria[] nuevaCuenta;
    private int cuentasRegistradas=0;

    /**
    *Metodo constructor que inicializa el array nuevoCoche
    */
    public Banco() {
        this.nuevaCuenta = new CuentaBancaria[99];//el array tiene 100 posiciones porque comienza en cero
        this.cuentasRegistradas = 0;//para asignar posicion a la accerder del array y saber cuantos hay registrados
    }//fin constructor

    /**
     * El metodo abrirCuenta permite pasar la informacion que se almacena en la clase Banco a la posicion
     * que corresponda en el array nuevaCuenta, y comprueba que el IBAN no exista ya en otra posicion, y que queden 
     * posiciones vacias.
     * @param alfa
     * @return 
     */    
    public boolean abrirCuenta(CuentaBancaria alfa) {
        CuentaBancaria existe = this.buscarCuenta(alfa.getIBAN());
        
        if (this.cuentasRegistradas == this.nuevaCuenta.length) {
            System.out.println("Ya hay registradas 100 cuentas");
            return false;
        }if (existe != null) {
            System.out.println("Cuenta ya registrada");
            return false;
        }else{
            this.nuevaCuenta[this.cuentasRegistradas] = alfa;
            this.cuentasRegistradas++;
            return true;
        }
    }//fin abrirCuenta

    /**
     * El metodo listadoCuentas recorre el array nuevaCuenta y muestra en consola la informacion que contiene cada posicion.
     */
    public String[] listadoCuentas() {
        String[] listado=new String[this.cuentasRegistradas];//creo un array String que recorre el array nuevaCuenta hasta la ultima posicion registrada en este
        for (int i = 0; i < cuentasRegistradas; i++) {//recorre el array
            listado[i]=this.nuevaCuenta[i].returnInfoString();//Cada vez que el array pasa por una posicion, se copia la info de esta, gracias a la interfaz Imprimible, al array listadoCuentas
        }
        return listado;//al terminar de recorrer el array, devolvera la informacion recogida en el nuevo array.
    }//fin listadoCuentas

    /**
     * El metodo informacionCuenta llama al metodo buscarCuenta y, en caso de coincidir con el IBAN registrado en alguna posicion del array nuevaCuenta, muestra en consola la informacion que contiene.
     */
    public String informacionCuenta(String IBAN) {

        CuentaBancaria alfa = this.buscarCuenta(IBAN);//hace uso de buscarCuenta y almacena su info en alfa
        if (alfa != null){//si coincide el IBAN introducido con uno de los registrados, entra al if que hace uso de la interfaz imprimible
            return alfa.returnInfoString();//al terminar devolvera la informacion recogida en el objeto alfa.
        }
        return null;//si no coincide el IBAN con ninguno registrado en el array nuevaCuenta, devolvera null.
    }//fin informacionCuenta
    
    /**
     * El metodo ingresoCuenta llama al metodo buscarCuenta y, en caso de coincidir con el IBAN registrado en alguna posicion del array nuevaCuenta, actualiza el atributo saldo con la cantidad introducida por el usuario.
     * @param IBAN
     * @param cantidad
     * @return boolean
     */
    public boolean ingresoCuenta(String IBAN, double cantidad) {

        CuentaBancaria alfa = this.buscarCuenta(IBAN);//hace uso de buscarCuenta y almacena su info en alfa.
        if (alfa != null){//si coincide el IBAN introducido con uno de los registrados, entra al if que hace uso de la interfaz imprimible.
            alfa.setSaldo(alfa.getSaldo() + cantidad);//llama al metodo set y establece que la nueva cantidad equivale a la suma de la antigua mas la introducida por el usuario en consola.
            return true;
        }
        return false;//si no encuentra la cuenta
    }//fin ingresoCuenta
    
    /**
     * El metodo retiradaCuenta llama al metodo buscarCuenta y, en caso de coincidir con el IBAN registrado en alguna posicion del array nuevaCuenta, actualiza el atributo saldo con la cantidad introducida por el usuario.
     * @param IBAN
     * @param cantidad
     * @return boolean
     */
    public boolean retiradaCuenta(String IBAN, double cantidad) {

        CuentaBancaria alfa = this.buscarCuenta(IBAN);//hace uso de buscarCuenta y almacena su info en alfa.
        if (alfa != null) {//si coincide el IBAN introducido con uno de los registrados, entra al if. 

            boolean retirada = false;
            
            if (alfa.getSaldo() - cantidad > 0) {//si la cantidad NO hace que el saldo sea menor que 0, se llama al metodo set y establece que la nueva cantidad equivale a la resta de la antigua y la introducida por el usuario en consola.
                retirada = true;
                alfa.setSaldo(alfa.getSaldo() - cantidad);                
            }else {
                retirada = false;
                System.out.println("No se efectuo la retirada. Saldo en cuenta insuficiente.");////si la cantidad hace que el saldo sea menor que 0, se muestra un mensaje indicando el error.
            }
            return retirada;
        }//fin if alfa no null
        return false;
    }//fin retiradaCuenta

    /**
     * El metodo obtenerSaldo llama al metodo buscarCuenta y, en caso de coincidir con el IBAN registrado en alguna posicion del array nuevaCuenta, almacena el dato del atributo saldo para su posterior uso en otros metodos.
     * @param IBAN
     * @return double
     */
    public double obtenerSaldo(String IBAN) {
        CuentaBancaria alfa = this.buscarCuenta(IBAN);
        if (alfa != null) {
            return alfa.getSaldo();
        }
        return -1;
    }//fin obtenerSaldo
    
    /**
     * El metodo buscarCuenta genera un for que recorre el array nuevaCuenta hasta la ultima posicion registrada y, en caso de coincidir con el IBAN con alguno de los registrados, devuelve el objeto de la posicion.
     * @param IBAN
     * @return CuentaBancaria
     */
    private CuentaBancaria buscarCuenta(String IBAN) {
        for (int i = 0; i < this.cuentasRegistradas; i++) {//No recorre todo el array, sino hasta la ultima posicion con informacion.
            if (this.nuevaCuenta[i].getIBAN().equals(IBAN)) {//comprueba si el IBAN introducido es igual al registrado en alguna de la posiciones del array
                return this.nuevaCuenta[i];
            }
        }
        return null;
    }//fin CuentaBancaria
    
}//fin clase Banco   
