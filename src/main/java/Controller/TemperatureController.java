package Controller;

import Model.Temperature;
import Model.TemperatureModel;

public class TemperatureController {

    private final TemperatureModel model;

    public TemperatureController(TemperatureModel model) {
        this.model = model;
    }

    public void updateTemperature(String input, boolean isCelsius) {

        try {
            float value = Float.parseFloat(input);

            Temperature.Unit unit = isCelsius
                    ? Temperature.Unit.CELSIUS
                    : Temperature.Unit.FAHRENHEIT;

            Temperature temperature = new Temperature(value, unit);

            model.setTemperature(temperature);

        } catch (NumberFormatException e) {
            // Notify view separately (not via model)
            System.out.println("Invalid input.");
        }
    }
}

