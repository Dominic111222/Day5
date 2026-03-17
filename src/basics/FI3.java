package basics;

import java.util.*;

public class FI3 {

    public static void main(String[] args) {
       // comparator();
    }

//    private static void comparator() {
//        List<String> names = Arrays.asList("Java","Python","Go");
//
//        names.sort((str1, str2) -> {
//            return str2.length() - str1.length();
//        });
//
//        System.out.println(names);
//    }
//}
    
    
    private static void comparatorWithAnonymousInnerClass()
    {
    	List<String> names = Arrays.asList("Java","Python","Go");
    	names.sort(new Comparator<String>()
    			{
    		public int compare(String o1, String o2)
    		{
    			return o1.length()-o2.length();
    		}
    			});
    	System.out.println(names);
    	}
    }