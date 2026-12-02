/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author MATEO
 */
public abstract class MisionEspacial implements Identificable {
    
    private final int idMision;
    private final String nombre;
    private final String destino;
    private final double presupuesto;
    private final int duracionEstimada;
    private final AgenciaEspacial agencia;

    public MisionEspacial(
            int idMision,
            String nombre,
            String destino,
            double presupuesto,
            int duracionEstimada,
            AgenciaEspacial agencia
    ) throws DatosInvalidosException {

        if (idMision <= 0) {
            throw new DatosInvalidosException(
                    "El ID debe ser mayor a cero");
        }

        if (nombre == null || nombre.isBlank()) {
            throw new DatosInvalidosException(
                    "El nombre es obligatorio");
        }

        if (destino == null || destino.isBlank()) {
            throw new DatosInvalidosException(
                    "El destino es obligatorio");
        }

        if (presupuesto < 0) {
            throw new DatosInvalidosException(
                    "El presupuesto no puede ser negativo");
        }

        if (duracionEstimada <= 0) {
            throw new DatosInvalidosException(
                    "La duración debe ser mayor a cero");
        }

        if (agencia == null) {
            throw new DatosInvalidosException(
                    "Debe seleccionar una agencia");
        }

        this.idMision = idMision;
        this.nombre = nombre;
        this.destino = destino;
        this.presupuesto = presupuesto;
        this.duracionEstimada = duracionEstimada;
        this.agencia = agencia;
    }

    public int getIdMision() {
        return idMision;
    }

    @Override
    public int getId() {
        return idMision;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDestino() {
        return destino;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public int getDuracionEstimada() {
        return duracionEstimada;
    }

    public AgenciaEspacial getAgencia() {
        return agencia;
    }
    
    // Obliga a las hijas implementar este metodo
    public abstract String getDetalleEspecifico();

    @Override
    public String toString() {
        return "ID: " + idMision
                + " | Nombre: " + nombre
                + " | Destino: " + destino
                + " | Presupuesto: " + presupuesto
                + " | Duración: " + duracionEstimada
                + " | Agencia: " + agencia.getNombre()
                + " | " + getDetalleEspecifico();
    }
    
}
