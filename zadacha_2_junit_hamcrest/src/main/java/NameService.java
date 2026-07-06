import java.util.ArrayList;
import java.util.List;

public class NameService {

    public List<String> findNamesStartingWith(List<String> names, String prefix) {
        List<String> result = new ArrayList<>();

        for (String name : names) {
            if (name.startsWith(prefix)) {
                result.add(name);
            }
        }

        return result;
    }

    public List<String> findNamesLongerThan(List<String> names, int length) {
        List<String> result = new ArrayList<>();

        for (String name : names) {
            if (name.length() > length) {
                result.add(name);
            }
        }

        return result;
    }

    public boolean containsName(List<String> names, String targetName) {
        return names.contains(targetName);
    }
}