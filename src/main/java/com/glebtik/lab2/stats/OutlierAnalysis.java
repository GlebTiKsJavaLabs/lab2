package com.glebtik.lab2.stats;

import com.glebtik.lab2.domain.ChthonicBeing;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class OutlierAnalysis {

    private OutlierAnalysis() {
    }

    public static Map<String, Long> analyzeAttackPowers(List<ChthonicBeing> beings) {
        List<Double> values = beings.stream().map(ChthonicBeing::getAttackPower).sorted().collect(Collectors.toCollection(ArrayList::new));

        if (values.isEmpty()) {
            return Map.of("data", 0L, "outliers", 0L);
        }

        double q1 = percentile(values, 25.0);
        double q3 = percentile(values, 75.0);
        double iqr = q3 - q1;

        double lowerBound = q1 - 1.5 * iqr;
        double upperBound = q3 + 1.5 * iqr;

        Map<Boolean, Long> partition = values.stream().collect(Collectors.partitioningBy(v -> v < lowerBound || v > upperBound, Collectors.counting()));

        long outliers = partition.getOrDefault(true, 0L);
        long data = partition.getOrDefault(false, 0L);

        return Map.of("data", data, "outliers", outliers);
    }

    private static double percentile(List<Double> sortedValues, double percentile) {
        if (sortedValues.isEmpty()) {
            return Double.NaN;
        }
        if (percentile <= 0) {
            return sortedValues.get(0);
        }
        if (percentile >= 100) {
            return sortedValues.get(sortedValues.size() - 1);
        }
        double index = percentile / 100.0 * (sortedValues.size() - 1);
        int lowerIndex = (int) Math.floor(index);
        int upperIndex = (int) Math.ceil(index);
        double fraction = index - lowerIndex;
        double lowerValue = sortedValues.get(lowerIndex);
        double upperValue = sortedValues.get(upperIndex);
        return lowerValue + (upperValue - lowerValue) * fraction;
    }
}
