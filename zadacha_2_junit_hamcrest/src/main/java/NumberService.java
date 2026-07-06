import java.util.ArrayList;
import java.util.List;

public class NumberService {

    public List<Integer> findEvenNumbers(List<Integer> numbers) {
        List<Integer> result = new ArrayList<>();

        for (Integer number : numbers) {
            if (number % 2 == 0) {
                result.add(number);
            }
        }

        return result;
    }
}