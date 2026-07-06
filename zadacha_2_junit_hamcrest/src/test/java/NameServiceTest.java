import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.collection.IsCollectionWithSize.hasSize;

public class NameServiceTest {
    NameService nameService;

    @BeforeEach
    public void beforeEach() {
        System.out.println("beforeEach");
        nameService = new NameService();
    }

    @AfterEach
    public void afterEach() {
        System.out.println("afterEach");
        nameService = null;
    }

    @Test
    public void doHaveBobFindNamesStartingWith() {
        List<String> names = List.of("Tom", "Alice", "Bob", "Alex", "Bedol");

        // When
        List<String> result = nameService.findNamesStartingWith(names, "B");

        // Then
        assertThat(result, hasItems("Bob"));
    }

    @Test
    public void doHaveBigFourFindNamesStartingWith() {
        List<String> names = List.of("Tom", "Alic");

        // When
        List<String> result = nameService.findNamesLongerThan(names, 4);

        // Then
        assertThat(result, notNullValue());
    }
}
