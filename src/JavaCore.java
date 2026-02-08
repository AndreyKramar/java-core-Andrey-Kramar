public class JavaCore {
    public static void main(String[] args) {
        System.out.println("Задача 1: Арифметические операции");
        int a = 2;
        int b = 9;
        System.out.println("Сумма: " + (a + b));
        System.out.println("Разность: " + (a - b));
        System.out.println("Произведение: " + (a * b));
        System.out.println("Целочисленное деление: " + (a / b));
        System.out.println("Остаток от деления: " + (a % b));
        System.out.println();

        System.out.println("Задача 2: Инкремент и декремент");
        int x = 7;
        int y = x++;
        System.out.println("Код:");
        System.out.println("x: " + x);
        System.out.println("y: " + y);

        x = 7;
        y = ++x;
        System.out.println("Изменённый код:");
        System.out.println("x: " + x);
        System.out.println("y: " + y);
        System.out.println();

        System.out.println("Задача 3: Сравнение чисел");
        int s = 5;
        int z = 5;
        System.out.println(s > z);
        System.out.println(s == z);
        System.out.println(s != z);
        System.out.println();

        System.out.println("Задача 4: Логические операторы");
        int age = 18;
        boolean hasTicket = true;
        System.out.println("Возраст: " + age + ", Билет: " + hasTicket);

        if (age >= 18 && hasTicket) {
            System.out.println("Проход разрешён");
        } else {
            System.out.println("Проход запрещён");
        }
        System.out.println();

        System.out.println("Задача 5: Проверка числа");
        int number = 7;
        System.out.println("Число: " + number);

        if (number > 0) {
            System.out.println("Положительное");
        } else if (number < 0) {
            System.out.println("Отрицательное");
        } else {
            System.out.println("Ноль");
        }
        System.out.println();

        System.out.println("Задача 6: Тернарный оператор");
        int n = -5;
        int absN = (n >= 0) ? n : -n;
        System.out.println("n: " + n);
        System.out.println("absN: " + absN);
        System.out.println();

        System.out.println("Задача 7: switch — календарь");
        int month = 3;
        System.out.println("Номер месяца: " + month);

        switch (month) {
            case 1:
                System.out.println("Январь");
                break;
            case 2:
                System.out.println("Февраль");
                break;
            case 3:
                System.out.println("Март");
                break;
            case 4:
                System.out.println("Апрель");
                break;
            case 5:
                System.out.println("Май");
                break;
            case 6:
                System.out.println("Июнь");
                break;
            case 7:
                System.out.println("Июль");
                break;
            case 8:
                System.out.println("Август");
                break;
            case 9:
                System.out.println("Сентябрь");
                break;
            case 10:
                System.out.println("Октябрь");
                break;
            case 11:
                System.out.println("Ноябрь");
                break;
            case 12:
                System.out.println("Декабрь");
                break;
            default:
                System.out.println("Некорректный день");
        }
    }
}
