/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ui;
import model.ServicioTuristico;
import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;
import data.GestorServicios;
/**
 *
 * @author fdura
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        GestorServicios gestor = new GestorServicios();
        
        ServicioTuristico servicio1 = gestor.crearExcursionUno();
        ServicioTuristico servicio2 = gestor.crearExcursionDos();
        ServicioTuristico servicio3 = gestor.crearPaseoUno();
        ServicioTuristico servicio4 = gestor.crearPaseoDos();
        ServicioTuristico servicio5 = gestor.crearRutaUno();
        ServicioTuristico servicio6 = gestor.crearRutaDos();
        
        System.out.println("=== SISTEMA DE SERVICIOS LLANQUIHUE TOUR ===");
        
        System.out.println(servicio1);
        System.out.println();
        
        System.out.println(servicio2);
        System.out.println();
        
        System.out.println(servicio3);
        System.out.println();
        
        System.out.println(servicio4);
        System.out.println();
        
        System.out.println(servicio5);
        System.out.println();
        
        System.out.println(servicio6);
        System.out.println();
        
        
    }
    
}
