/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea;

/**
 *
 * @author UPN
 */
public class Tarea {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Clientes r = new Clientes(1500,"fabri","llara","callao",99606);
        Prestamo a = new Prestamo(1502,50.00,"17-05-2024",r);
        
        
        a.mostrarPrestamo();
    }
    
}
