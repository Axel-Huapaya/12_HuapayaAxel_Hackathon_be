package Agropacayales.valleGrande.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CultivoTest {

    @Test
    public void testCultivoGettersAndSetters() {
        Cultivo cultivo = new Cultivo();
        cultivo.setNombre("Tomato");
        cultivo.setTipoCultivo("Templado");
        cultivo.setFrecuenciaRiegoDias(3);
        cultivo.setTemperaturaIdeal(22.5);

        assertEquals("Tomato", cultivo.getNombre());
        assertEquals("Templado", cultivo.getTipoCultivo());
        assertEquals(3, cultivo.getFrecuenciaRiegoDias());
        assertEquals(22.5, cultivo.getTemperaturaIdeal());
    }
}
