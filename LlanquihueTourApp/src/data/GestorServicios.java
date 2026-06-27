/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

/**
 *
 * @author fdura
 */
public class GestorServicios {
    
    public ServicioTuristico crearExcursionUno() {
        return new ExcursionCultural("Fuerte Niebla", "Historia de Valdivia", 5);
    }
    
    public ServicioTuristico crearExcursionDos() {
        return new ExcursionCultural("Museo Colonial de Castro", "Patrimonio Chilote", 4);
    }
    
    public ServicioTuristico crearPaseoUno() {
        return new PaseoLacustre("Catamaran", "Lago Llanquihue", 3);
    }
    
    public ServicioTuristico crearPaseoDos() {
        return new PaseoLacustre("Lancha a Motor", "Lago Todos los Santos", 5);
    }
    
    public ServicioTuristico crearRutaUno() {
        return new RutaGastronomica(4, "Sabores de Puerto Montt", 6);
    }
    
    public ServicioTuristico crearRutaDos() {
        return new RutaGastronomica(3, "Cocina Chilota", 5);
    }
    
}
