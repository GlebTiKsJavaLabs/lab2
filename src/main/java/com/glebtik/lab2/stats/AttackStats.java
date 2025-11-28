package com.glebtik.lab2.stats;

import com.glebtik.lab2.domain.ChthonicBeing;

import java.util.stream.Collector;

public final class AttackStats {

    private final long count;
    private final double min;
    private final double max;
    private final double mean;
    private final double standardDeviation;

    public AttackStats(long count, double min, double max, double mean, double standardDeviation) {
        this.count = count;
        this.min = min;
        this.max = max;
        this.mean = mean;
        this.standardDeviation = standardDeviation;
    }

    public long getCount() {
        return count;
    }

    public double getMin() {
        return min;
    }

    public double getMax() {
        return max;
    }

    public double getMean() {
        return mean;
    }

    public double getStandardDeviation() {
        return standardDeviation;
    }

    @Override
    public String toString() {
        return "AttackStats{" + "count=" + count + ", min=" + min + ", max=" + max + ", mean=" + mean + ", standardDeviation=" + standardDeviation + '}';
    }

    public static Collector<ChthonicBeing, ?, AttackStats> attackPowerStats() {
        return Collector.of(StatsAccumulator::new, (acc, being) -> acc.add(being.getAttackPower()), StatsAccumulator::combine, StatsAccumulator::toAttackStats);
    }

    private static final class StatsAccumulator {

        private long count;
        private double sum;
        private double sumOfSquares;
        private double min = Double.POSITIVE_INFINITY;
        private double max = Double.NEGATIVE_INFINITY;

        void add(double value) {
            count++;
            sum += value;
            sumOfSquares += value * value;
            min = Math.min(min, value);
            max = Math.max(max, value);
        }

        StatsAccumulator combine(StatsAccumulator other) {
            StatsAccumulator result = new StatsAccumulator();
            result.count = this.count + other.count;
            result.sum = this.sum + other.sum;
            result.sumOfSquares = this.sumOfSquares + other.sumOfSquares;
            result.min = Math.min(this.min, other.min);
            result.max = Math.max(this.max, other.max);
            return result;
        }

        AttackStats toAttackStats() {
            if (count == 0) {
                return new AttackStats(0, Double.NaN, Double.NaN, Double.NaN, Double.NaN);
            }
            double mean = sum / count;
            double variance = (sumOfSquares / count) - (mean * mean);
            if (variance < 0.0) {
                variance = 0.0; // guard against rounding errors
            }
            double stdDev = Math.sqrt(variance);
            return new AttackStats(count, min, max, mean, stdDev);
        }
    }
}
