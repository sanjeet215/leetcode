package io.github.sanjeet215.leetcode.array;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

class AsteroidCollisionTest {

    private final AsteroidCollision solution = new AsteroidCollision();

    static Stream<Arguments> cases() {
        return Stream.of(
                Arguments.of(new int[]{-2, -1, 1, 2}, new int[]{-2, -1, 1, 2}),
                Arguments.of(new int[]{5, 10, -5}, new int[]{5, 10}),
                Arguments.of(new int[]{8, -8}, new int[]{}),
                Arguments.of(new int[]{10, 2, -5}, new int[]{10}),
                Arguments.of(new int[]{1, -2, -2, -2}, new int[]{-2, -2, -2}),
                Arguments.of(new int[]{-2, 1, -1, -2}, new int[]{-2, -2}),
                Arguments.of(new int[]{1, -1, -2}, new int[]{-2}),
                Arguments.of(new int[]{3, 5, -6, 2, -1, 4}, new int[]{-6, 2, 4})
        );
    }

    @ParameterizedTest
    @MethodSource("cases")
    void asteroidCollision(int[] asteroids, int[] expected) {
        assertThat(solution.asteroidCollision(asteroids)).containsExactly(expected);
    }
}