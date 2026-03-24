package task2;

import java.io.*;
import java.util.*;

/**
 * Задание 2: Положение точки относительно окружности
 * Определяет, лежит ли точка внутри, снаружи или на окружности
 */
public class PointPosition {

    public static void main(String[] args) {
        // Проверяем аргументы командной строки
        if (args.length < 2) {
            System.err.println("Ошибка: необходимо передать два пути к файлам");
            System.err.println("Пример: java task2.PointPosition circle.txt points.txt");
            System.exit(1);
        }

        String circleFile = args[0];
        String pointsFile = args[1];

        try {
            // Читаем параметры окружности
            Circle circle = readCircle(circleFile);

            // Читаем точки и определяем их положение
            List<Point> points = readPoints(pointsFile);

            for (Point point : points) {
                int position = circle.getPointPosition(point);
                System.out.println(position);
            }

        } catch (FileNotFoundException e) {
            System.err.println("Ошибка: файл не найден - " + e.getMessage());
            System.exit(1);
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
            System.exit(1);
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: некорректный формат числа");
            System.exit(1);
        }
    }

    /**
     * Читает параметры окружности из файла
     * Формат: x_center y_center radius
     */
    private static Circle readCircle(String filename) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line = reader.readLine();
            if (line == null) {
                throw new IOException("Файл с окружностью пуст");
            }

            String[] parts = line.trim().split("\\s+");
            if (parts.length < 3) {
                throw new IOException("Некорректный формат файла с окружностью");
            }

            double x = Double.parseDouble(parts[0]);
            double y = Double.parseDouble(parts[1]);
            double r = Double.parseDouble(parts[2]);

            return new Circle(x, y, r);
        }
    }

    /**
     * Читает точки из файла
     */
    private static List<Point> readPoints(String filename) throws IOException {
        List<Point> points = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split("\\s+");
                    if (parts.length >= 2) {
                        double x = Double.parseDouble(parts[0]);
                        double y = Double.parseDouble(parts[1]);
                        points.add(new Point(x, y));
                    }
                }
            }
        }

        return points;
    }

    /**
     * Класс, представляющий точку
     */
    static class Point {
        double x, y;

        Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    /**
     * Класс, представляющий окружность
     */
    static class Circle {
        double x, y, r;

        Circle(double x, double y, double r) {
            this.x = x;
            this.y = y;
            this.r = r;
        }

        /**
         * Определяет положение точки относительно окружности
         * @return 0 - на окружности, 1 - внутри, 2 - снаружи
         */
        int getPointPosition(Point p) {
            double dx = p.x - x;
            double dy = p.y - y;
            double distanceSquared = dx * dx + dy * dy;
            double radiusSquared = r * r;

            double epsilon = 1e-9; // для сравнения вещественных чисел

            if (Math.abs(distanceSquared - radiusSquared) < epsilon) {
                return 0; // на окружности
            } else if (distanceSquared < radiusSquared) {
                return 1; // внутри
            } else {
                return 2; // снаружи
            }
        }
    }
}