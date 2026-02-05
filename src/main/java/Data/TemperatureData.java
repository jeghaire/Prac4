/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Data;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/**
 *
 * @author 7COM1026
 */
public class TemperatureData {

    private float temperature;
    private boolean celsius = true;
    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        pcs.addPropertyChangeListener(listener);
    }

    public float getTemperature() {
        return temperature;
    }

    public void setTemperature(String temperature) {

        System.out.println("Temperature is " + temperature);
        float oldTemp = this.temperature;

        try {
            this.temperature = Float.parseFloat(temperature);

            // Fire property change for temperature
            pcs.firePropertyChange("temperature", oldTemp, this.temperature);

            // Fire property change for feedback
            pcs.firePropertyChange("feedback", "", toString());

        } catch (NumberFormatException e) {
            pcs.firePropertyChange("feedback", "", "Invalid temperature entry: " + temperature);
        }
    }

    public String toString() {
        if (this.temperature > 37.9) {
            return "Temperature: " + temperature + "°C - You should see a doctor";
        } else {
            return "Temperature: " + temperature + "°C - You are ok";
        }
    }
}
