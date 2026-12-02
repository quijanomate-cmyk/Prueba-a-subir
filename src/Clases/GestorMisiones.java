/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.util.List;
public class GestorMisiones {
    
     private Repositorio<MisionEspacial> repositorio;

    public GestorMisiones() {
        this.repositorio =
                new RepositorioEnMemoria<>();
    }

    public void agregar(MisionEspacial mision)
            throws ElementoDuplicadoException,
                   DatosInvalidosException {

        repositorio.agregar(mision);
    }

    public void modificar(int id, MisionEspacial mision)
            throws ElementoNoEncontradoException,
                   DatosInvalidosException {

        repositorio.modificar(id, mision);
    }

    public void eliminar(int id)
            throws ElementoNoEncontradoException {

        repositorio.eliminar(id);
    }

    public MisionEspacial buscar(int id)
            throws ElementoNoEncontradoException {

        return repositorio.buscarPorId(id);
    }

    public List<MisionEspacial> listar() {

        return repositorio.listar();
    }
    
}
