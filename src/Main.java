import java.util.Arrays;

//Получаем на входе массив чисел.
//Все четные числа увеличиваем на единицу.
//Возвращаем кусок списка с 3-го по 7-й элемент.

public class Main {

    public static int[] Ticket14(int[] numbers) {
        if (numbers == null) {
            return new int[0];
        }

        if (numbers.length < 3) {
            return new int[0];
        }

        // Увеличиваем четные числа на единицу
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) { // четность
                numbers[i]++;
            }
        }

        int startIndex = 2; // 3-й элемент (Счет в массиве идет с 0)
        int endIndex = Math.min(7, numbers.length); // 7-й элемент или конец массива

        return Arrays.copyOfRange(numbers, startIndex, endIndex);
    }

    public static void main(String[] args) {
        int[] input = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] result = Ticket14(input);

        System.out.println("Результат: " + Arrays.toString(result));

    }
}