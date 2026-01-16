interface WeatherSource {
    void registerObserver(Observer o);
    void notifyObservers();
    String getWeatherData();
}