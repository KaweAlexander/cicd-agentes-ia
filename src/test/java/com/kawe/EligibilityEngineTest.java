
package com.kawe;

import com.kawedev.EligibilityEngine;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EligibilityEngineTest {

    @Test
    void deveRetornarNivelSuperiorParaPerfilValidado() {
        int resultado = EligibilityEngine.calcularNivel(
                75, 12, true, false, "app"
        );

        assertEquals(3, resultado);
    }

    @Test
    void deveRetornarNivelSuperiorParaPerfilComHistorico() {
        int resultado = EligibilityEngine.calcularNivel(
                80, 45, true, false, "web"
        );

        assertEquals(3, resultado);
    }

    @Test
    void deveRetornarNivelIntermediarioParaCanalDigital() {
        int resultado = EligibilityEngine.calcularNivel(
                60, 10, false, false, "app"
        );

        assertEquals(2, resultado);
    }

    @Test
    void deveRetornarNivelZeroParaPerfilComPendencia() {
        int resultado = EligibilityEngine.calcularNivel(
                20, 10, false, true, "batch"
        );

        assertEquals(0, resultado);
    }
}
