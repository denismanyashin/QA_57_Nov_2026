public class Main {
    //  1. Создайте метод printThreeWords(), который при вызове должен отпечатать в столбец
    //  три слова: Orange, Banana, Apple
    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    //  2. Создайте метод checkSumSign(), в теле которого объявите две int переменные a и b,
    //  и инициализируйте их любыми значениями, которыми захотите.
    //  Далее метод должен просуммировать эти переменные, и если их сумма больше или равна 0,
    //  то вывести в консоль сообщение “Сумма положительная”, в противном случае - “Сумма отрицательная”;
    public static void checkSumSign() {
        int a = -19;
        int b = 34;

        if (a + b >= 0) {
            System.out.println("The sum is positive");
        }
        else {
            System.out.println("The sum is negative");
        }
    }

    //  3. Создайте метод printColor() в теле которого задайте int переменную value и
    //  инициализируйте ее любым значением. Если value меньше 0 (0 включительно),
    //  то в консоль метод должен вывести сообщение “Красный”, если лежит в пределах от 0
    //  (0 исключительно) до 100 (100 включительно), то “Желтый”, если больше 100
    //  (100 исключительно) - “Зеленый”;
    public static void printColor() {
        int value = 23;

        if (value <= 0) {
            System.out.println("Red");
        }
        else if (value <= 100) {
            System.out.println("Yellow");
        }
        else {
            System.out.println("Green");
        }
    }

    //  4. Создайте метод compareNumbers(), в теле которого объявите две int переменные a и b,
    //  и инициализируйте их любыми значениями, которыми захотите.
    //  Если a больше или равно b, то необходимо вывести в консоль сообщение “a >= b”,
    //  в противном случае “a < b”;
    public static void compareNumbers() {
        int a = 23;
        int b = 29;

        if (a >= b) {
            System.out.println("a >= b");
        }
        else {
            System.out.println("a < b");
        }
    }

    //  5. Напишите метод, принимающий на вход два целых числа и проверяющий,
    //  что их сумма лежит в пределах от 10 до 20 (включительно),
    //  если да – вернуть true, в противном случае – false.
    public static boolean sumBetween10and20(int a, int b) {
        return (a + b >= 10 && a + b <= 20);
    }

    //  6. Напишите метод, которому в качестве параметра передается целое число,
    //  метод должен напечатать в консоль, положительное ли число передали или отрицательное.
    //  Замечание: ноль считаем положительным числом.
    public static void printSign(int a) {
        if (a >= 0) {
            System.out.println("Positive");
        }
        else {
            System.out.println("Negative");
        }
    }

    //  7. Напишите метод, которому в качестве параметра передается целое число.
    //  Метод должен вернуть true, если число отрицательное, и вернуть false если положительное.
    //  Замечание: ноль считаем положительным числом.
    public static boolean isNegative(int a) {
        return a < 0;
    }

    //  8. Напишите метод, которому в качестве аргументов передается строка и число,
    //  метод должен отпечатать в консоль указанную строку, указанное количество раз;
    public static void printStringNTimes(String string, int n) {
        for (int i = 0; i < n; i++) {
            System.out.println(string);
        }
    }

    //  9. Напишите метод, который определяет, является ли год високосным,
    //  и возвращает boolean (високосный - true, не високосный - false).
    //  Каждый 4-й год является високосным, кроме каждого 100-го,
    //  при этом каждый 400-й – високосный.
    public static boolean isLeapYear(int year) {
        return ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0);
    }

    //  10. Задать целочисленный массив, состоящий из элементов 0 и 1.
    //  Например: [ 1, 1, 0, 0, 1, 0, 1, 1, 0, 0 ].
    //  С помощью цикла и условия заменить 0 на 1, 1 на 0;
    public static void inverseArrayValuesDemo() {
        int[] array = new int[] {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i] == 0) {
                array[i] = 1;
            }
            else {
                array[i] = 0;
            }
        }

        System.out.println();
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    //  11. Задать пустой целочисленный массив длиной 100.
    //  С помощью цикла заполнить его значениями 1 2 3 4 5 6 7 8 ... 100;
    public static void first100IntegersArrayDemo() {
        int[] array = new int[100];
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
        }

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }


    //  12. Задать массив [ 1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1 ] пройти по нему циклом,
    //  и числа меньшие 6 умножить на 2;
    public static void doubleArrayValuesLessThan6Demo() {
        int[] array = new int[] {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i] < 6) {
                array[i] *= 2;
            }
        }

        System.out.println();
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    //  13. Создать квадратный двумерный целочисленный массив (количество строк и столбцов одинаковое),
    //  и с помощью цикла(-ов) заполнить его диагональные элементы единицами
    //  (можно только одну из диагоналей, если обе сложно).
    //  Определить элементы одной из диагоналей можно по следующему принципу:
    //  индексы таких элементов равны, то есть [0][0], [1][1], [2][2], ..., [n][n];
    public static void fillMatrixDiagonalsWith1sDemo(int size) {
        int[][] matrix = new int[size][size];
        for (int row = 0; row < size; row++) {
            matrix[row][row] = 1;
            matrix[row][size - row - 1] = 1;
        }

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                System.out.print(matrix[row][column] + " ");
            }
            System.out.println();
        }
    }

    //  14. Написать метод, принимающий на вход два аргумента: len и initialValue,
    //  и возвращающий одномерный массив типа int длиной len,
    //  каждая ячейка которого равна initialValue.
    public static int[] initializeArray(int len, int initVal) {
        int[] array = new int[len];
        for (int i = 0; i < len; i++)
            array[i] = initVal;
        return array;
    }

    public static void main(String[] args) {

        System.out.println("1.");
        printThreeWords();
        System.out.println();

        System.out.println("2.");
        checkSumSign();
        System.out.println();

        System.out.println("3.");
        printColor();
        System.out.println();

        System.out.println("4.");
        compareNumbers();
        System.out.println();

        System.out.println("5.");
        System.out.println(sumBetween10and20(16, 5));
        System.out.println();

        System.out.println("6.");
        printSign(-29);
        System.out.println();

        System.out.println("7.");
        System.out.println(isNegative(5));
        System.out.println();

        System.out.println("8.");
        printStringNTimes("Hello", 4);
        System.out.println();

        System.out.println("9.");
        System.out.println(isLeapYear(1296));
        System.out.println();

        System.out.println("10.");
        inverseArrayValuesDemo();
        System.out.println();

        System.out.println("11.");
        first100IntegersArrayDemo();
        System.out.println();

        System.out.println("12.");
        doubleArrayValuesLessThan6Demo();
        System.out.println();

        System.out.println("13.");
        fillMatrixDiagonalsWith1sDemo(10);
        System.out.println();

        System.out.println("14.");
        int[] array = initializeArray(6, 4);
        for (int i = 0; i < array.length; i++)
            System.out.print(array[i] + " ");
        System.out.println();
    }
}
