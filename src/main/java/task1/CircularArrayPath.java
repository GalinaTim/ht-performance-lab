package task1;

/**
 * Задание 1: Круговой массив
 * Выводит путь, двигаясь интервалом длины m по круговому массиву от 1 до n
 */
public class CircularArrayPath {

    public static void main(String[] args) {
        // Проверяем аргументы командной строки
        if (args.length < 2) {
            System.err.println("Ошибка: необходимо передать два аргумента: n и m");
            System.err.println("Пример: java task1.CircularArrayPath 5 4");
            System.exit(1);
        }

        try {
            int n = Integer.parseInt(args[0]);
            int m = Integer.parseInt(args[1]);

            if (n <= 0 || m <= 0) {
                System.err.println("Ошибка: n и m должны быть положительными числами");
                System.exit(1);
            }

            String result = findPath(n, m);
            System.out.println(result);

        } catch (NumberFormatException e) {
            System.err.println("Ошибка: аргументы должны быть целыми числами");
            System.exit(1);
        }
    }

    /**
     * Находит путь по круговому массиву
     * @param n размер массива (числа от 1 до n)
     * @param m длина интервала
     * @return строка с путём
     */
    public static String findPath(int n, int m) {
        StringBuilder path = new StringBuilder();
        int current = 1; // начинаем с первого элемента

        do {
            path.append(current); // добавляем начальный элемент интервала
            // Перемещаемся на m-1 шагов вперёд (интервал длины m)
            current = ((current - 1 + m - 1) % n) + 1;
        } while (current != 1); // продолжаем, пока не вернёмся к первому элементу

        return path.toString();
    }
}