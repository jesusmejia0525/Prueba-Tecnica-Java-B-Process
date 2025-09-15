import org.example.BuscarDuplicados;
import org.example.ContactoDTO;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BuscarDuplicadosTest {
    @Test
    void testSimilarityScore_FullMatch() {
        ContactoDTO contacto1 = new ContactoDTO(1, "Juan", "Perez", "juan@test.com", "12345", "Calle 1");
        ContactoDTO contacto2 = new ContactoDTO(2, "Juan", "Perez", "juan@test.com", "12345", "Calle 1");

        BuscarDuplicados buscar = new BuscarDuplicados();
        int porcentaje = buscar.asignnarPorcentaje(contacto1, contacto2);

        assertEquals(100, porcentaje);
    }

    @Test
    void testSimilarityScore_PartialMatch() {
        ContactoDTO contacto1 = new ContactoDTO(1, "Jesus", "Mejia", "Jesus@test.com", "123", "direccion 2");
        ContactoDTO contacto2 = new ContactoDTO(2, "Jesus", "Mejia", "jes@test.com", "123", "direccion 2");

        BuscarDuplicados df = new BuscarDuplicados();
        int score = df.asignnarPorcentaje(contacto1, contacto2);

        assertTrue(score >= 0.6);
    }

}
