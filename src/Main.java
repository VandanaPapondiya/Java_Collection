import java.util.ArrayList;
import java.util.List;

class Car{
    String brand;
    Car(String brand){
        this.brand=brand;
    }
}

public class Main {
    public static void main(String[] args) {
        //without any boundation or without using generics
         List user= new ArrayList<>();
            user.add(30);
            user.add("John");
            for(Object item : user){
                System.out.println(item);
            }

            //with genirics
            List<String> names= new ArrayList<>();
            names.add("John");
            names.add("Jane");
            for(String name: names){
                System.out.println(name);
            }

            //Car class objects
            Car car1= new Car("BMW");
            Car car2= new Car("Jaguar");
            List<Car> cars= new ArrayList<>();
            cars.add(car1);
            cars.add(car2);
            for(Car car: cars) {
                System.out.println(car.brand);
            }
    }
}