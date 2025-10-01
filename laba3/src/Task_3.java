import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Scanner;

public class Task_3 {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<String> animals = new ArrayList<String>();
        animals.add("Шиншилла");
        animals.add("Крокодил");
        animals.add("Лев");
        animals.add("Медведь");
        animals.add("Слон");

        System.out.println("Сегодня в зоопарке можно увидеть кормления "
                + animals.size() + "-ти животных.\nЭто будут:");
        for (String animal : animals)
            System.out.println(animal);
        System.out.println("Расписание кормления:");
        ArrayList<Integer> indFeeding = new ArrayList<Integer>();
        indFeeding.add(1);
        indFeeding.add(4);
        indFeeding.add(0);
        indFeeding.add(2);
        indFeeding.add(3);

        for (int i = 0; i <= 4; i++)
            System.out.println((i + 9) + ":00 - " + animals.get(indFeeding.get(i)));

        getCommands(animals);
    }

    public static void getCommands(ArrayList<String> animals) {
        while (true) {
            System.out.println("Список доступных команд: \n1 - Показать список всех животных в зоопарке." +
                    "\n2 - Добавить животное в список. \n3 - Удалить животное из списка. \n4 - Очистить список" +
                    "\n5 - Проверить, есть ли в зоопарке указанное пользователем животное." +
                    "\nEnter - завершить программу(два раза)");
            String input = scanner.nextLine().trim(); // trim удаляет пробелы по краям
            if (input.isEmpty()) {
                System.out.println("Программа завершена.");
                scanner.close();
                return; // Выход из бесконечного цикла while
            }

            try { // если убрать try/catch, а пользователь введёт не цифру, то программа упадёт,
                // так-как будет пытаться конвертировать символ(не цифру) в тип данных Int,
                // а конвертировать нужно, потому что сканер у меня принимает строку
                int answer = Integer.parseInt(input);
                switch (answer) {
                    case 1:
                        getAllAnimals(animals);
                        break;
                    case 2:
                        addAnimal(animals);
                        break;
                    case 3:
                        removeAnimal(animals);
                        break;
                    case 4:
                        removeAllAnimal(animals);
                        break;
                    case 5:
                        searchAnimal(animals);
                        break;
                    default:
                        System.out.println("Упс... Такой команды не существует.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Пожалуйста, введите цифру от 1 до 5 или нажмите Enter для выхода.");
            }
        }
    }

    public static void getAllAnimals(ArrayList<String> animals) {
        int countAnimal = animals.size();
        if (countAnimal > 0) {
            System.out.println("В нашем зоопарке есть следующие животные:");
            for (String animal : animals)
                System.out.println(animal);
        }
        else
            System.out.println("В данный момент список животных пуст.");
    }

    public static void addAnimal(ArrayList<String> animals) {
        System.out.print("Укажите название животного, которое хотите добавить: ");
        String newAnimal = scanner.nextLine().trim();
        if (animals.contains(newAnimal))
            System.out.println("Такое животное уже есть в нашем зоопарке");
        else {
            animals.add(newAnimal);
            System.out.println("Животное " + newAnimal + "успешно добавлено!");
        }
    }

    public static void removeAnimal(ArrayList<String> animals) {
        System.out.print("Укажите название животного, которое хотите удалить из списка: ");
        String oldAnimal = scanner.nextLine().trim();
        if (animals.contains(oldAnimal)) {
            animals.remove(oldAnimal);
            System.out.println("Животное " + oldAnimal + " удалено из списка.");
        } else
            System.out.println("В нашем зоопарке нету животного с таким названием.");
    }

    public static void removeAllAnimal(ArrayList<String> animals) {
        int countAnimal = animals.size();
        if (countAnimal > 0) {
            animals.removeAll(animals);
            System.out.println("Все животные удалены из списка!");
        }
    }

    public static void searchAnimal(ArrayList<String> animals) {
        System.out.print("Укажите название животного, которое хотите найти: ");
        String animal = scanner.nextLine().trim();
        System.out.println(animals.contains(animal) ?
                "Такое животное есть в нашем зоопарке." : "Увы, у нас нету такого животного.");
    }
}
