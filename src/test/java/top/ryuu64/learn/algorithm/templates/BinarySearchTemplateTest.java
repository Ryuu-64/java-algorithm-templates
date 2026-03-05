package top.ryuu64.learn.algorithm.templates;

import org.junit.jupiter.api.Test;
import top.ryuu64.learn.algorithm.tester.DifferentialTester;

import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BinarySearchTemplateTest {
    static class LowerBoundInput {
        int[] nums;
        int target;

        LowerBoundInput(int[] nums, int target) {
            this.nums = nums;
            this.target = target;
        }

        @Override
        public String toString() {
            return "nums=" + Arrays.toString(nums) + ", target=" + target;
        }
    }

    @Test
    void shouldReturnZero_whenArrayIsEmpty() {
        int[] nums = {};
        assertEquals(0, BinarySearchTemplate.lowerBound(nums, 5));
    }

    @Test
    void shouldReturnCorrectIndex_whenTargetExists() {
        int[] nums = {1, 2, 3, 4, 5};

        assertEquals(0, BinarySearchTemplate.lowerBound(nums, 1));
        assertEquals(2, BinarySearchTemplate.lowerBound(nums, 3));
        assertEquals(4, BinarySearchTemplate.lowerBound(nums, 5));
    }

    @Test
    void shouldReturnInsertPosition_whenTargetNotExists() {
        int[] nums = {1, 3, 5, 7};

        assertEquals(1, BinarySearchTemplate.lowerBound(nums, 2));
        assertEquals(2, BinarySearchTemplate.lowerBound(nums, 4));
        assertEquals(4, BinarySearchTemplate.lowerBound(nums, 10));
    }

    @Test
    void shouldReturnFirstIndex_whenArrayContainsDuplicates() {
        int[] nums = {1, 2, 4, 4, 4, 5};

        assertEquals(2, BinarySearchTemplate.lowerBound(nums, 4));
    }

    @Test
    void shouldReturnZero_whenAllElementsGreaterThanTarget() {
        int[] nums = {10, 20, 30};
        assertEquals(0, BinarySearchTemplate.lowerBound(nums, 5));
    }

    @Test
    void shouldReturnArrayLength_whenAllElementsLessThanTarget() {
        int[] nums = {1, 2, 3};
        assertEquals(3, BinarySearchTemplate.lowerBound(nums, 10));
    }

    @Test
    void shouldMatchBruteForceResult_whenRandomInputs() {
        DifferentialTester.run(
                () -> {
                    ThreadLocalRandom random = ThreadLocalRandom.current();
                    int n = random.nextInt(20);
                    int[] nums = new int[n];
                    for (int i = 0; i < n; i++) {
                        nums[i] = random.nextInt(100);
                    }

                    Arrays.sort(nums);
                    int target = random.nextInt(100);
                    return new LowerBoundInput(nums, target);
                },
                input -> bruteForce(input.nums, input.target),
                input -> BinarySearchTemplate.lowerBound(input.nums, input.target),
                10_000
        );
    }

    private int bruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] >= target) {
                return i;
            }
        }
        return nums.length;
    }
}
