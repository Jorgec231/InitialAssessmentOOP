/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Jorge
 */
public class EmpleadoPorHoras extends Empleado {
    private double horas;
    private double tarifa;

    public EmpleadoPorHoras(String nombre, double horas, double tarifa, double salarioBase) {
        super(nombre, salarioBase);
        this.horas = horas;
        this.tarifa = tarifa;
    }

    @Override
    public double calcularSalario() {
        return horas*tarifa;
    }

    @Override
    public String toString() {
        return "EmpleadoPorHoras{Nombre "+super.getNombre()+ " horas=" + horas + ", tarifa=" + tarifa + '}';
    }
    
    
    
}
