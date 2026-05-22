/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea;

/**
 *
 * @author UPN
 */
public class Clientes{

    private int idlcliente ;
    private String apellidos;
    private String nombres;
    private String direccion;
    private int telefono;

    
    
     public Clientes(int idlcliente, String apellidos, String nombres, String direccion, int telefono) {
        this.idlcliente = idlcliente;
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Cliente = " + "ID: " + idlcliente + ", apellidos: " + apellidos + ", nombre: " + nombres + ", direccion : " + direccion + ", telefono :" + telefono + '}';
        
    }
    
 
   
}
