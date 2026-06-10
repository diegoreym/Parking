/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;
import entidades.Movimiento;
/**
 *Clase que meneja la entrada de datos
 *de la clase Vehiculo
 * @author Diego Reymundo
 */
public class DALMovimiento {
    private static int posicion = -1;
    public static final int TAM = 15;
    private static Movimiento lista [] = new Movimiento [TAM];
    
    private static void nuevaLista(){
        Movimiento temp [] = new Movimiento [lista.length + TAM];
        for (int i=0;i<=posicion;i++){
            temp[i]=lista[i];
        }
        lista=temp;
    }
    
    private static boolean estaLleno(){
        return (posicion == lista.length - 1);
    }
    
    public static void registrarEntrada(Movimiento movimiento){
        if (estaLleno())
            nuevaLista();
        if (movimiento != null){
            movimiento.setEstado("entrada");
            lista[++posicion]=movimiento;
        }
    }
    
    public static float montoPago(float horas, float pagoPorHora){
        return horas*pagoPorHora;
    }
    
    public static void registrarSalida(Movimiento movimiento){
        if (estaLleno())
            nuevaLista();
        if (movimiento !=null){
            movimiento.setEstado("salida");
            lista[++posicion]=movimiento;
        }
    }
    
    public static String listarMovimientoPorPlaca(String placa){
        String cadena = "";
        for(int i=0;i<=posicion;i++){
            if (lista[i].getPlacaVehiculo().compareTo(placa)==0){
                cadena+=lista[i].toString();
            }
        }
        return cadena;
    }
    public static boolean buscarFecha(String fecha){
       for (int i=0;i<=posicion;i++){
            if (lista[i].getFechaHora().compareTo(fecha)==0)
                return true;
        }
    return false;
    }
    
    public static String listarMovimientosPorFecha(String fecha){
        String cadena= "";
        for (int i=0;i<=posicion;i++){
            if (lista[i].getFechaHora().compareTo(fecha)==0)
                cadena += lista[i].toString();
        }
        return cadena;
    }
    
    public static int numMovimientos(){
        return (posicion + 1);
    }
    
    public static Movimiento obtenerMovimiento(int pos){
        return lista[pos];
    }
}
