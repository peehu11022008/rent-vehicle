import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class VehicleManager<T extends Vehicle> {

    private List<T> vehicles = new ArrayList<>();

    public void addVehicle(T vehicle) { vehicles.add(vehicle); }

    public List<T> getAllVehicles() { return vehicles; }

    public List<T> getAvailable() {
        return vehicles.stream()
            .filter(Vehicle::isAvailable)
            .collect(Collectors.toList());
    }

    public T findByPlate(String plate) {
        return vehicles.stream()
            .filter(v -> v.getLicensePlate().equalsIgnoreCase(plate))
            .findFirst()
            .orElse(null);
    }

    public <S extends T> List<S> getByType(Class<S> type) {
        return vehicles.stream()
            .filter(type::isInstance)
            .map(type::cast)
            .collect(Collectors.toList());
    }
}