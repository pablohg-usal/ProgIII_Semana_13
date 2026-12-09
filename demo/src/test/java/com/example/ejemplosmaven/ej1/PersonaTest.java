package com.example.ejemplosmaven.ej1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class PersonaTest {
    @Test
    void testFromString() {
        String cadena = "Benjamin,Netanyahu,67,67.67";
        Persona p = Persona.fromString(cadena);

        assertNotNull(p);
        assertEquals(67, p.getEdad());
        assertEquals(67.0, p.getPeso());
    }

    @Test
    void fromString_ShouldThrowException_WhenInputIsNull(){
        String cadena = "";
        assertThrows(IllegalArgumentException.class, ()->Persona.fromString(cadena));
    }
}
