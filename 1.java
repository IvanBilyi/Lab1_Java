import java.util.Random;

/**
 * -----------------------------------------------------------------------------------
 * Виконав: Білий Іван Віталійович
 * Студент групи: ІО-34
 *
 * Варіант завдання:
 *   C5 (2) - Дія з матрицею(ями): C = A + B
 *   C7 (0) - Тип елементів матриці: double
 *   C11 (3) - Дія з матрицею C: Обчислити суму найбільших елементів кожного рядка
 * -----------------------------------------------------------------------------------
 *
 * Клас MyMatrix, який створює випадкові матриці, додає їх,
 * знаходити суму найбільших елементів кожного рядка та виводить результат.
 */
class MyMatrix {

    /**
     * Виконавчий метод main, у якому я створюю дві випадкові матриці A і B,
     * обчислюю їх суму як матрицю C та знаходжу суму найбільших елементів
     * у кожному рядку матриці C.
     */
    public static void main(String[] args) {
        try {
            Random random = new Random();

            // Створення двох випадкових матриць A і B (3x3) зі значеннями від -10 до 10
            double[][] matrixA = generateMatrix(3, 3, -10, 10, random);
            double[][] matrixB = generateMatrix(3, 3, -10, 10, random);

            System.out.println("Матриця A:");
            printMatrix(matrixA);

            System.out.println("\nМатриця B:");
            printMatrix(matrixB);

            // Матриця C, яка є результатом додавання матриць A і B
            double[][] matrixC = addMatrices(matrixA, matrixB);

            System.out.println("\nРезультат додавання матриць (C = A + B):");
            printMatrix(matrixC);

            // Змінна sumOfMax, у якій зберігається сума найбільших елементів кожного рядка матриці C
            double sumOfMax = sumOfRowMaximums(matrixC);

            System.out.println("\nСума найбiльших елементiв кожного рядка матрицi C: " + sumOfMax);

        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Непередбачена помилка: " + e);
        }
    }

    /**
     * Метод generateMatrix, створює випадкову матрицю
     * заданого розміру зі значеннями у діапазоні [min; max].
     */
    public static double[][] generateMatrix(int rows, int cols, double min, double max, Random random) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("Розміри матриці повинні бути додатними!");
        }
        if (min >= max) {
            throw new IllegalArgumentException("Мінімальне значення має бути меншим за максимальне!");
        }

        double[][] matrix = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = min + (max - min) * random.nextDouble();
            }
        }
        return matrix;
    }

    /**
     * Метод addMatrices, який додає дві матриці однакового розміру
     * та повертає результат у вигляді нової матриці.
     */
    public static double[][] addMatrices(double[][] a, double[][] b) {
        if (a.length != b.length || a[0].length != b[0].length) {
            throw new IllegalArgumentException("Матриці мають різні розміри!");
        }

        int rows = a.length;
        int cols = a[0].length;
        double[][] result = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            if (a[i].length != cols || b[i].length != cols) {
                throw new IllegalArgumentException("Матриці є рваними (рядки різної довжини)!");
            }
            for (int j = 0; j < cols; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        return result;
    }

    /**
     * Метод sumOfRowMaximums, який знаходить найбільший елемент
     * у кожному рядку матриці та обчислює їх суму.
     */
    public static double sumOfRowMaximums(double[][] matrix) {
        double sum = 0.0;

        for (double[] row : matrix) {
            double max = row[0];
            for (double value : row) {
                if (value > max) {
                    max = value;
                }
            }
            sum += max;
        }

        return sum;
    }

    /**
     * Метод printMatrix, який виводить матрицю у вигляді таблиці.
     */
    public static void printMatrix(double[][] matrix) {
        for (double[] row : matrix) {
            for (double value : row) {
                System.out.printf("%8.2f", value);
            }
            System.out.println();
        }
    }
}
