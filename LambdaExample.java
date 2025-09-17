package SS11_ex01;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LambdaExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println("Các số chẵn trong danh sách :");
        // lọc số chẵn
        numbers.stream()
                .filter(x -> x % 2 == 0)
                .forEach(System.out::println);
        // Tính tổng các số
        int sum = numbers.stream()
                .reduce(0, (a, b) -> a + b);
        System.out.println("Tổng các số trong dãy  : " + sum);

    }
}
