package matheproject;
import java.util.ArrayList;
import java.util.List;

public class NumberUtils {
    public static int getSum(List<Integer> numbers) {
        int sum = 0;
        for (Integer num : numbers) {
            sum += num;
        }
        return sum;
    }
    public static List<Integer> multiplyOddNumber(List<Integer> numbers) {
        List<Integer> result = new ArrayList<>();
        for (Integer num : numbers) {
            if (num % 2 != 0) {//yakscho ostacha ne 0
                result.add(num * 2);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        List<Integer> num1 = List.of(1, 2, 4, 7, 10, 13);

        System.out.println("Сума чисел: " + getSum(num1));
        System.out.println("Всi подв. непарні числа: " + multiplyOddNumber(num1));
    }

}
