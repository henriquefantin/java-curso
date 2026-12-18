import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Main {

    public static void main(String[] args) {
        // Set<User> users = new HashSet<>();
        // Set<User> users = new LinkedHashSet<>();
        // Set<User> users = new TreeSet<>();
        /*Set<User> users = new TreeSet<>((User u1, User u2) -> {
            var compareResult = 0;
            if(u1.getId() < u2.getId()) compareResult --;
            if(u1.getId() > u2.getId()) compareResult ++;
            return compareResult;
        });*/
        Set<User> users = new TreeSet<>(Comparator.comparingInt(User::getId)/*.reversed()*/);
        users.add(new User(1, "João"));
        users.add(new User(2, "Maria"));
        users.add(new User(3, "José"));
        users.add(new User(4, "Matheus"));

        /*
        * HashSet
        System.out.println(new User(1, "João").hashCode());
        System.out.println(users.contains(new User(1, "João")));

        users.forEach(System.out::println);

        var iterator = users.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        */

        /*
        * LinkedHashSet
        System.out.println(users);
        users.forEach(System.out::println);
        */

        System.out.println(users);
    }
}
