package com.glebtik.lab2;

import com.glebtik.lab2.domain.ChthonicBeing;
import com.glebtik.lab2.generator.ChthonicBeingGenerator;
import com.glebtik.lab2.gather.ChthonicGatherers;
import com.glebtik.lab2.stats.AttackStats;
import com.glebtik.lab2.stats.OutlierAnalysis;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class App {

    private App() {
    }

    public static void main(String[] args) {
        int skipN = args.length > 0 ? Integer.parseInt(args[0]) : 10;

        int minYears = 50;
        int maxYears = 500;

        LocalDate today = LocalDate.now();

        List<ChthonicBeing> beings = ChthonicBeingGenerator.infiniteStream().gather(ChthonicGatherers.skipFirstNByPredicate(b -> "вампір".equalsIgnoreCase(b.getSpecies()), skipN)).limit(500).toList();

        List<ChthonicBeing> filtered = beings.stream().filter(b -> {
            int years = b.getYearsSinceFirstMention(today);
            return years >= minYears && years <= maxYears;
        }).toList();

        Map<String, List<ChthonicBeing>> groupedBySpecies = filtered.stream().collect(Collectors.groupingBy(ChthonicBeing::getSpecies));

        System.out.println("=== Grouped by species (after filtering by years since first mention) ===");
        groupedBySpecies.forEach((species, list) -> System.out.printf("%s: %d%n", species, list.size()));

        AttackStats stats = filtered.stream().collect(AttackStats.attackPowerStats());

        System.out.println();
        System.out.println("=== Attack power statistics (Field G) ===");
        System.out.println(stats);

        Map<String, Long> outliers = OutlierAnalysis.analyzeAttackPowers(filtered);

        System.out.println();
        System.out.println("=== IQR outlier analysis for attack power (Field G) ===");
        System.out.println(outliers);
    }
}
