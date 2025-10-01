import java.util.ArrayList;

public class Task_2 {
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

        for(int i = 0; i <= 4; i++)
            System.out.println((i+9) + ":00 - " + animals.get(indFeeding.get(i)));

    }
}
