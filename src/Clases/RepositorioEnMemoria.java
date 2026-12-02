/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.util.ArrayList;
import java.util.List;
public class RepositorioEnMemoria<T extends Identificable> implements Repositorio<T>{
    
     private List<T> elementos = new ArrayList<>();

    @Override
    public void agregar(T elemento)
            throws ElementoDuplicadoException,
                   DatosInvalidosException {

        if (elemento == null) {
            throw new DatosInvalidosException(
                    "El elemento no puede ser nulo");
        }

        for (T actual : elementos) {

            if (actual.getId() == elemento.getId()) {
                throw new ElementoDuplicadoException(
                        "Ya existe un elemento con ese ID");
            }
        }

        elementos.add(elemento);
    }

    @Override
    public void modificar(int id, T elemento)
            throws ElementoNoEncontradoException,
                   DatosInvalidosException {

        if (elemento == null) {
            throw new DatosInvalidosException(
                    "El elemento no puede ser nulo");
        }

        int posicion = buscarPosicion(id);

        if (posicion == -1) {
            throw new ElementoNoEncontradoException(
                    "No existe un elemento con ese ID");
        }

        if (elemento.getId() != id) {
            throw new DatosInvalidosException(
                    "No se puede modificar el ID");
        }

        elementos.set(posicion, elemento);
    }

    @Override
    public void eliminar(int id)
            throws ElementoNoEncontradoException {

        int posicion = buscarPosicion(id);

        if (posicion == -1) {
            throw new ElementoNoEncontradoException(
                    "No existe un elemento con ese ID");
        }

        elementos.remove(posicion);
    }

    @Override
    public T buscarPorId(int id)
            throws ElementoNoEncontradoException {

        int posicion = buscarPosicion(id);

        if (posicion == -1) {
            throw new ElementoNoEncontradoException(
                    "No existe un elemento con ese ID");
        }

        return elementos.get(posicion);
    }

    @Override
    public List<T> listar() {
        return new ArrayList<>(elementos);
    }

    private int buscarPosicion(int id) {

        for (int i = 0; i < elementos.size(); i++) {

            if (elementos.get(i).getId() == id) {
                return i;
            }
        }

        return -1;
    }
    
}
