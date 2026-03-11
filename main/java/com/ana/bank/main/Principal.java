/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.ana.bank.main;

/**
 * En esta clase se mostrara un menu que permite añadir cuentas a un banco, ver los ya registrados, buscar
 * una cuenta en concreto por IBAN, y cambiar su saldo.
 * @author Ana María Moya Fernández
 */

import com.ana.bank.logic.Banco;
import com.ana.bank.models.*;

import java.util.Arrays;
import java.util.Scanner;

public class Principal {
    /**
     * El metodo muestra el menu del programa y permite al usuario introducir o modificar datos de una cuenta.
     * @param args the command line arguments
     * @exception lanza un mensaje si no se ajusta a la excepcion 
     */
    public static void main(String[] args) {
        
        Scanner reader = new Scanner(System.in);
        int opt, tipoCuenta;
        String nombreTitular, apellidosTitular, DNITitular, IBAN, listaAutorizadas, infoCuenta;
        Persona titular;
        double saldo, tipoInteres, comisionMantenimiento, tipoInteresDescubierto, maxDescubierto, comisionDescubierto, cantidad;
        Banco zeta = new Banco();//creo un nuevo objeto instanciando la clase Banco.
        CuentaBancaria cuenta = null;//el programa comienza sin registros.

        do {//para mostrar siempre el menu salvo que se seleccione la opcion 7

            System.out.println("\nDATOS DE UNA CUENTA BANCARIA.\nEscoge una de las siguiente opciones:");

            System.out.println("1. Abrir una nueva cuenta.\n2. Ver un listado de las cuentas disponibles\n3. Obtener los datos de una cuenta concreta.\n4. Realizar un ingreso en una cuenta.\n5. Retirar efectivo de una cuenta.\n6. Consultar el saldo actual de una cuenta.\n7. Salir de la aplicación.");
            opt = reader.nextInt();

            switch (opt) {
                case 1://Abrir una nueva cuenta
                    try {
                        System.out.println("A continueación se le solicitan los datos del cliente:");

                        System.out.println("Nombre:");
                        nombreTitular = reader.next();

                        System.out.println("Apellidos:");
                        apellidosTitular = reader.next();

                        System.out.println("DNI:");
                        DNITitular = reader.next();

                        titular = new Persona(nombreTitular, apellidosTitular, DNITitular);//se pasan todos los datos recogidos al objeto titular de Persona que había creado previamente.

                        System.out.println("Introduzca el IBAN:");
                        IBAN = reader.next();

                        if (!IBAN.matches("^ES[0-9]{20}$")) {
                            throw new Exception("Formato incorrecto.");
                        }

                        System.out.println("Saldo inicial:");
                        saldo = reader.nextDouble();

                        System.out.println("¿Qué tipo de cuenta desea abrir el cliente?\n1. Cuenta ahorro.\n2. Cuenta corriente personal.\n3. Cuenta corriente empresa.");
                        tipoCuenta = reader.nextInt();

                        switch (tipoCuenta) {//otro switch, en este caso para seleccionar el tipo de cuenta.
                            case 1:
                                System.out.println("El tipo de interes es del:");
                                tipoInteres = reader.nextDouble();
                                
                                cuenta = new CuentaAhorro(tipoInteres, titular, saldo, IBAN);
                                break;
                            case 2:
                                System.out.println("Las entidades autorizadas son:");
                                listaAutorizadas = reader.next();
                                System.out.println("La comisión de mantenimiento es del:");
                                comisionMantenimiento = reader.nextDouble();
                                
                                cuenta = new CuentaCorrientePersonal(comisionMantenimiento, listaAutorizadas, titular, saldo, IBAN);
                                break;
                            case 3:
                                System.out.println("Las entidades autorizadas son:");
                                listaAutorizadas = reader.next();
                                System.out.println("El tipo de interes por descubierto es del:");
                                tipoInteresDescubierto = reader.nextDouble();
                                System.out.println("El máximo por descbuierto es del:");
                                maxDescubierto = reader.nextDouble();
                                System.out.println("La comisión por descubierto");
                                comisionDescubierto = reader.nextDouble();
                                
                                cuenta = new CuentaCorrienteEmpresa(maxDescubierto, tipoInteresDescubierto, comisionDescubierto, listaAutorizadas, titular, saldo, IBAN);
                                break;
                        }//fin switch tipoCuenta

                        if (zeta.abrirCuenta(cuenta)) {
                            System.out.println("Se ha abierto la cuenta con exito");
                        } else {
                            System.out.println("Ha habido un error al abrir la cuenta");
                        }
                    }//fin try
                    catch (Exception e){
                        System.out.println(e);//mostrará en pantalla el mensaje de la excepcion
                    }//englobo todo dentro del try para ahorra codigo y hacerlo mas visual
                    break;

                case 2://Ver un listado de las cuentas disponibles
                    //Listar cuentas.  Mostrará por pantalla un listado de las cuentas del banco, mostrando su información correspondiente.               
                    if(cuenta==null){//si no se ha creado el objeto, mostrara un mensaje por pantalla en lugar de la matricula, pues esta no ha sido registrada
                        System.out.println("No hay ninguna cuenta registrada.");
                    }else{
                        System.out.println("Listado de cuentas registradas: ");
                        String arrayAsString = Arrays.toString(zeta.listadoCuentas());
                        System.out.println(arrayAsString);
                    }
                    break;
                case 3://Obtener los datos de una cuenta concreta
                    //hace uso del metodo informacionCuenta de la clase Banco
                        System.out.println("Introduce el IBAN");
                        IBAN = reader.next();

                        infoCuenta = zeta.informacionCuenta(IBAN);
                        if (infoCuenta != null) {
                            System.out.println(infoCuenta);
                        } else {
                            System.out.println("La cuenta no existe");
                        }

                        break;
                    case 4://Realizar un ingreso en una cuenta
                        //hace uso del metodo ingresoCuenta de la clase Banco
                        System.out.println("Introduce el IBAN");
                        IBAN = reader.next();

                        System.out.println("Introduce una cantidad");
                        cantidad = reader.nextDouble();

                        if (zeta.ingresoCuenta(IBAN, cantidad)) {
                            System.out.println("El ingreso se hizo correctamente");
                        } else {
                            System.out.println("El ingreso no se hizo correctamente");
                        }
                        break;
                    case 5://Retirar efectivo de una cuenta
                        //hace uso del metodo retiradaCuenta de la clase Banco
                        System.out.println("Introduce el IBAN");
                        IBAN = reader.next();

                        System.out.println("Introduce una cantidad");
                        cantidad = reader.nextDouble();

                        if (zeta.retiradaCuenta(IBAN, cantidad)) {
                            System.out.println("La retirada se hizo correctamente");
                        } else {
                            System.out.println("La retirada no se hizo correctamente");
                        }
                        break;
                    case 6://Consultar el saldo actual de una cuenta
                        //hace uso del metodo obtenerSaldo de la clase Banco
                        System.out.println("Introduce el IBAN");
                        IBAN = reader.next();

                        saldo = zeta.obtenerSaldo(IBAN);
                        if (saldo != -1) {
                            System.out.println("El saldo es: " + saldo);
                        } else {
                            System.out.println("La cuenta no existe");
                        }
                        break;
                    
                }//fin del switch
        }//fin del do
        while (opt != 7);// para salir
      

    }//fin del main

}//fin de clase Principal