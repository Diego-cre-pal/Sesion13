package demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

/**
 * <p>PersonaTest class.</p>
 *
 * @author dcrep
 * @version $Id: $Id
 * @since 1.0
 */
public class PersonaTest {
    @Test
    void testFromString() {
        String cadena = "Juan,30";
        Persona persona = Persona.fromString(cadena);
        assertNotNull(persona);
        assertEquals("Juan", persona.getNombre());
        assertEquals(30, persona.getEdad());
    }
}
