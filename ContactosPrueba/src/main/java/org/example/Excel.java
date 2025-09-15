package org.example;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class Excel {
    // Funcion encargada de leer y guardar los datos del excel
     public static List<ContactoDTO> leerExcel(String ruta) throws Exception {
        List<ContactoDTO> contactos = new ArrayList<>();
        FileInputStream file = new FileInputStream(ruta);
        Workbook workbook = new XSSFWorkbook(file);
        Sheet hoja = workbook.getSheetAt(0);

        for (Row row : hoja) {
            if (row.getRowNum() == 0) continue;

            int id = (int) row.getCell(0).getNumericCellValue();
            String name = row.getCell(1).getStringCellValue();
            String lastName = row.getCell(2).getStringCellValue();
            String email = row.getCell(3).getStringCellValue();
            String postalZip = String.valueOf( row.getCell(4).getNumericCellValue());
            String address = row.getCell(5).getStringCellValue();

            contactos.add(new ContactoDTO(id, name, lastName, email, postalZip, address));
        }
        workbook.close();
        return contactos;
    }
}
