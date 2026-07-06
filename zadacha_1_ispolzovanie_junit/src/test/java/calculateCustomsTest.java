import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class calculateCustomsTest {
    CustomsService customsService;

    @BeforeEach
    public void beforeEach() {
        System.out.println("beforeEach");
        customsService = new CustomsService();
    }

    @AfterEach
    public void afterEach() {
        System.out.println("afterEach");
        customsService = null;
    }

    public static Stream<Arguments> calculateCustomsTestWithParametrs() {
        return Stream.of(
                Arguments.of(100, 10, 1001),
                Arguments.of(1000, 2, 210),
                Arguments.of(2500, 7, 725)
        );
    }

    @ParameterizedTest
    @MethodSource
    public void calculateCustomsTestWithParametrs(int price, int weight, int expected) {
        System.out.println("calculateCustomsTestWithParametrs");

        // Act
        int result = customsService.calculateCustoms(price, weight);

        // Assert
        assertEquals(expected, result);
    }
}