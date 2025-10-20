/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Jorge
 */
public class EmpleadoTiempoCompleto extends Empleado {
    private double horasExtras;

    public EmpleadoTiempoCompleto(String nombre, double horasExtras, double salarioBase) {
        super(nombre, salarioBase);
        this.horasExtras = horasExtras;
    }

    public double getHorasExtras() {
        return horasExtras;
    }

    public void setHorasExtras(double horasExtras) {
        this.horasExtras = horasExtras;
    }

    @Override
    public double calcularSalario() {
        
        double total= horasExtras*5+super.calcularSalario();
        
      
        return total;
        
    }

    @Override
    public String toString() {
        return "EmpleadoTiempoCompleto{Nombre= " +super.getNombre()+", Salario Base= "+super.getSalarioBase()+", horasExtras=" + horasExtras + '}';
    }
    
    
    
    

    
    
}
