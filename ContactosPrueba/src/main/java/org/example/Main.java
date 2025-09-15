package org.example;

import java.util.List;
import java.util.Map;


public class Main {
    public static void main(String[] args) throws Exception {
        // variable donde se establece la ubicacion del archivo a leer.
        String ruta = "C:/Users/churc/Downloads/PruebaTécnica_Java/Code Assessment - Find Duplicates Input.xlsx";

        //Creacion de lista para almacenar los datos obtenidos del excel.
        List<ContactoDTO> contactos = Excel.leerExcel(ruta);


        BuscarDuplicados buscar = new BuscarDuplicados();
        Map<ContactoDTO, List<String>> duplicados = buscar.buscarDuplicados(contactos);

        System.out.println("=== Posibles duplicados ===");

        System.out.println("ContactoID origen | ContactoID Coincidencia | Precision");

        //Se recorre mapa de contactos con semejanza
        for (Map.Entry<ContactoDTO, List<String>> mapa : duplicados.entrySet()) {
            ContactoDTO contacto = mapa.getKey();
            List<String> semejanzas = mapa.getValue();

            System.out.print(contacto.getContactID());
            //Recorrido de arreglo creado para guardar los datos suplicados por contacto
            for (String semejanza : semejanzas) {

                System.out.println("               |    " + semejanza);

            }
        }
    }
}
