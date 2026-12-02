/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author MATEO
 */
public class MisionTripulada extends MisionEspacial {
    
    private final int cantidadAstronautas;

    public MisionTripulada(
            int idMision,
            String nombre,
            String destino,
            double presupuesto,
            int duracionEstimada,
            AgenciaEspacial agencia,
            int cantidadAstronautas
    ) throws DatosInvalidosException {

        super(idMision, nombre, destino,
                presupuesto, duracionEstimada, agencia);

        if (cantidadAstronautas <= 0) {
            throw new DatosInvalidosException(
                    "Debe existir al menos un astronauta");
        }

        this.cantidadAstronautas = cantidadAstronautas;
    }

    public int getCantidadAstronautas() {
        return cantidadAstronautas;
    }

    @Override
    public String getDetalleEspecifico() {
        return "Cantidad de astronautas: "
                + cantidadAstronautas;
    }
}
