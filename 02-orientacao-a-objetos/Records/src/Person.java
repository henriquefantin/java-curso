public record Person(String name, int age) {

    public Person {
        if (age < 0) {
            System.out.println("A idade não pode ser negativa.");
        }
    }

}
