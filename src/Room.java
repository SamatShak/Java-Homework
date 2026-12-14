import java.util.Objects;

public class Room {
    private final int number;
    private final String type;
    private final int capacity;
    private final long pricePerNightKopecks;
    private final boolean free;

    public Room(int number, String type, int capacity, long pricePerNightKopecks, boolean free) {

        if (number <= 0) throw new IllegalArgumentException("Номер комнаты должен быть больше 0");
        if (type == null || type.trim().isEmpty()) throw new IllegalArgumentException("Тип номера не может быть пустым");
        if (capacity < 1 || capacity > 6) throw new IllegalArgumentException("Вместимость должна быть от 1 до 6");
        if (pricePerNightKopecks <= 0) throw new IllegalArgumentException("Цена должна быть больше 0");

        this.number = number;
        this.type = type;
        this.capacity = capacity;
        this.pricePerNightKopecks = pricePerNightKopecks;
        this.free = free;
    }

    public int getNumber() { return number; }
    public String getType() { return type; }
    public int getCapacity() { return capacity; }
    public long getPricePerNightKopecks() { return pricePerNightKopecks; }
    public boolean isFree() { return free; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return number == room.number;
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }

    @Override
    public String toString() {
        return "Room{number=" + number + ", type='" + type + "', capacity=" + capacity + ", price=" + pricePerNightKopecks + ", free=" + free + "}";
    }
}