package com.glebtik.lab2.domain;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

public final class ChthonicBeing {

    private final String name;
    private final String species;
    private final LocalDate firstMentionDate;
    private final double attackPower;

    public ChthonicBeing(String name, String species, LocalDate firstMentionDate, double attackPower) {
        this.name = Objects.requireNonNull(name);
        this.species = Objects.requireNonNull(species);
        this.firstMentionDate = Objects.requireNonNull(firstMentionDate);
        this.attackPower = attackPower;
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public LocalDate getFirstMentionDate() {
        return firstMentionDate;
    }

    public double getAttackPower() {
        return attackPower;
    }

    public int getYearsSinceFirstMention(LocalDate today) {
        if (today.isBefore(firstMentionDate)) {
            return 0;
        }
        return Period.between(firstMentionDate, today).getYears();
    }

    @Override
    public String toString() {
        return "ChthonicBeing{" + "name='" + name + '\'' + ", species='" + species + '\'' + ", firstMentionDate=" + firstMentionDate + ", attackPower=" + attackPower + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ChthonicBeing that = (ChthonicBeing) o;
        return Double.compare(that.attackPower, attackPower) == 0 && name.equals(that.name) && species.equals(that.species) && firstMentionDate.equals(that.firstMentionDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, species, firstMentionDate, attackPower);
    }
}
