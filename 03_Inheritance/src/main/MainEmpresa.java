/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;
import model.Empleado;
import model.EmpleadoTiempoCompleto;
import model.EmpleadoPorHoras;

/**
 *
 * @author Jorge
 */
public class MainEmpresa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
       Empleado[] empleados= new Empleado[4];
       
       empleados[0]= new Empleado("Jorge", 1200);
       empleados[1]= new EmpleadoTiempoCompleto("Roberto", 5, 10);
       empleados[2]= new EmpleadoTiempoCompleto("Pedro", 1200, 7);
       empleados[3]= new EmpleadoPorHoras("Roberto",34,9,0);
       
       for(int i=0; i<empleados.length; i++){
           System.out.println(empleados[i].toString());
           System.out.println(empleados[i].calcularSalario());
           
       }
    }
    
}
