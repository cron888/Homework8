//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Задача 1

        // Объявление и заполнение целочисленного массива с помощью ключевого слова new
        int[] numbers = new int[]{1, 2, 3};

        // Объявление и заполнение массива дробных чисел
        double[] decimals = {1.57, 7.654, 9.986};

        // Произвольный массив (строковый, создан с помощью new)
        String[] names = new String[]{"Alice", "Bob", "Charlie", "Diana"};

        // Задача 2 -Вывод для проверки
        System.out.println("Целые числа: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) System.out.print(", ");
        }
        System.out.println();

        System.out.println("Дробные числа: ");
        for (int i = 0; i < decimals.length; i++) {
            System.out.print(decimals[i]);
            if (i < decimals.length - 1) System.out.print(", ");
        }
        System.out.println();

        System.out.println("Имена: ");
        for (int i = 0; i < names.length; i++) {
            System.out.print(names[i]);
            if (i < names.length - 1) System.out.print(", ");
        }
        System.out.println();

        // Задача 3 - Вывод элементов в обратном порядке

        // Целочисленный массив в обратном порядке
        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i]);
            if (i > 0) System.out.print(", ");
        }
        System.out.println();

        // Массив дробных чисел в обратном порядке
        for (int i = decimals.length - 1; i >= 0; i--) {
            System.out.print(decimals[i]);
            if (i > 0) System.out.print(", ");
        }
        System.out.println();

        // Произвольный массив в обратном порядке
        for (int i = names.length - 1; i >= 0; i--) {
            System.out.print(names[i]);
            if (i > 0) System.out.print(", ");
        }
        System.out.println();

        // Задача4 - сделать все нечетные числа в массиве numbers четными
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 != 0) { // если число нечетное
                numbers[i]++; // прибавляем 1, чтобы сделать его четным
            }
        }

        // Вывод результата с использованием Arrays.toString()
        System.out.println(Arrays.toString(numbers));
    }
}



