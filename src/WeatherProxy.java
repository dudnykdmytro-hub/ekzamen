public class WeatherProxy implements WeatherSource {
    private RealWeatherStation realStation;
    private String cachedData;
    private long lastUpdate;
    private static final long CACHE_DURATION = 3000;

    public WeatherProxy(RealWeatherStation station) {
        this.realStation = station;
    }

    @Override
    public String getWeatherData() {
        long currentTime = System.currentTimeMillis();

        if (cachedData == null || (currentTime - lastUpdate) > CACHE_DURATION) {
            System.out.println("[Proxy] Кеш порожній або застарів. Звертаємось до станції...");
            cachedData = realStation.getWeatherData();
            lastUpdate = currentTime;
        } else {
            System.out.println("[Proxy] Дані актуальні. Повертаємо з кешу.");
        }
        return cachedData;
    }

    @Override
    public void registerObserver(Observer o) {
        realStation.registerObserver(o);
    }

    @Override
    public void notifyObservers() {
        realStation.notifyObservers();
    }
}