package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BuscarDuplicados {

    public Map<ContactoDTO, List<String>> buscarDuplicados(List<ContactoDTO> contactos) {
        Map<ContactoDTO, List<String>> resultados = new HashMap<>();

        for (int i = 0; i < contactos.size(); i++) {
            ContactoDTO c1 = contactos.get(i);
            for (int j = i + 1; j < contactos.size(); j++) {
                ContactoDTO c2 = contactos.get(j);

                int porcentaje = asignnarPorcentaje(c1, c2);

                //Validacion para que solo guarde datos con parecidos mayor a 50%
                if (porcentaje > 50) {

                    // se valida que el contacto no se encuntre  agregado al mapa
                    if (!resultados.containsKey(c1)) {
                        resultados.put(c1, new ArrayList<String>());
                    }

                    // se obtiene el contacto del mapa y se inicializa el array con el dato coincidente
                    resultados.get(c1).add(c2.getContactID() + "                  |" + porcentaje+"%");


                }
            }
        }

        return resultados;
    }

    // funcion encargada de conparar datos y asignar un porcentaje de parecido
    public int asignnarPorcentaje (ContactoDTO c1, ContactoDTO c2) {
        int porcentaje = 0;

        if (!c1.getName().isEmpty() && !c2.getName().isEmpty()
                && !c1.getName1().isEmpty() && !c2.getName1().isEmpty()
                && c1.getName().equalsIgnoreCase(c2.getName())
                && c1.getName1().equalsIgnoreCase(c2.getName1())) {
            porcentaje += 50;
        }

        if (!c1.getEmail().isEmpty() && !c2.getEmail().isEmpty()
                && c1.getEmail().equalsIgnoreCase(c2.getEmail())) {
            porcentaje += 30;
        }

        if (!c1.getPostalZip().isEmpty() && c1.getPostalZip().equals(c2.getPostalZip())) {
            porcentaje += 10;
        }
        if (!c1.getAddress().isEmpty() && c1.getAddress().equalsIgnoreCase(c2.getAddress())){
            porcentaje +=10;
        }

        return porcentaje;
    }
}