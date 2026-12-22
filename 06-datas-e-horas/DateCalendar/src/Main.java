import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Calendar;

public class Main {

    public static void main(String[] args) throws ParseException {
        // Date
        /*
        var date = new Date();
        System.out.println(date);
        DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy - HH:mm:ss");
        System.out.println(formatter.format(date));
        */

        /*
        var date = new Date(System.currentTimeMillis() - 999999999L);
        System.out.println(date);
        */

        /*
        var milliseconds = System.currentTimeMillis();
        var date = new Date(milliseconds);
        var newDate = new Date(milliseconds);

        date.setYear(200);
        date.setHours(22);
        System.out.println(date.equals(newDate));
        System.out.println(date.after(newDate));
        System.out.println(date.before(newDate));

        System.out.println(date.getTimezoneOffset() / 60);
        */

        // Calendar
        var calendar = Calendar.getInstance();
        DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss Z");

        /*
        System.out.println(calendar.get(Calendar.YEAR));
        System.out.println(calendar.get(Calendar.MONTH) + 1);
        System.out.println(calendar.get(Calendar.DAY_OF_MONTH));
        System.out.println(calendar.get(Calendar.HOUR));
        System.out.println(calendar.get(Calendar.DAY_OF_YEAR));
        System.out.println(calendar.get(Calendar.DAY_OF_WEEK));

        System.out.println(formatter.format(calendar.getTime()));
        */

        /*
        var newCallendar = Calendar.getInstance();
        newCallendar.set(Calendar.HOUR, calendar.get(Calendar.HOUR) + 1);
        System.out.println(calendar.equals(newCallendar));
        System.out.println(calendar.before(newCallendar));
        */

        var stringDate = formatter.format(calendar.getTime());
        stringDate = stringDate.replace("10:", "12:");

        var newDate = formatter.parse(stringDate);
        var newCallendar = Calendar.getInstance();
        newCallendar.setTime(newDate);

        System.out.println(formatter.format(calendar.getTime()));
        System.out.println(formatter.format(newCallendar.getTime()));
    }
}
