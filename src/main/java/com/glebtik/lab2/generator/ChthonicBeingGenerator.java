package com.glebtik.lab2.generator;

import com.glebtik.lab2.domain.ChthonicBeing;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

public final class ChthonicBeingGenerator {

    private static final List<String> NAMES = List.of("Ghoul", "Mara", "Chugaister", "House Spirit", "Rusalka", "Leshy", "Witch", "Imp", "Demon", "Shadow", "Lady Midday", "Upyr", "Incubus");
    private static final List<String> SPECIES = List.of("vampire", "werewolf", "demon", "undead", "ghost", "chaos entity", "shadow");

    private ChthonicBeingGenerator() {
    }

    public static Stream<ChthonicBeing> infiniteStream() {
        Random random = ThreadLocalRandom.current();
        return Stream.generate(() -> randomBeing(random));
    }

    public static ChthonicBeing randomBeing(Random random) {
        String species = SPECIES.get(random.nextInt(SPECIES.size()));
        String name = NAMES.get(random.nextInt(NAMES.size())) + " #" + (1 + random.nextInt(999));

        LocalDate firstMention = randomFirstMentionDate(random);
        double attackPower = 10.0 + random.nextDouble() * 190.0;

        return new ChthonicBeing(name, species, firstMention, attackPower);
    }

    private static LocalDate randomFirstMentionDate(Random random) {
        int startYear = 1500;
        int endYear = 2020;
        int year = startYear + random.nextInt(endYear - startYear + 1);
        int month = 1 + random.nextInt(12);
        int day = 1 + random.nextInt(28);
        return LocalDate.of(year, month, day);
    }
}
