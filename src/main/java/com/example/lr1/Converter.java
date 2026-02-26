package com.example.lr1;

public class Converter {

    private static final double GLD_TO_SLV = 80.0;
    private static final double BTC_TO_ETH = 33.0;
    private static final double USD_TO_RUB = 76.6;

    public double convert(double value, String type, boolean reverse) {
        return switch (type) {
            case "GLD_SLV" -> reverse ? value / GLD_TO_SLV : value * GLD_TO_SLV;
            case "BTC_ETH" -> reverse ? value / BTC_TO_ETH : value * BTC_TO_ETH;
            case "USD_RUB" -> reverse ? value / USD_TO_RUB : value * USD_TO_RUB;
            default -> 0;
        };
    }
}