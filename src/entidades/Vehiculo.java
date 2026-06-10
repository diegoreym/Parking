/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *Clase con atributos placa, modelo propietario y dentroEstacionamiento
 * (boolean) con metodos de acceso set y get y el metodo de impresion por
 * defecto toString()
 * @author Diego Reymundo
 */
public class Vehiculo {
    private String placa;
    private String modelo;
    private String propietario;
    private boolean dentroEstacionamiento;

    public Vehiculo(String placa, String modelo, String propietario) {
        this.placa = placa;
        this.modelo = modelo;
        this.propietario = propietario;
        this.dentroEstacionamiento =false;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public boolean getDentroEstacionamiento() {
        return dentroEstacionamiento;
    }

    public void setDentroEstacionamiento(boolean dentroEstacionamiento) {
        this.dentroEstacionamiento = dentroEstacionamiento;
    }

    @Override
    public String toString() {
        return  
                "\n\tPlaca: " + getPlaca() + 
                "\n\tModelo: " + getModelo() + 
                "\n\tPropietario :" + getPropietario() + 
                "\n\tDentro del estacionamiento: : " + getDentroEstacionamiento();
    }
    
    
}
