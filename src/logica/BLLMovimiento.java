/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;
import datos.DALMovimiento;
import entidades.Movimiento;
/**
 *Clase que maneja la logica de los movimientos
 * en el negocio del parqueadero de automoviles
 * @author Diego Reymundo
 */
public class BLLMovimiento {
    public static void registrarEntrada(String placaVehiculo){
        DALMovimiento.registrarEntrada(new Movimiento(placaVehiculo,0.0f));
    }
    
    public static Movimiento obtenerMovimiento(int pos){
        return DALMovimiento.obtenerMovimiento(pos);
    }
    
    public static boolean registrarSalida (String placaVehiculo, float horas, float pagoPorHora){
        if (DALMovimiento.montoPago(horas, pagoPorHora)>0){
            DALMovimiento.registrarSalida(new Movimiento(placaVehiculo,DALMovimiento.montoPago(horas, pagoPorHora)));
            return true;
        }
        return false;
    }
    
    public static String listarMovimientoPorPlaca(String placa){
        return DALMovimiento.listarMovimientoPorPlaca(placa);
    }
    
    public static int listarMovimientoPorFecha(String fecha){
        if (fecha.trim().length()==10 && DALMovimiento.buscarFecha(fecha)){
            System.out.println(DALMovimiento.listarMovimientosPorFecha(fecha));
            return 1; // fecha en el formato requerido y la fecha esta registrada
        }
        if (fecha.trim().length()!=10)
            return 2; // fecha en formato no requerido
        if (fecha.trim().length()==8 && !DALMovimiento.buscarFecha(fecha))
            return 3; // fecha en formato requerido pero fecha no encontrada
        return 0;
    }
    
    public static int numMovimientos(){
    return DALMovimiento.numMovimientos();
}
}
