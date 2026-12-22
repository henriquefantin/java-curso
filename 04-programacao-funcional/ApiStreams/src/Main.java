import domain.Contact;
import domain.ContactType;
import domain.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static domain.ContactType.EMAIL;
import static domain.ContactType.PHONE;
import static domain.Sex.MALE;
import static domain.Sex.FEMALE;

public class Main {

    public static void main(String[] args) {
        /*
        var value1 = Stream.generate(() -> new Random().nextInt())
                .limit(5)
                .toArray(Integer[]::new);

        for (var v: value1) {
            System.out.println(v);
        }
        */

        /*
        var value = Stream.of("Maria", "João", "Marcio", "Luana", "Leandro", "Marcia")
        .reduce("", (a,b) -> a + "; " + b).replaceFirst("; ", "");
                /*
                .filter(name -> name.endsWith("a"))
                .limit(2)
                .toList();

                .anyMatch(name -> name.contains("a"));
                .noneMatch(name -> name.contains("a"));
                .findFirst();

        */

        /*
        var value = Stream.of(1,2,3,4,5,6,7,8)
                .map(n -> n % 2 == 0)
                .toList();

        System.out.println(value);
        */

        /*
        List<Integer> values1 = List.of(3,6,9,12);
        List<Integer> values2 = List.of(1,2,3,4,5,6,7,8,9,10,11,12);

        var newValues = values2.stream()
                .filter(values1::contains)
                .peek(System.out::println)
                .map(n -> values1.stream().reduce(n, (n1,n2) -> n1 -n2))
                .collect(Collectors.toSet());

        System.out.println(newValues);
        */

        List<User> users = new ArrayList<>(generateUsers());

        /*
        users.sort((u1,u2) -> u1.name().compareTo(u2.name()));
        users.sort(Comparator.comparing(User::name, Comparator.reverseOrder()));
        users.forEach(System.out::println);
        */

        /*
        var values = users.stream()
                *//*.filter(u -> u.contacts().size() >= 2)*//*

                *//*.filter(u -> u.contacts().stream().anyMatch(c -> c.type() == EMAIL))*//*

                *//*.flatMap(u -> u.contacts().stream())
                .filter(c -> c.type() == PHONE)
                .sorted(Comparator.comparing(Contact::description))*//*

                .flatMap(u -> u.contacts().stream())
                .filter(c -> c.description().contains("gmail"))

                .toList();

        values.forEach(System.out::println);
        */

        /*
        var values = users.stream()
                .flatMap(u -> u.contacts().stream())
                .filter(c -> c.type() == PHONE)
                .map (c -> c.description()
                        .replace("(","")
                        .replace(")","")
                        .replace("-","")
                )
                .mapToLong(Long::parseLong)
                .min();

        System.out.println(values);
        */

        var values = users.stream()
                .filter((u -> u.sex() == FEMALE))
                .collect(Collectors.toMap(User::name, user -> user));

        values.forEach((key, val) -> System.out.printf("key: %s, val: %s \n", key, val));
    }

    private static List<User> generateUsers(){

        var contacts1 = List.of(
                new Contact("(19)90665-8104", PHONE),
                new Contact("joao@gmail.com", EMAIL)
        );
        var contacts2 = List.of(
                new Contact("(21)92121-0032", PHONE)
        );
        var contacts3 = List.of(
                new Contact("lucas@outlook.com", EMAIL)
        );
        var contacts4 = List.of(
                new Contact("andreia@outlook.com", EMAIL),
                new Contact("andreia@gmail.com", EMAIL)
        );
        var contacts5 = List.of(
                new Contact("(31)97785-4456", PHONE),
                new Contact("(31)92115-0011", PHONE)
        );

        var user1 = new User("João", 26, MALE, new ArrayList<>(contacts1));
        var user2 = new User("Maria", 28, FEMALE, new ArrayList<>(contacts2));
        var user3 = new User("Lucas", 19, MALE, new ArrayList<>(contacts3));
        var user4 = new User("Andreia", 40, FEMALE, new ArrayList<>(contacts4));
        var user5 = new User("Vitor", 30, MALE, new ArrayList<>(contacts5));
        var user6 = new User("Bruna", 36, FEMALE, new ArrayList<>());

        return List.of(user1,user2,user3,user4,user5,user6);
    }
}
