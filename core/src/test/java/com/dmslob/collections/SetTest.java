package com.dmslob.collections;

import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@Slf4j
public class SetTest {

    @Test
    public void should_make_sub_set_from_set() {
        // given
        var chars = new HashSet<String>();
        chars.add("a");
        chars.add("b");
        chars.add("c");
        var expectedSubSet = Set.of("b", "c");
        // when
        var subSet = chars.stream()
                .skip(1)
                .limit(2)
                .collect(Collectors.toSet());
        // then
        assertEquals(subSet, expectedSubSet);
    }

    @Test
    public void should_merge_two_sets() {
        // given
        Set<String> names = new HashSet<>();
        names.add("Anna");
        names.add("Teddy");
        Set<String> newNames = new HashSet<>();
        newNames.add("Anna");
        newNames.add("Billy");
        var expectedSet = Set.of("Anna", "Billy", "Teddy");
        // when
        boolean modified = names.addAll(newNames);
        // then
        assertTrue(modified);
        assertEquals(names, expectedSet);
    }

    @Test
    public void should_test_set_behavior() {
        // given
        var values = List.of(
                new BigDecimal("1.0"),
                new BigDecimal("1.00"));
        var numbersSet = new HashSet<>(values);
        // TreeSet uses compareTo for ordering and equality,
        // while HashSet uses equals and hashCode.
        // Since BigDecimal's compareTo considers 1.0 and 1.00 as equal,
        // the TreeSet will treat them as the same element,
        // while the HashSet will treat them as distinct elements because their equals method considers scale.
        var numbersTreeSet = new TreeSet<>(values);
        // when && then
        assertEquals(2, numbersSet.size());
        assertEquals(1, numbersTreeSet.size());
    }
}
