package basics;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamEx {

    public static void main(String[] args) {
        stream1();
    }

    private static void stream1()
    {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5); // Tank

        Stream<Integer> stream = numbers.stream(); // Pipe

        Stream<Integer> squaredStream = stream.map(n -> n * n);

        Stream<Integer> filteredStream = squaredStream.filter(n -> {
            System.out.println(n);
            return n % 2 != 0;
        });

        System.out.println(filteredStream.count());
    }
}