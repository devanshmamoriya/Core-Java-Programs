import java.util.Arrays;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class StreamPrograms2 {
    public static void main(String[] args) {
        long []larr={12,14,16,18,20};
        LongStream lstream=Arrays.stream(larr);
        lstream.forEach(System.out::println);

        double []darr={12.0,14.0,16.0,18.0,20.0};
        DoubleStream dstream=Arrays.stream(darr);
        dstream.forEach(System.out::println);

        int []iarr={12,14,16,18,20};
        IntStream istream=Arrays.stream(iarr);
        istream.forEach(System.out::println);
    }
}
