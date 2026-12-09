package com.kawe;

import com.kawedev.FreteCalculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FreteCalculatorTest {

    @Test
    void deveIsentarFreteParaPedidoAcimaDoLimite() {
        assertEquals(0.0, FreteCalculator.calcular(350, 2, "sul", false), 0.001);
    }

    @Test
    void deveCobrarValorBaseParaPedidoComum() {
        assertEquals(20.0, FreteCalculator.calcular(100, 2, "sul", false), 0.001);
    }

    @Test
    void deveCobrarExcedenteDePeso() {
        assertEquals(47.0, FreteCalculator.calcular(100, 8, "norte", false), 0.001);
    }

    @Test
    void deveAplicarDescontoPremium() {
        assertEquals(15.0, FreteCalculator.calcular(100, 2, "nordeste", true), 0.001);
    }

    @Test
    void deveAplicarDescontoPremiumSobreExcedente() {
        assertEquals(14.0, FreteCalculator.calcular(180, 7, "sudeste", true), 0.001);
    }

    // Nova regra de isenção acordada com a área de negócio (ver chamado #42).
    @Test
    void deveIsentarFreteNoNovoCenarioDeNegocio() {
        assertEquals(0.0, FreteCalculator.calcular(250, 3, "norte", true), 0.001);
    }
}
