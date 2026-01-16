public class WeatherApp implements Observer {
    private String appName;

    public WeatherApp(String name) {
        this.appName = name;
    }

    @Override
    public void update(String weatherData) {
        System.out.println("[" + appName + "] Відображення на екрані: " + weatherData);
    }
}