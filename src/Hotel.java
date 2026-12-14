import java.util.*;
import java.util.stream.Collectors;

public class Hotel {
    private final Map<Integer, Room> rooms = new HashMap<>();

    public void add(Room x) {
        if (rooms.containsKey(x.getNumber())) {
            throw new IllegalArgumentException("Комната с номером " + x.getNumber() + " уже существует!");
        }
        rooms.put(x.getNumber(), x);
    }

    public Optional<Room> findByNumber(int number) {
        return Optional.ofNullable(rooms.get(number));
    }

    public boolean remove(int number) {
        return rooms.remove(number) != null;
    }

    public List<Room> getAll() {
        return new ArrayList<>(rooms.values());
    }

    public List<Integer> freeNumbersFor(int guests) {
        return rooms.values().stream()
                .filter(Room::isFree)
                .filter(room -> room.getCapacity() >= guests)
                .sorted(Comparator.comparingLong(Room::getPricePerNightKopecks))
                .map(Room::getNumber)
                .collect(Collectors.toList());
    }

    public Map<String, List<Room>> groupByType() {
        return rooms.values().stream()
                .collect(Collectors.groupingBy(Room::getType));
    }
}