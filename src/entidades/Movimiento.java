/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *Clase con atributos placaVehiculo, fecha y hora, estado y el monto a pagar
 * por el servicio prestado, ademas con los metodos set y get y el metodo de
 * impresion por defecto
 * @author Diego Reymundo
 */
public class Movimiento {
    private String placaVehiculo;
    private String fechaHora;
    private String estado;
    private float monto;

    public Movimiento(String placaVehiculo, float monto) {
        this.placaVehiculo = placaVehiculo;
        this.monto = monto;
        this.estado="";
        this.fechaHora=generarFechaOperacion();
    }
    private String generarFechaOperacion(){
        LocalDate fecha= LocalDate.now();
        DateTimeFormatter tipoFormato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fecha.format(tipoFormato);
    }
    public String getPlacaVehiculo() {
        return placaVehiculo;
    }

    public void setPlacaVehiculo(String placaVehiculo) {
        this.placaVehiculo = placaVehiculo;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public float getMonto() {
        return monto;
    }

    public void setMonto(float monto) {
        this.monto = monto;
    }
    
    @Override
    public String toString(){
        if (getEstado().compareTo("salida")==0){
        return """
               
               \tVehiculo 
               \tPlaca del vehiculo : """ + getPlacaVehiculo() +
                "\n\tFecha y hora de " + getEstado() + " : " + getFechaHora() +
                "\n\tMonto a pagar : " + getMonto();
        }
        else {
          return
                  """
                  
                  \tVehiculo
                  \n\tPlaca del vehiculo : """ + getPlacaVehiculo() +
            "\n\tFecha y hora de " + getEstado() + " : " + getFechaHora();
        }
    }
}
