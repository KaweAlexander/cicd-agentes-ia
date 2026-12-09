package com.kawedev;

public class FreteCalculator {

    private static final double LIMITE_FRETE_GRATIS = 300.0;
    private static final double LIMITE_FRETE_GRATIS_PREMIUM = 250.0;
    private static final double PESO_INCLUSO_KG = 5.0;
    private static final double VALOR_POR_KG_EXCEDENTE = 4.0;
    private static final double DESCONTO_PREMIUM = 0.5;

    public static double calcular(double valorPedido, double pesoKg,
                                   String regiao, boolean clientePremium) {

        if (valorPedido >= LIMITE_FRETE_GRATIS) {
            return 0.0;
        }

        // Nova regra: cliente premium com pedido >= 250 também tem frete isento
        if (clientePremium && valorPedido >= LIMITE_FRETE_GRATIS_PREMIUM) {
            return 0.0;
        }

        double frete = valorBasePorRegiao(regiao);

        if (pesoKg > PESO_INCLUSO_KG) {
            frete += (pesoKg - PESO_INCLUSO_KG) * VALOR_POR_KG_EXCEDENTE;
        }

        if (clientePremium) {
            frete *= DESCONTO_PREMIUM;
        }

        return Math.round(frete * 100) / 100.0;
    }

    private static double valorBasePorRegiao(String regiao) {
        switch (regiao.toLowerCase()) {
            case "norte":
                return 35.0;
            case "nordeste":
                return 30.0;
            default:
                return 20.0;
        }
    }
}
