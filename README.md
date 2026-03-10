# Sistema de Gestión Bancaria

Este proyecto es un ejercicio académico desarrollado originalmente en marzo de 2023 para el módulo de **Programación**. El objetivo principal fue profundizar en la **utilización avanzada de clases**, herencia, interfaces y polimorfismo en Java.

Actualmente, el proyecto se encuentra en una fase de **refactorización** para mejorar su arquitectura, limpieza de código y añadir nuevas funcionalidades.

---

## Descripción Original
La aplicación permite la gestión de cuentas bancarias en un banco mediante una interfaz de consola. Utiliza un menú interactivo para realizar operaciones sobre un array de cuentas.

### Características implementadas:
* **Jerarquía de clases:** Uso de clases abstractas y herencia (`CuentaBancaria` -> `CuentaAhorro`, `CuentaCorriente`, etc.).
* **Interfaz `Imprimible`:** Implementación de polimorfismo para la visualización de datos.
* **Gestión de errores:** Uso de bloques `try-catch` para validación de datos de entrada.
* **Lógica de negocio:** Métodos para abrir cuentas, buscar por IBAN, realizar ingresos, retiradas y consultas de saldo.

---

## Estructura de Clases
El diseño original se basa en la siguiente jerarquía:
* **Persona:** Datos del titular.
* **CuentaBancaria (Abstracta):** Clase padre que implementa `Imprimible`.
    * **CuentaAhorro:** Incluye tipos de interés.
    * **CuentaCorriente:** Gestión de entidades autorizadas.
        * **CuentaCorrienteEmpresa:** Gestión de descubiertos.
        * **CuentaCorrientePersonal:** Gestión de comisiones de mantenimiento.

---

## Roadmap de Mejoras (Work in Progress)
Para demostrar mi evolución como desarrollador, estoy trabajando en los siguientes puntos:

- [ ] **Reestructuración de carpetas:** Mover los archivos de `src/` a una estructura de paquetes lógica (ej. `com.banco.model`, `com.banco.service`, `com.banco.ui`).
- [ ] **Colecciones Dinámicas:** Sustituir el uso de arrays fijos por `ArrayList` para eliminar las limitaciones de tamaño.
- [ ] **Persistencia de Datos:** Implementar guardado en archivos de texto o base de datos (MySQL).
- [ ] **Java 17+ Features:** Refactorizar clases simples a `records` donde sea posible.
- [ ] **Clean Code:** Renombrar variables y métodos para seguir estándares de nomenclatura más profesionales.

---

## Información del Autor
* **Estudiante:** Ana María Moya Fernández
* **Fecha original:** 19/03/2023
* **Contexto:** Tarea Unidad 7 - Programación.