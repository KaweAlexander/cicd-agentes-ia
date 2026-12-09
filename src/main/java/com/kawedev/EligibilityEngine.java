
package com.kawedev;

public class EligibilityEngine {

    public static int calcularNivel(
            int pontuacao,
            int diasAtivo,
            boolean cadastroValidado,
            boolean possuiPendencia,
            String canalOrigem) {

        if (cadastroValidado && !possuiPendencia
                && pontuacao >= 70 && diasAtivo >= 30) {
            return 3;
        }

        if (pontuacao >= 50 &&
                ("app".equalsIgnoreCase(canalOrigem)
                        || "web".equalsIgnoreCase(canalOrigem))) {
            return 2;
        }

        if (cadastroValidado || !possuiPendencia) {
            return 1;
        }

        return 0;
    }
}
