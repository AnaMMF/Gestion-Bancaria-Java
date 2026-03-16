/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ana.bank.logic;

import com.ana.bank.models.BankAccount;

/**
 * Esta clase almacena las cuentas registradas en un array. Contiene metodos para buscar en las posiciones 
 * del array una concreta, insertar datos en posiciones, modificarlas y mostrar la informacion que contienen.
 * @author Ana María Moya Fernández
 */
public class Bank {
    private BankAccount[] accounts;
    private int registeredAccounts =0;

    /**
    *Metodo constructor que inicializa el array BankAccount
    */
    public Bank() {
        this.accounts = new BankAccount[99];//el array tiene 100 posiciones porque comienza en cero
        this.registeredAccounts = 0;//para asignar posicion a la accerder del array y saber cuantos hay registrados
    }

    /**
     * El metodo newAccount permite pasar la informacion que se almacena en la clase Bank a la posicion
     * que corresponda en el array accounts, y comprueba que el IBAN no exista ya en otra posicion, y que queden
     * posiciones vacias.
     * @param account
     * @return 
     */    
    public boolean newAccount(BankAccount account) {
        BankAccount existingAccount = this.findAccount(account.getIBAN());
        
        if (this.registeredAccounts == this.accounts.length) {
            System.out.println("Ya hay registradas 100 cuentas");
            return false;
        }if (existingAccount != null) {
            System.out.println("Cuenta ya registrada");
            return false;
        }else{
            this.accounts[this.registeredAccounts] = account;
            this.registeredAccounts++;
            return true;
        }
    }

    /**
     * El metodo listAccounts recorre el array accounts y muestra en consola la informacion que contiene cada posicion.
     */
    public String[] listAccounts() {
        String[] listAccounts=new String[this.registeredAccounts];//creo un array String que recorre el array newAccount hasta la ultima posicion registrada en este
        for (int i = 0; i < registeredAccounts; i++) {//recorre el array
            listAccounts[i]=this.accounts[i].returnInfoString();//Cada vez que el array pasa por una posicion, se copia la info de esta, gracias a la interfaz Imprimible, al array listadoCuentas
        }
        return listAccounts;//al terminar de recorrer el array, devolvera la informacion recogida en el nuevo array.
    }

    /**
     * El metodo informacionCuenta llama al metodo findAccount y, en caso de coincidir con el IBAN registrado en alguna posicion del array accounts, muestra en consola la informacion que contiene.
     */
    public String showAccount(String IBAN) {

        BankAccount account = this.findAccount(IBAN);//hace uso de findAccount y almacena su info en account
        if (account != null){//si coincide el IBAN introducido con uno de los registrados, entra al if que hace uso de la interfaz imprimible
            return account.returnInfoString();//al terminar devolvera la informacion recogida en el objeto account.
        }
        return null;//si no coincide el IBAN con ninguno registrado en el array accounts, devolvera null.
    }
    
    /**
     * El metodo deposit llama al metodo findAccount y, en caso de coincidir con el IBAN registrado en alguna posicion del array accounts, actualiza el atributo saldo con la amount introducida por el usuario.
     * @param IBAN
     * @param amount
     * @return boolean
     */
    public boolean deposit(String IBAN, double amount) {

        BankAccount account = this.findAccount(IBAN);//hace uso de findAccount y almacena su info en account.
        if (account != null){//si coincide el IBAN introducido con uno de los registrados, entra al if que hace uso de la interfaz imprimible.
            account.setBalance(account.getBalance() + amount);//llama al metodo set y establece que la nueva amount equivale a la suma de la antigua mas la introducida por el usuario en consola.
            return true;
        }
        return false;//si no encuentra la cuenta
    }
    
    /**
     * El metodo withdraw llama al metodo findAccount y, en caso de coincidir con el IBAN registrado en alguna
     * posicion del array findAccount, actualiza el atributo saldo con la cantidad introducida por el usuario.
     * @param IBAN
     * @param amount
     * @return boolean
     */
    public boolean withdraw(String IBAN, double amount) {

        BankAccount account = this.findAccount(IBAN);//hace uso de findAccount y almacena su info en account.
        if (account != null) {//si coincide el IBAN introducido con uno de los registrados, entra al if.

            boolean withdraw = false;
            
            if (account.getBalance() - amount > 0) {//si la amount NO hace que el saldo sea menor que 0, se llama al metodo set y establece que la nueva amount equivale a la resta de la antigua y la introducida por el usuario en consola.
                withdraw = true;
                account.setBalance(account.getBalance() - amount);
            }else {
                withdraw = false;
                System.out.println("No se efectuo la retirada. Saldo en cuenta insuficiente.");//si la cantidad hace que
                // el saldo sea menor que 0, se muestra un mensaje indicando el error.
            }
            return withdraw;
        }
        return false;
    }

    /**
     * El metodo showBalance llama al metodo findAccount y, en caso de coincidir con el IBAN registrado en alguna posicion del array accounts, almacena el dato del atributo saldo para su posterior uso en otros metodos.
     * @param IBAN
     * @return double
     */
    public double showBalance(String IBAN) {
        BankAccount account = this.findAccount(IBAN);
        if (account != null) {
            return account.getBalance();
        }
        return -1;
    }
    
    /**
     * El metodo findAccount genera un for que recorre el array accounts hasta la ultima posicion registrada y, en caso de coincidir con el IBAN con alguno de los registrados, devuelve el objeto de la posicion.
     * @param IBAN
     * @return BankAccount
     */
    private BankAccount findAccount(String IBAN) {
        for (int i = 0; i < this.registeredAccounts; i++) {//No recorre todo el array, sino hasta la ultima posicion con informacion.
            if (this.accounts[i].getIBAN().equals(IBAN)) {//comprueba si el IBAN introducido es igual al registrado en alguna de la posiciones del array
                return this.accounts[i];
            }
        }
        return null;
    }
    
}
