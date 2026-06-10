/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion;
import java.util.Scanner;
import logica.BLLMovimiento;
import logica.BLLVehiculos;

/**
 *Clase que meneja el menu principal que permite la interaccion
 * con el usuario y le brinda una experiencia amigable
 * @author Diego Reymundo
 */
public class pruebaNegocio {
    private static Scanner sc = new Scanner (System.in);
    
    public static int menu(){
        int opcion;
        do{
            System.out.println("\n\t==MENU DE OPERACIONES DEL SERVICIO DE PARQUEO DE AUTOMOVILES==");
            System.out.println("\n\t1. Registrar un vehiculo");
            System.out.println("\n\t2. Registrar la entrada de un vehiculo");
            System.out.println("\n\t3. Registrar la salida de un vehiculo");
            System.out.println("\n\t4. Buscar un vehiculo por la placa y listar sus datos y el historial");
            System.out.println("\n\t5. Listar vehiculos que esten dentro del parqueadero ");
            System.out.println("\n\t6. Listar movimientos dada una fecha ingresada");
            System.out.println("\n\t7. Salir");
            System.out.print("\n\t\tDigite una opcion : ");
            opcion = sc.nextInt();
            if (opcion <0 || opcion >7)
                System.out.println("\n\tDigito no valido, intentelo de nuevo");
        }while (opcion<0 || opcion>7);
        sc.nextLine();
        return opcion;
    }
    
    public static void main (String [] args){
        int pos,opcion;
        String placa, modelo, propietario, fecha;
        float horas, pagoPorHora;
        do{
            opcion = menu();
            switch (opcion){
                case 1:
                    System.out.println("\n\t==REGISTRO DE VEHICULO==");
                    System.out.print("\n\tDigite la placa : ");
                    placa = sc.nextLine();
                    System.out.print("\n\tDigite el modelo del vehiculo : ");
                    modelo = sc.nextLine();
                    System.out.print("\n\tDigite el nombre del propietario : ");
                    propietario = sc.nextLine();
                    if (BLLVehiculos.registrarVehiculo(placa, modelo, propietario))
                        System.out.println("\n\tVehiculo Registrado exitosamente");
                    else
                        System.out.println("\n\tDatos ingresados incorrectos, asegurese de que la placa no haya sido registrada previamente");
                    break;
                case 2:
                    if (BLLVehiculos.numVehiculos()>0){
                        System.out.println("\n\t==ENTRADA DE VEHICULO==");
                        System.out.print("\n\tDigite la placa de su vehiculo : ");
                        placa = sc.nextLine();
                        pos = BLLVehiculos.buscarVehiculoPorPlaca(placa);
                        if (pos != Integer.MIN_VALUE){
                            if (pos!=-1){
                                if (BLLVehiculos.obtenerVehiculo(pos).getDentroEstacionamiento()){
                                    System.out.println("\n\tEl vehículo ya está dentro del estacionamiento");
                                }
                                else{
                                BLLMovimiento.registrarEntrada(placa);
                                BLLVehiculos.entradaVehiculo(pos);
                                System.out.println("\n\tVehiculo estacionado correctamente el dia " + BLLMovimiento.obtenerMovimiento(BLLMovimiento.numMovimientos()-1).getFechaHora() );
                            }
                            }
                            else
                                System.out.println("\n\tPlaca no encontrada, intentelo de nuevo");
                        }
                        else
                            System.out.println("\n\tLa placa debe tener 6 caracteres");
                    }
                    else
                        System.out.println("\n\tNo hay vehiculos registrados, por favor primero registre uno");
                    break;
                    
                case 3:
                    if (BLLMovimiento.numMovimientos()>0){
                        System.out.println("\n\t==SALIDA DE VEHICULO");
                        System.out.print("\n\tDigite la placa de su vehiculo");
                        placa = sc.nextLine();
                        pos = BLLVehiculos.buscarVehiculoPorPlaca(placa);
                        if (pos!=Integer.MIN_VALUE){
                            if (pos!=-1){
                                if (!BLLVehiculos.obtenerVehiculo(pos).getDentroEstacionamiento()){
                                    System.out.println("\n\t El vehículo no está dentro del estacionamiento");
                                }
                                else{
                                System.out.print("\n\tDigite la cantidad de horas que estuvo el vehiculo : ");
                                horas = sc.nextFloat();
                                System.out.print("\n\tDigite el precio de la hora : ");
                                pagoPorHora=sc.nextFloat();
                                
                                if (BLLMovimiento.registrarSalida(placa, horas, pagoPorHora)){
                                    BLLVehiculos.salidaVehiculo(pos);
                                    System.out.println("\n\tSalida del vehiculo exitoso el dia : " + BLLMovimiento.obtenerMovimiento(BLLMovimiento.numMovimientos()-1).getFechaHora());
                                }
                                else
                                    System.out.println("\n\tLa cantidad de horas y pago por hora deben ser positivas, intentelo de nuevo");
                            }
                            }
                            else
                                System.out.println("\n\tPlaca no encontrada, intenlo de nuevo");
                        }
                        else
                            System.out.println("\n\tLa placa debe tener 6 caracteres");
                    }
                    else
                        System.out.println("\n\tPrimero debe estacionar un vehiculo para poder retirarlo, intentelo de nuevo");
                break;
                
                case 4:
                    if (BLLMovimiento.numMovimientos()>0 && BLLVehiculos.numVehiculos()>0){
                        System.out.println("\n\t==LISTADO DE LOS DATOS Y EL HISTORIAL DE UN VEHICULO DADO LA PLACA");
                        System.out.print("\n\tDigite la placa de su vehiculo");
                        placa = sc.nextLine();
                        pos = BLLVehiculos.buscarVehiculoPorPlaca(placa);
                        if (pos!=Integer.MIN_VALUE){
                            if (pos!=-1){
                                System.out.println(BLLVehiculos.listarVehiculo(pos));
                                System.out.println(BLLMovimiento.listarMovimientoPorPlaca(placa));
                                System.out.println("\n\tEl listado de datos ha sido exitoso");
                            }
                            else
                                System.out.println("\n\tPlaca no encontrada, intenlo de nuevo");
                        }
                        else
                            System.out.println("\n\tLa placa debe tener 6 caracteres");
                    }
                    else
                        System.out.println("\n\tPrimero debe estacionar un vehiculo para poder listarlo");
                    break;
                    
                case 5:
                    if (BLLVehiculos.numVehiculos()>0){
                        System.out.println("\n\t==LISTADO DE VEHICULOS ACITVOS==");
                        System.out.println(BLLVehiculos.listarVehiculosActivos());
                    }
                    else
                        System.out.println("\n\tDebe estacionar un vehiculo para poder listarlos");
                    break;
                
                case 6:
                    if (BLLMovimiento.numMovimientos()>0){
                        System.out.println("\n\t==LISTAR MOVIMIENTOS DADA UNA FECHA==");
                        System.out.print("\n\tIngrese una fecha (dd/mm/yyyy) : ");
                        fecha = sc.nextLine();
                        pos = BLLMovimiento.listarMovimientoPorFecha(fecha);
                        if (pos == 1 )
                            System.out.println("\n\tListado generado correctamente");
                        if (pos == 2 )
                            System.out.println("\n\t La fecha debe de ser en el formato de (dd/mm/yyyy)");
                        if (pos == 3 )
                            System.out.println("\n\t Fecha no encontrada");
                    }
                    else
                        System.out.println("\n\tNo hay movimimientos registrados anteriormente");
                    break;
                case 7:
                    System.out.println("\n\tMenu cerrado exitosamente");
                    break;
            }    
        }while (opcion!=7);
    }
}
