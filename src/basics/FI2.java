package basics;

interface Add
{
    int sum(int a, int b);
}

public class FI2
{
    public static void main(String[] args)
    {
        Add obj = (a, b) ->
        {
            return a + b;
        };

        System.out.println(obj.sum(5, 3));
    }
}