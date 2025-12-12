package homework40cars;
import java.util.*;


public class Main {
    public static void main(String[] args) {
        List<Car> cars = new ArrayList<>();
        cars.add(new Car("Toyota Yaris", 2018, 1.5));
        cars.add(new Car("BMW 640d", 2014, 3.0));
        cars.add(new Car("VW Tiguan", 2015, 2.0));

        cars.sort(Comparator.comparing(Car::getYearOfManufacture));
        System.out.println("Список за роком виробництва:");
        cars.forEach(System.out::println);

        TreeSet<Car> carSet = new TreeSet<>(Comparator.comparing(Car::getEngineCapacity));
        carSet.addAll(cars);

        System.out.println("\n"+"TreeSet за обсягом двигуна:");
        carSet.forEach(System.out::println);
    }
}
