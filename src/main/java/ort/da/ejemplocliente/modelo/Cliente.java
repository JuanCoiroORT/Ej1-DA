package ort.da.ejemplocliente.modelo;

import java.util.Date;

public class Cliente {

    private long cedula;
    private String nombre;
    private Date fechaCreacion;
    
    public Cliente(){
    
    }

    public Cliente(long cedula, String nombre){
        this.cedula = cedula;
        this.nombre = nombre;
        this.fechaCreacion = new Date();
    }


    public String getNombre(){
        return nombre;
    }

    public long getCedula(){
        return cedula;
    }

    public Date fechaCreacion(){
        return fechaCreacion;
    }

    public void setNombre(String nombreNuevo){
        this.nombre = nombreNuevo;
    }

    public void setCedula(long cedulaNueva){
        this.cedula = cedulaNueva;
    }
}
