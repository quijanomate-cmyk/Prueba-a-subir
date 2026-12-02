/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestion_misiones_escpaciales;

import Clases.AgenciaEspacial;
import Clases.CargadorAgenciasJson;
import Clases.DatosInvalidosException;
import Clases.GestorMisiones;
import Clases.MisionEspacial;
import Clases.MisionNoTripulada;
import Clases.MisionTripulada;
import Clases.TipoDispositivo;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Gestion_Misiones_Escpaciales {

    private static Scanner teclado = new Scanner(System.in);
    
    public static void main(String[] args) {
        try {

        // Cargar agencias desde JSON
        CargadorAgenciasJson cargador =
                new CargadorAgenciasJson();

        List<AgenciaEspacial> agencias =
                cargador.cargar("agencias.json");

        if (agencias.isEmpty()) {
            System.out.println("No hay agencias cargadas.");
            return;
        }

        // Crear gestor de misiones
        GestorMisiones gestor = new GestorMisiones();

        int opcion = -1;

        while (opcion != 0) {

            System.out.println("\n--- SISTEMA DE MISIONES ---");
            System.out.println("1. Agregar misión");
            System.out.println("2. Modificar misión");
            System.out.println("3. Eliminar misión");
            System.out.println("4. Listar misiones");
            System.out.println("0. Salir");

            try {

                opcion = leerInt("Seleccione una opción: ");

                switch (opcion) {

                    case 1:
                        agregarMision(gestor, agencias);
                        break;

                    case 2:
                        modificarMision(gestor, agencias);
                        break;

                    case 3:
                        eliminarMision(gestor);
                        break;

                    case 4:
                        listarMisiones(gestor);
                        break;

                    case 0:
                        System.out.println("Programa finalizado.");
                        break;

                    default:
                        System.out.println("Opción incorrecta.");
                }

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
            }
        }

        } catch (IOException e) {

        System.out.println(
                "No se pudo leer agencias.json: " + e.getMessage());
        }
    }
    
    
    
    
        // AGREGAR
    public static void agregarMision(
            GestorMisiones gestor,
            List<AgenciaEspacial> agencias
    ) throws Exception {

        int id = leerInt("ID de la misión: ");

        System.out.println("Nombre:");
        String nombre = teclado.nextLine();

        System.out.println("Destino:");
        String destino = teclado.nextLine();

        double presupuesto =
                leerDouble("Presupuesto: ");

        int duracion =
                leerInt("Duración en días: ");

        AgenciaEspacial agencia =
                seleccionarAgencia(agencias);

        System.out.println("1. Tripulada");
        System.out.println("2. No tripulada");

        int tipo = leerInt("Tipo de misión: ");

        MisionEspacial mision;

        if (tipo == 1) {

            int astronautas =
                    leerInt("Cantidad de astronautas: ");

            mision = new MisionTripulada(
                    id,
                    nombre,
                    destino,
                    presupuesto,
                    duracion,
                    agencia,
                    astronautas
            );

        } else if (tipo == 2) {

            TipoDispositivo dispositivo =
                    seleccionarDispositivo();

            mision = new MisionNoTripulada(
                    id,
                    nombre,
                    destino,
                    presupuesto,
                    duracion,
                    agencia,
                    dispositivo
            );

        } else {

            System.out.println("Tipo de misión incorrecto.");
            return;
        }

        gestor.agregar(mision);

        System.out.println("Misión agregada correctamente.");
    }
    
    
    

    // MODIFICAR
    public static void modificarMision(
            GestorMisiones gestor,
            List<AgenciaEspacial> agencias
    ) throws Exception {

        int id = leerInt("Ingrese el ID a modificar: ");

        // Buscamos la misión original
        MisionEspacial actual = gestor.buscar(id);

        System.out.println("Misión encontrada:");
        System.out.println(actual);

        System.out.println("Nuevo nombre:");
        String nombre = teclado.nextLine();

        System.out.println("Nuevo destino:");
        String destino = teclado.nextLine();

        double presupuesto =
                leerDouble("Nuevo presupuesto: ");

        int duracion =
                leerInt("Nueva duración: ");

        AgenciaEspacial agencia =
                seleccionarAgencia(agencias);

        MisionEspacial actualizada;

        // Mantenemos el tipo original de misión
        if (actual instanceof MisionTripulada) {

            int astronautas =
                    leerInt("Nueva cantidad de astronautas: ");

            actualizada = new MisionTripulada(
                    id,
                    nombre,
                    destino,
                    presupuesto,
                    duracion,
                    agencia,
                    astronautas
            );

        } else {

            TipoDispositivo dispositivo =
                    seleccionarDispositivo();

            actualizada = new MisionNoTripulada(
                    id,
                    nombre,
                    destino,
                    presupuesto,
                    duracion,
                    agencia,
                    dispositivo
            );
        }

        gestor.modificar(id, actualizada);

        System.out.println("Misión modificada correctamente.");
    }
    
    
    

    // ELIMINAR
    public static void eliminarMision(
            GestorMisiones gestor
    ) throws Exception {

        int id = leerInt("Ingrese el ID a eliminar: ");

        MisionEspacial mision = gestor.buscar(id);

        // Mostrar antes de eliminar
        System.out.println("Misión seleccionada:");
        System.out.println(mision);

        System.out.println("¿Está seguro? (S/N)");

        String respuesta = teclado.nextLine();

        if (respuesta.equalsIgnoreCase("S")) {

            gestor.eliminar(id);

            System.out.println("Misión eliminada.");

        } else {

            System.out.println("Operación cancelada.");
        }
    }
    
    
    

    // LISTAR
    public static void listarMisiones(
            GestorMisiones gestor
    ) {

        List<MisionEspacial> misiones =
                gestor.listar();

        if (misiones.isEmpty()) {
            System.out.println("No hay misiones registradas.");
            return;
        }

        for (MisionEspacial mision : misiones) {

            System.out.println(mision);
        }
    }
    
    
    
    

    // SELECCIONAR AGENCIA
    public static AgenciaEspacial seleccionarAgencia(
            List<AgenciaEspacial> agencias
    ) throws DatosInvalidosException {

        System.out.println("\n--- AGENCIAS DISPONIBLES ---");

        for (AgenciaEspacial agencia : agencias) {

            System.out.println(
                    agencia.getId() + " - " + agencia.getNombre());
        }

        int id = leerInt("Seleccione el ID de la agencia: ");

        for (AgenciaEspacial agencia : agencias) {

            if (agencia.getId() == id) {
                return agencia;
            }
        }

        throw new DatosInvalidosException(
                "La agencia seleccionada no existe");
    }
    
    
    
    

    // SELECCIONAR DISPOSITIVO
    public static TipoDispositivo seleccionarDispositivo()
            throws DatosInvalidosException {

        TipoDispositivo[] dispositivos =
                TipoDispositivo.values();

        for (int i = 0; i < dispositivos.length; i++) {

            System.out.println(
                    (i + 1) + ". " + dispositivos[i]);
        }

        int opcion = leerInt("Seleccione el dispositivo: ");

        if (opcion < 1 || opcion > dispositivos.length) {

            throw new DatosInvalidosException(
                    "Dispositivo incorrecto");
        }

        return dispositivos[opcion - 1];
    }

    
    // LEER ENTEROS
    public static int leerInt(String mensaje) {

        System.out.println(mensaje);

        return Integer.parseInt(teclado.nextLine());
    }
    
    
    // LEER DECIMALES
    public static double leerDouble(String mensaje) {

        System.out.println(mensaje);

        return Double.parseDouble(teclado.nextLine());
    }
        
        
        
        
        
        
    }
    
    
    
    
    
    
    
    

    

