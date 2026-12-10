import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraPropinaTest {

    @Test
    void cuentaConPropina() {
        int propina = CalculadoraPropina.calcularPropina(100000, 10);
        assertEquals(10000, propina);
    }

    @Test
    void totalDeLaCuentaConPropina() {
        int total = CalculadoraPropina.calcularTotal(100000, 10000);
        assertEquals(110000, total);
    }

    @Test
    void divisionExactaEntrePersonas() {
        int totalEntrePersonas = CalculadoraPropina.calcularPorPersona(110000, 4);
        assertEquals(27500, totalEntrePersonas);
    }

    @Test
    void divisionConRedondeoHaciaArriba() {
        int totalEntrePersonas = CalculadoraPropina.calcularPorPersona(110000, 3);
        assertEquals(36700, totalEntrePersonas);
    }

    @Test
    void redondeaHaciaArribaAunqueElDecimalSeaBajo() {
        int totalEntrePersonas = CalculadoraPropina.calcularPorPersona(100000, 3);
        assertEquals(33400, totalEntrePersonas);
    }

    @Test
    void lanzarErrorSiNoHayPersonas() {
        assertThrows(IllegalArgumentException.class, () -> CalculadoraPropina.calcularPorPersona(11000, 0));
    }
}