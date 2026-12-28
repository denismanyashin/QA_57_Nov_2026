import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Phonebook {
    private final Map<String, Set<String>> data = new HashMap<>();

    public void add(String name, String phoneNumber) {
        if (name == null || name.isBlank() || phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Name and phone number can't be empty!");
        }

        data.computeIfAbsent(name, key -> new HashSet<>()).add(phoneNumber);
    }

    public Set<String> get(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name can't be empty!");
        }
        return Set.copyOf(data.getOrDefault(name, Set.of()));
    }
}
