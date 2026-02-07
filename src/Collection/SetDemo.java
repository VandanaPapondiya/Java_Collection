package Collection;


import java.util.HashSet;
import java.util.Set;

public class SetDemo {
    public static void main(String[] args) {
    Set<String> set = new HashSet<>();
    set.add("Apple");
    set.add("Banana");
    set.add("Apple"); // Duplicate, will not be added

    for(String setItem:set) {
        System.out.println(setItem);
    }
}
}
