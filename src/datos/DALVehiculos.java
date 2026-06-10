/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;
import entidades.Vehiculo;
/**
 *Clase que meneja los datos de la Clase vehiculo
 * @author Diego Reymundo
 */
public class DALVehiculos {
    private static int posicion =-1;
    public static final int TAM = 15;
    private static Vehiculo lista[]=new Vehiculo [TAM];
    
    private static void nuevaLista(){
        Vehiculo temp [] = new Vehiculo [lista.length+TAM];
        for(int i=0;i<=posicion;i++){
            temp [i]=lista[i];
        }
        lista=temp;
    }
    
    private static boolean estaLleno(){
        return (posicion==lista.length - 1);
    }
    
    public static void registrarVehiculo(Vehiculo vehiculo){
        if (estaLleno())
            nuevaLista();
        if (vehiculo!=null)
            lista[++posicion]=vehiculo;
    }
    
    public static Vehiculo obtenerVehiculo(int pos){
        return lista[pos];
    }
    
    public static int buscarVehiculoPorPlaca(String placa){
        for(int i=0;i<=posicion;i++){
            if (lista[i].getPlaca().compareTo(placa)==0)
                return i;
        }
        return -1;
    }
    
    public static String listarVehiculosActivos(){
        String cadena="";
        for(int i=0;i<=posicion;i++){
            if (lista[i].getDentroEstacionamiento())
                cadena+=lista[i].toString();
        }
        return cadena;
    }
    
    public static void entradaVehiculo(int pos){
        boolean estado=true;
        lista[pos].setDentroEstacionamiento(estado);
    }
    
    public static void salidaVehiculo(int pos){
        boolean estado=false;
        lista[pos].setDentroEstacionamiento(estado);
    }
    
    public static int numVehiculos(){
        return (posicion + 1);
    }
    
    public static String listarVehiculo(int pos){
        return lista[pos].toString();
    }
    
}
