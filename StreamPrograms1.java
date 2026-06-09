import java.util.function.Consumer;
import java.util.stream.Stream;

public class StreamPrograms1 {
    public static void main(String ...args)
    {
        Stream<Integer> stream=Stream.of(10,20,30,40,50);
        stream.forEach(System.out::println);

        Consumer<String> consumeString=System.out::println;
        Stream<String> streamString=Stream.of("devansh","dev","ansh");
        streamString.forEach(consumeString);

        Consumer<Double> consumeDouble=num-> System.out.println(num); 
        Stream<Double> stream3=Stream.of(23.45,34.00,27.89);
        stream3.forEach(consumeDouble);
    }
}
