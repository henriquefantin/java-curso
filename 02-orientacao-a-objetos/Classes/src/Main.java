public class Main {

    public static void main(String[] args) {
        var male = new Person("João");
        /*male.setName("João");*/
        male.setAge(12);

        var female = new Person("Maria");
        /*female.setName("Maria");*/
        female.setAge(10);

        System.out.printf("Male name: %s, age: %s\n", male.getName(), male.getAge());
        System.out.printf("Female name: %s, age: %s", female.getName(), female.getAge());
    }
}
