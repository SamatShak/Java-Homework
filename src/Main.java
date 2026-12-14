import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel();

        Room r1 = new Room(101, "Стандарт", 2, 500000, true);
        Room r2 = new Room(102, "Люкс", 4, 1500000, true);
        Room r3 = new Room(103, "Стандарт", 3, 600000, false);
        Room r4 = new Room(104, "Эконом", 1, 300000, true);
        Room r5 = new Room(105, "Люкс", 2, 1200000, true);

        hotel.add(r1);
        hotel.add(r2);
        hotel.add(r3);
        hotel.add(r4);
        hotel.add(r5);

        System.out.println("Все комнаты: " + hotel.getAll());

        Optional<Room> found = hotel.findByNumber(102);
        System.out.println("Нашли 102: " + found.get());

        System.out.println("Удаляем 104: " + hotel.remove(104));

        System.out.println("Свободные для 2 гостей: " + hotel.freeNumbersFor(2));

        Map<String, List<Room>> grouped = hotel.groupByType();
        System.out.println("Группировка по типу: " + grouped);

        System.out.println("\nПроверка ошибок");

        try {
            Room badRoom = new Room(-5, "Стандарт", 2, 5000, true);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка конструктора: " + e.getMessage());
        }

        try {
            Room duplicate = new Room(101, "Другой", 1, 1000, true);
            hotel.add(duplicate);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка добавления: " + e.getMessage());
        }
    }
}