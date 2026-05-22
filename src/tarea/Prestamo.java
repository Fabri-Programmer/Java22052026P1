/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea;

/**
 *
 * @author UPN
 */
public class Prestamo{

    public Prestamo(int idprestamo, double prestamo, String fecha, Clientes cliente) {
        this.idprestamo = idprestamo;
        this.prestamo = prestamo;
        this.fecha = fecha;
        this.cliente = cliente;
    }


    private int idprestamo;
    private double prestamo;
    private String fecha;
    //asignar
    private Clientes cliente; 
    
    
    public void mostrarPrestamo()
    {
    System.out.println("Detalle de prestamo");
        System.out.println("->->->->->-> ->->->->->-> ");
         System.out.println(""+cliente);
         System.out.println("->->->->->-> ->->->->->-> ");
    System.out.println("IdPrestamo -> "+idprestamo);
    System.out.println("Prestamo -> "+prestamo);
    System.out.println("Fecha -> "+fecha);
   
    System.out.println("->->->->->-> ->->->->->-> ");
    
    
    
    }

   

    
    
    
    
}
