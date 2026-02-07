package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratingDemo {
    public static void main(String ar[]){
        List<String> names= new ArrayList<>();
        names.add("John");
        names.add("Jane");
        names.add("Doe");
        names.add("Smith");

        //using particular index
        System.out.println(names.get(0)); // John
        System.out.println(names.get(1)); // Jane


        //using for each loop (enhanced for loop)
        for(String name: names) {
            System.out.println(name);
        }

        //using for loop with index
        for(int i=0; i<names.size(); i++) {
            System.out.println(names.get(i));
        }

        //using ITERATOR
        // An iterator is an object that enables you to traverse through a collection,
        // typically one element at a time. It provides methods to check
        // if there are more elements and to retrieve the next element in the collection.

        //(ek functionality provide karta hai ki collection ke elements ko ek ek karke access kar sakte hai)

        // Iterator is a interface in java.util package and it has three main methods:
        // 1. hasNext(): Returns true if there are more elements to iterate over.
        // 2. next(): Returns the next element in the iteration.
        // 3. remove(): Removes the last element returned by the iterator (optional operation).

        Iterator<String> it= names.iterator();
        while(it.hasNext()) {
            //String name= it.next();
            //System.out.println(name);

            if(it.next().equals("Doe")) {
                it.remove();
            }
        }
        //has next method, check karta hai ki aur element hai ya nahi,
        // agar hai to next method se us element ko access kar sakte hai

            //after removing "Doe"
        for(String name: names) {
            System.out.println(name);
        }

    }
}
