package basics;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

interface Greeting
{
    void sayHello();
}

public class Exam {

    public static void main(String[] args) {

        List<Integer> l = Arrays.asList(1,2,3,4);

        List<Integer> result = l.stream()
                                .filter(x -> x % 2 == 0)
                                .collect(Collectors.toList());

        System.out.println(result);
    }
}