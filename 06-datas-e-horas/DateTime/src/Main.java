import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

public class Main {

    public static void main(String[] args) {
        /*
        LocalDate localDate = LocalDate.now();
        DateTimeFormatter formatterDate = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println(formatterDate.format(localDate));

        LocalTime localTime = LocalTime.now();
        DateTimeFormatter formatterTime = DateTimeFormatter.ofPattern("hh:mm:ss");
        System.out.println(formatterTime.format(localTime));

        LocalDateTime localDateTime = localDate.atTime(localTime);
        DateTimeFormatter formatterDateTime = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println(formatterDateTime.format(localDateTime));
        */

        /*
        var strDate = "22/12/2015";
        System.out.println(formatterDate.format(LocalDate.parse(strDate, formatterDate)));
        */

        /*
        System.out.println(localDate.minusYears(20));
        System.out.println(localDate.getDayOfMonth());
        System.out.println(localDate.getMonth());
        System.out.println(localDate.getYear());

        localDate.equals(); // Compara data de diferentes formato como ISO e Japones
        localDate.isEqual(); // Compara a data
        */

        /*
        LocalDate localDate = LocalDate.now();
        DateTimeFormatter formatterDate = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        LocalTime localTime = LocalTime.now();
        DateTimeFormatter formatterTime = DateTimeFormatter.ofPattern("hh:mm:ss");

        LocalDateTime localDateTime = localDate.atTime(localTime);
        DateTimeFormatter formatterDateTime = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        ZoneId zoneId = calendar.getTimeZone().toZoneId();
        LocalDateTime localDateTime1 = LocalDateTime.ofInstant(calendar.toInstant(), zoneId);
        System.out.println(localDateTime1);

        System.out.println(Duration.between(localDateTime, localDateTime1).toMillis());
        */

        LocalDate localDate = LocalDate.now();
        LocalTime localTime = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE_TIME;
        LocalDateTime localDateTime = localDate.atTime(localTime);
        OffsetDateTime offsetDateTime = OffsetDateTime.now();
        OffsetDateTime offsetDateTimeUTC = offsetDateTime.withOffsetSameInstant(ZoneOffset.UTC);

        Calendar calendar = Calendar.getInstance();
        Date date = calendar.getTime();
        OffsetDateTime offsetDateTime1 = date.toInstant().atOffset(ZoneOffset.ofHours(-3));
        System.out.println(offsetDateTime1);
    }
}
