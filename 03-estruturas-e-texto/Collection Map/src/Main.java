import domain.User;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        Map<String, User> users = new HashMap<>();
        users.put("joao@collmap.com", new User("João", 22));
        users.put("maria@collmap.com", new User("Maria", 32));
        users.put("jose@collmap.com", new User("José", 18));
        users.put("matheus@collmap.com", new User("Matheus", 40));
        users.put("marcos@collmap.com", new User("Marcos", 40));
        users.putIfAbsent("lucas@collmap.com", new User("Lucas", 25));
        // users.putIfAbsent("lucas@collmap.com", new User("Lucas", 25)); // Insere quando não existe correespondencia

        System.out.println(users);
        /*
        System.out.println(users);

        users.keySet().forEach(System.out::println);
        users.values().forEach(System.out::println);

        System.out.println(users.containsKey("marcos@collmap.com"));
        System.out.println(users.containsValue(new User("Marcos", 40)));

        users.forEach((k, v) -> System.out.printf("key: %s | value: %s \n", k, v));
        */

    }
}
