package basics;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamEx2 {

    public static void main(String[] args) {
        stream1();
    }

    private static void stream1()
    {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        Stream<Integer> finalStream = numbers.stream().parallel()           // parallel for multiple thread
                .map(n -> {
                    if(n % 2 == 1) {
                        return n * n;   // square odd numbers
                    } else {
                        return n;       // keep even numbers same
                    }
                })
                .filter(n -> n > 3);    // example filter condition

//        System.out.println(finalStream.count());  // Gives Count
        
//        List finalList = finalStream.collect(Collectors.toList());
//        System.out.println(finalList);
        
        finalStream.forEach(x->System.out.println(x));
        finalStream.forEach(System.out::println); // method reference
    }
}
//    private static void stream1()
//    {
//        List<Integer> numbers = Arrays.asList(1,2,3,4,5); // Tank
//
//        Stream<Integer> stream = numbers.stream(); // Pipe
//
//        Stream<Integer> FinalStream = numbers.stream().map(n -> n * n).filter((n)->
//        {
//        	System.out.println(n);
//        	return n % 2!=0;
//        });
//        System.out.println(FinalStream.count());
//    }
//}

//        Stream<Integer> filteredStream = squaredStream.filter(n -> {
//            System.out.println(n);
//            return n % 2 != 0;
//        });
//
//        System.out.println(filteredStream.count());
//    }
//}