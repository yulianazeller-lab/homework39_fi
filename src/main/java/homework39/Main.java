package homework39;

import java.util.function.BinaryOperator;
import java.util.Random;
import java.util.function.*;
import homework39.Cat;
import homework39.Enot;



public class Main {
    public static void main(String[] args) {

        //Predicate
        Predicate<Integer> isNegative = n -> n < 0;
        System.out.println(isNegative.test(-10));

        //Consumer
        Consumer<Cat> prettyCatPrinter = cat ->
                System.out.println("Котик:\n $ Ім'я: " + cat.name + "\n $ Років з народження: " + cat.age);

        prettyCatPrinter.accept(new Cat("Вася", 3));

        // Supplier
        Supplier<Integer> randomNumber = () -> new Random().nextInt();
        System.out.println(randomNumber.get());

        Supplier<Object> npeSupplier = () -> {
            throw new NullPointerException("Згенеровано навмисно");
        };
        // Function
        Function<Integer, String> intToString = String::valueOf;
        System.out.println(intToString.apply(135));
        // Function — з кота в єнота
        Function<Cat, Enot> catToEnot =
                cat -> new Enot("Єнот " + cat.name);

        Enot x = catToEnot.apply(new Cat("Толік", 2));
        System.out.println(x.nameofenot);
        // UnaryOperator
        UnaryOperator<Double> sqrtOperator = Math::sqrt;
        System.out.println(sqrtOperator.apply(16.0));

        // UnaryOperator fac
        UnaryOperator<Integer> factorial = n -> {
            int result = 1;
            for (int i = 2; i <= n; i++) result *= i;
            return result;
        };
        System.out.println(factorial.apply(5)); // 120

    }
}
