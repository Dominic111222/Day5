package basics;

import java.util.*;

public class library1 {

    List<Book1> list = new ArrayList<>();

    void addBook(int id, String title, float price, String author){

        if(title.trim().isEmpty() || price < 0){
            System.out.println("Error: Title cannot be empty and price cannot be negative");
            return;
        }

        list.add(new Book1(id,title,price,author));
        System.out.println("Book added");
    }

    void removeBook(String title){

        list.removeIf(b -> b.title.equals(title)); 

        System.out.println("Book removed");
    }

    void reserveBook(String title){

        list.forEach(b -> { 
            if(b.title.equals(title)){
                b.reserved = true;
                System.out.println("Book reserved");
            }
        });

    }
}