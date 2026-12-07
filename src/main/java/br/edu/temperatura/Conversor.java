package br.edu.temperatura;

public final class Conversor {

    private Conversor() {}

    /** Fahrenheit -> Celsius: C = (F - 32) * 5/9 */
    public static double fahrenheitParaCelsius(double f) {
        return (f - 32) * 5.0 / 9.0;
    }

    /** Celsius -> Fahrenheit: F = C * 9/5 + 32 */
    public static double celsiusParaFahrenheit(double c) {
        return c * 9.0 / 5.0 + 32;
    }
}
