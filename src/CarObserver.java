import java.util.List;

public interface CarObserver {
    void actOnModelChange(List<Car> cars);
}
