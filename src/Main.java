public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Створюємо основні компоненти
        RealWeatherStation realStation = new RealWeatherStation();
        WeatherProxy proxy = new WeatherProxy(realStation);

        // Підписуємо клієнтів через Proxy
        proxy.registerObserver(new WeatherApp("iPhone App"));
        proxy.registerObserver(new WeatherApp("Android App"));

        // 1. Станція оновлює дані -> Спрацьовує Observer
        realStation.setData("Хмарно, +18°C");

        // 2. Отримання даних через Proxy (Кешування)
        System.out.println("\nЗапит 1:");
        proxy.getWeatherData();

        System.out.println("\nЗапит 2 (відразу після першого):");
        proxy.getWeatherData();

        System.out.println("\nЧекаємо 4 секунди...");
        Thread.sleep(4000);
        System.out.println("\nЗапит 3 (кеш застарів):");
        proxy.getWeatherData();
    }
}