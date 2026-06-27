/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author fdura
 */
public class ExcursionCultural extends ServicioTuristico{
    
    private String lugarHistorico;

    public ExcursionCultural(String lugarHistorico, String nombre, int duracionHoras) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }
    
    @Override
    public String toString() {
        return super.toString() +
                " | Lugar Historico: " + lugarHistorico;
    }
    
    @Override
    public String descripcion() {
        return super.getNombre() + " es una excursion cultural de Llanquihue Tour App";
    }
    
}
