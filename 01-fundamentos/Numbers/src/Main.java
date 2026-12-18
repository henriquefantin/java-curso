import records.User;

import java.util.Optional;

import static enumeration.SexEnum.MALE;

public class Main {

    public static void main(String[] args) {
        /*
        * BigDecimal
        var value1 = new BigDecimal("56.36");
        var value2 = new BigDecimal("99.34");
        var value3 = new BigDecimal("12");

        System.out.println(value1.add(value2));
        System.out.println(value1.subtract(value2));
        System.out.println(value2.multiply(value1));
        System.out.println(value2.divide(value1, 3, RoundingMode.HALF_UP));
        System.out.println(value3.sqrt(new MathContext(2)));
        System.out.println(value3.pow(2));
        System.out.println(BigDecimal.ONE);
        */

        /*
        * Enum
        var scanner = new Scanner(System.in);
        var option = -1;

        while (option != 5){
            System.out.println("Informe o número da opção desejada");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("5 - Sair");
            option = scanner.nextInt();

            if (option > 5 || option < 1) {
                System.out.println("Informe uma opção  válida");
                continue;
            }

            if (option == 5) break;

            var selectedOption = OperationEnum.values()[option - 1];

            System.out.println("Informe o primeiro valor");
            var value1 = scanner.nextInt();
            System.out.println("Informe o segundo valor");
            var value2 = scanner.nextInt();

            var result = selectedOption.getCalculate().apply(value1, value2);

            System.out.printf("%s %s %s = %s \n\n", value1, selectedOption.getSymbol(), value2, result);
        }
        */

        /*
        Optional<User> optional = Optional.of(new User("João", 18, MALE));
        optional.ifPresent(System.out::println);
         */

        /*
        Optional<User> optional = Optional.of(new User("João", 18, MALE));
        Optional<User> optional = Optional.ofNullable(null);
        optional.ifPresent(System.out::println);

        optional.ifPresentOrElse(
                user -> System.out.printf("Usuário: %s \n", user),
                () -> System.out.println("Nenhum usuário informado")
        );
        */

    }
}
