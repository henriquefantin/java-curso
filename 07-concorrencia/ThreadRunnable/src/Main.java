import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.SynchronousQueue;

public class Main {

    // private final static List<Integer> numbers = new ArrayList<>();
    private final static Queue<Integer> numbers = new LinkedBlockingDeque<>(10_000);

    private /*synchronized*/ static void inc(int number){
        numbers.add(number);
    }

    private /*synchronized*/ static void show(){
        System.out.println(numbers);
    }

    public static void main(String[] args) throws InterruptedException {

        Runnable inc = () -> {
            for (int i = 0; i < 10; i++){
                inc(i);
            }
        };

        Runnable dec = () -> {
            for (int i = 0; i > -10; i--){
                inc(i);
            }
        };

        Runnable show = () -> {
            for (int i = 0; i < 10; i++){
                show();
            }
        };

        var execInc = new Thread(inc);
        execInc.start();
        execInc.setName("execInc");

        var execDec = new Thread(dec);
        execDec.start();
        execDec.setName("execDec");
        execDec.join();

        var execShow = new Thread(show);
        execShow.start();
        execShow.setName("execShow");

        System.out.println(execInc.getName());
        System.out.println(execDec.getName());
        System.out.println(execShow.getName());

    }
}
