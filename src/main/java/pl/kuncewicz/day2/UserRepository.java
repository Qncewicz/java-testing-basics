package pl.kuncewicz.day2;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class UserRepository {
    private final Map<String, User> users = new HashMap<>();

    public void add(User user) {
        users.put(user.getEmail(), user);
    }

    public User findByEmail(String email) {
        return users.get(email); // null, gdy nie ma
    }

    public Set<String> uniqueDomains() {
        Set<String> domains = new HashSet<>();
        for (String email : users.keySet()) {
            domains.add(email.split("@")[1]);
        }
        return domains;
    }
}
