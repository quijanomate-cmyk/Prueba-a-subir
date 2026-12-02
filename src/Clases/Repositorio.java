/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.util.List;
public interface Repositorio<T extends Identificable>  {
    
    void agregar(T elemento)
            throws ElementoDuplicadoException,
                   DatosInvalidosException;

    void modificar(int id, T elemento)
            throws ElementoNoEncontradoException,
                   DatosInvalidosException;

    void eliminar(int id)
            throws ElementoNoEncontradoException;

    T buscarPorId(int id)
            throws ElementoNoEncontradoException;

    List<T> listar();
    
}
