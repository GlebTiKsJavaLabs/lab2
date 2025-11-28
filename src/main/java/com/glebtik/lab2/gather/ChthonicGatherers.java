package com.glebtik.lab2.gather;

import java.util.function.Predicate;
import java.util.stream.Gatherer;

public final class ChthonicGatherers {

    private ChthonicGatherers() {
    }

    public static <T> Gatherer<T, int[], T> skipFirstNByPredicate(Predicate<? super T> predicate, int n) {
        final int threshold = Math.max(0, n);
        return Gatherer.ofSequential(() -> new int[]{0}, (state, element, downstream) -> {
            if (predicate.test(element) && state[0] < threshold) {
                state[0]++;

            } else {
                downstream.push(element);
            }
            return true;
        });
    }
}
