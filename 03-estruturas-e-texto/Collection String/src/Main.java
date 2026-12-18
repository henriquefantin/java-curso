import java.time.Duration;
import java.time.OffsetDateTime;
import java.time.Period;

public class Main {

    public static void main(String[] args) {
        /*
        var value = "java;joao;jose";
        value = value.replace("j","J");
        var arrayString = value.split(";");
        var valueRepeat = "a";

        System.out.println(value);
        System.out.println("---------------------------------------------------");
        for (int i = 0; i < arrayString.length; i++){
            System.out.println(arrayString[i]);
        }
        System.out.println("---------------------------------------------------");
        System.out.println(valueRepeat.repeat(5));
        */

        OffsetDateTime stringStart;
        OffsetDateTime stringEnd;

        var stringConcat = "";
        stringStart = OffsetDateTime.now();
        for (int i = 0; i < 100_000; i++){
            stringConcat += i;
        }
        stringEnd = OffsetDateTime.now();
        System.out.printf("Tempo string: %s \n", getSeconds(stringStart, stringEnd));

        var builderConcat = new StringBuilder();
        stringStart = OffsetDateTime.now();
        for (int i = 0; i < 100_000; i++){
            builderConcat.append(i);
        }
        stringEnd = OffsetDateTime.now();
        System.out.printf("Tempo string builder: %s \n", getSeconds(stringStart, stringEnd));

        var bufferConcat = new StringBuffer();
        stringStart = OffsetDateTime.now();
        for (int i = 0; i < 100_000; i++){
            bufferConcat.append(i);
        }
        stringEnd = OffsetDateTime.now();
        System.out.printf("Tempo string buffer: %s \n", getSeconds(stringStart, stringEnd));

    }

    private static long getSeconds(OffsetDateTime stringStart, OffsetDateTime stringEnd) {
        return Duration.between(stringStart, stringEnd).toMillis();
    }
}
