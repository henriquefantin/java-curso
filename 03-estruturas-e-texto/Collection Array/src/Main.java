import java.time.Duration;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class Main {

    public static void main(String[] args) {
        // Listas e arrays
        /*
        int[] codes = {1,2,3};

        List<String> nomes = new ArrayList<>();
        nomes.add("Henrique");
        nomes.add("João");
        nomes.forEach(System.out::println);

        List<Integer> newCodes = new LinkedList<>();
        newCodes.add(1);
        newCodes.add(3);
        newCodes.forEach(System.out::println);
        */

        /*
        List<User> users = new ArrayList<>();
        var user = new User(1, "João");
        users.add(user);
        users.add(new User(2, "Maria"));
        users.add(new User(3, "José"));

        System.out.println(users.contains(user)); // Verifica se o endereço de memória é o mesmo
        System.out.println(users.contains(new User(2, "Maria"))); // Compara o conteudo do objeto
        System.out.println(users.getLast());

        System.out.println(users.size());
        System.out.println(users.isEmpty());
        System.out.println(users.getFirst());
        System.out.println(users.getLast());
        */

        var arrayStart = OffsetDateTime.now();
        List<Integer> arrayList = new ArrayList<>();
        for (int i = 0; i < 100_000_000; i++) {
            arrayList.add(i);
        }
        System.out.println(Duration.between(arrayStart, OffsetDateTime.now()).toMillis());

        var vectorStart = OffsetDateTime.now();
        List<Integer> vector = new Vector<>();
        for (int i = 0; i < 100_000_000; i++) {
            vector.add(i);
        }
        System.out.println(Duration.between(vectorStart, OffsetDateTime.now()).toMillis());

        var linkedStart = OffsetDateTime.now();
        List<Integer> linkedList = new LinkedList<>();
        for (int i = 0; i < 100_000_000; i++) {
            linkedList.add(i);
        }
        System.out.println(Duration.between(linkedStart, OffsetDateTime.now()).toMillis());
    }
}
