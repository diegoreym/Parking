/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;
import entidades.Vehiculo;
import datos.DALVehiculos;
/**
 *Clase que implementa la logica del negocio 
 * de estacionamiento de vehiculos
 * @author Diego Reymundo
 */
public class BLLVehiculos {
    public static boolean registrarVehiculo(String placa, String modelo, String propietario){
        if (placa.trim().length()==6 && modelo.trim().length()>=2 && propietario.trim().length()>=2
                && DALVehiculos.buscarVehiculoPorPlaca(placa)==-1){
        DALVehiculos.registrarVehiculo(new Vehiculo (placa, modelo, propietario));
        return true;
        }
        return false;
    }
    
    public static Vehiculo obtenerVehiculo(int pos){
        if (pos>=0 && pos<DALVehiculos.numVehiculos())
            return DALVehiculos.obtenerVehiculo(pos);
        return null;
    }
    
    public static int buscarVehiculoPorPlaca(String placa){
        if (placa.trim().length()==6)
            return DALVehiculos.buscarVehiculoPorPlaca(placa);
        return Integer.MIN_VALUE;
    }
    
    public static String listarVehiculo(int pos){
    return DALVehiculos.listarVehiculo(pos);
    }
    
    public static void entradaVehiculo(int pos){
        DALVehiculos.entradaVehiculo(pos); 
    }
    
    public static void salidaVehiculo(int pos){
       DALVehiculos.salidaVehiculo(pos);
    }
    
    public static int numVehiculos(){
        return DALVehiculos.numVehiculos();
    }
    
    public static String listarVehiculosActivos(){
        return DALVehiculos.listarVehiculosActivos();
    }
    
}
