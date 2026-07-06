import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.greaterThan;

public class NumberServiceTest {
    NumberService numberService;

    @BeforeEach
    public void beforeEach() {
        System.out.println("beforeEach");
        numberService = new NumberService();
    }

    @AfterEach
    public void afterEach() {
        System.out.println("afterEach");
        numberService = null;
    }

    @Test
    public void bigTreeNumberFindEvenNumbers() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);

        // When
        List<Integer> result = numberService.findEvenNumbers(numbers);

        // Then
        assertThat(result.size(), greaterThan(3));
    }
}
