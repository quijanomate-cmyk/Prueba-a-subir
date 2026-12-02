/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.Reader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.lang.reflect.Type;
import java.util.List;
import java.util.ArrayList;

public class CargadorAgenciasJson {
    
    public List<AgenciaEspacial> cargar(String ruta)
            throws IOException {

        try (Reader reader = Files.newBufferedReader(
                Path.of(ruta))) {

            Gson gson = new Gson();

            Type tipoLista =
                    new TypeToken<List<AgenciaEspacial>>() {}.getType();

            List<AgenciaEspacial> agencias =
                    gson.fromJson(reader, tipoLista);

            if (agencias == null) {
                return new ArrayList<>();
            }

            return agencias;
        }
    }
    
}
