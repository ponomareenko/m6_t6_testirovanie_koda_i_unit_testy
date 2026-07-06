import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LikesTest {
    Likes likes;

    @BeforeEach
    public void beforeEach() {
        System.out.println("beforeEach");
        likes = new Likes();
    }

    @AfterEach
    public void afterEach() {
        System.out.println("afterEach");
        likes = null;
    }

    @Test
    public void whoLikesItTest() {
        System.out.println("whoLikesItTest");

        // Arrange
        String[] names = {"Danil", "Pety", "Tany"};
        String expected = "Danil, Pety and Tany like this";

        // Act
        String result = likes.whoLikesIt(names);

        // Assert
        assertEquals(expected, result);
    }
}
