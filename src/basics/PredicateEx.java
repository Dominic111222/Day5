package basics;

import java.util.function.Predicate;

public class PredicateEx {

    public static void main(String[] args) {

        Predicate<Integer> isEven = n -> {
            return n % 2 == 0;
        };

        System.out.println(isEven.test(10));
    }

}