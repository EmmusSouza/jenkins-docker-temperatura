package br.edu.temperatura;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConversorTest {

    @Test
    void congelamentoDaAgua() {
        assertEquals(0.0, Conversor.fahrenheitParaCelsius(32), 0.001);
        assertEquals(32.0, Conversor.celsiusParaFahrenheit(0), 0.001);
    }

    @Test
    void ebulicaoDaAgua() {
        assertEquals(100.0, Conversor.fahrenheitParaCelsius(212), 0.001);
        assertEquals(212.0, Conversor.celsiusParaFahrenheit(100), 0.001);
    }

    @Test
    void valorNegativoIgualNosDoisSistemas() {
        assertEquals(-40.0, Conversor.fahrenheitParaCelsius(-40), 0.001);
        assertEquals(-40.0, Conversor.celsiusParaFahrenheit(-40), 0.001);
    }
}
