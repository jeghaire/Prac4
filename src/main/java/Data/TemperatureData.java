/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Data;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.Date;
import java.text.SimpleDateFormat;

/**
 *
 * @author 7COM1026
 */
public class TemperatureData {

    private float temperature;
    private boolean isCelsius;
    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        pcs.addPropertyChangeListener(listener);
    }

    public float getTemperature() {
        return temperature;
    }

    public void setTemperature(String temperature, boolean isCelsius) {

//        System.out.println("Temperature is " + temperature);
        float oldTemp = this.temperature;
        this.isCelsius = isCelsius;
        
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

    @Override
    public String toString() {        
        Date now = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yy HH:mm");
        String timeStamp = sdf.format(now);
        
        String unit = isCelsius ? "C" : "F";

        double feverThreshold = isCelsius ? 37.2 : 99.0;
        double lowThreshold = isCelsius ? 36.0 : 97.0;
        
        String status;
        
        if (temperature > feverThreshold) {
            status = "Your temperature is too high, you should see a doctor.";
        } else if (temperature < lowThreshold) {
            status = "Your temperature is too low, you should see a doctor."; 
        } else {
            status = "Your temperature is okay";
        }

        return "At " + timeStamp + ", your temperature was " + temperature + "°" + unit + " - " + status;
    }

}
