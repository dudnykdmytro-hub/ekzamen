import java.util.ArrayList;
import java.util.List;

public class RealWeatherStation implements WeatherSource {
    private List<Observer> observers = new ArrayList<>();
    private String lastData;

    // Метод для імітації зміни погоди
    public void setData(String data) {
        System.out.println("\n[Станція] Оновлення даних на: " + data);
        this.lastData = data;
        notifyObservers();
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(lastData);
        }
    }

    @Override
    public String getWeatherData() {
        System.out.println("[Станція] Запит до фізичних датчиків (складна операція)...");
        return lastData;
    }
}