package io.github.sanjeet215.leetcode.array;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class BestTimeToBuyAndSellStockTest {

    private final BestTimeToBuyAndSellStock solution = new BestTimeToBuyAndSellStock();

    static Stream<Arguments> cases() {
        return Stream.of(
                // LeetCode examples
                Arguments.of(new int[]{7, 1, 5, 3, 6, 4}, 5),
                Arguments.of(new int[]{7, 6, 4, 3, 1}, 0),          // prices only fall
                // Edge cases
                Arguments.of(new int[]{1}, 0),                      // single day: can't trade
                Arguments.of(new int[]{1, 2}, 1),
                Arguments.of(new int[]{3, 3, 3}, 0),                // flat prices
                Arguments.of(new int[]{2, 4, 1}, 2),                // lowest price comes too late to use
                Arguments.of(new int[]{3, 2, 6, 5, 0, 3}, 4),       // newer low (0) doesn't give the best profit
                Arguments.of(new int[]{2, 1, 2, 1, 0, 1, 2}, 2));   // best buy is the last low
    }

    @ParameterizedTest
    @MethodSource("cases")
    void returnsMaxProfit(int[] prices, int expected) {
        assertThat(solution.maxProfit(prices)).isEqualTo(expected);
    }
}