package com.connor.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ContainsDuplicateTest {

    @Test
    public void containsDuplicate() {
        int[] nums = {1,2,3,1};
        ContainsDuplicate containsDuplicate = new ContainsDuplicate();
        assertTrue(containsDuplicate.containsDuplicate(nums));
    }

    @Test
    public void doesNotContainDuplicate() {
        int[] nums = {1,2,3};
        ContainsDuplicate containsDuplicate = new ContainsDuplicate();
        assertFalse(containsDuplicate.containsDuplicate(nums));
    }
}
