/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author MATEO
 */
public class MisionNoTripulada extends MisionEspacial {
    
     private final TipoDispositivo tipoDispositivo;

    public MisionNoTripulada(
            int idMision,
            String nombre,
            String destino,
            double presupuesto,
            int duracionEstimada,
            AgenciaEspacial agencia,
            TipoDispositivo tipoDispositivo
    ) throws DatosInvalidosException {

        super(idMision, nombre, destino,
                presupuesto, duracionEstimada, agencia);

        if (tipoDispositivo == null) {
            throw new DatosInvalidosException(
                    "Debe seleccionar un dispositivo");
        }

        this.tipoDispositivo = tipoDispositivo;
    }

    public TipoDispositivo getTipoDispositivo() {
        return tipoDispositivo;
    }

    @Override
    public String getDetalleEspecifico() {
        return "Dispositivo: " + tipoDispositivo;
    }
}
