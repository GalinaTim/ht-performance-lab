package task4;

import java.io.*;
import java.util.*;

public class MinMovesToEqual {

    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Ошибка: необходимо передать путь к файлу с числами");
            System.exit(1);
        }

        String filename = args[0];

        try {
            List<Integer> nums = readNumbers(filename);

            if (nums.isEmpty()) {
                System.err.println("Ошибка: файл не содержит чисел");
                System.exit(1);
            }

            int result = minMoves(nums);
            System.out.println(result);

        } catch (FileNotFoundException e) {
            System.err.println("Ошибка: файл не найден - " + filename);
            System.exit(1);
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
            System.exit(1);
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: некорректный формат числа");
            System.exit(1);
        }
    }

    private static List<Integer> readNumbers(String filename) throws IOException {
        List<Integer> numbers = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    // Разделяем строку по пробелам и другим разделителям
                    String[] parts = line.split("\\s+");
                    for (String part : parts) {
                        if (!part.isEmpty()) {
                            try {
                                numbers.add(Integer.parseInt(part));
                            } catch (NumberFormatException e) {
                                System.err.println("Предупреждение: пропущено некорректное значение: " + part);
                            }
                        }
                    }
                }
            }
        }

        return numbers;
    }

    public static int minMoves(List<Integer> nums) {
        int[] arr = nums.stream().mapToInt(Integer::intValue).toArray();
        Arrays.sort(arr);
        int median = arr[arr.length / 2];

        int moves = 0;
        for (int num : arr) {
            moves += Math.abs(num - median);
        }

        return moves;
    }
}