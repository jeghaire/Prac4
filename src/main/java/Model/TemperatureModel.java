package Model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class TemperatureModel {

    private Temperature temperature;
    private final PropertyChangeSupport pcs = new PropertyChangeSupport(this);

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        pcs.addPropertyChangeListener(listener);
    }

    public Temperature getTemperature() {
        return temperature;
    }

    public void setTemperature(Temperature newTemperature) {
        Temperature oldTemperature = this.temperature;
        this.temperature = newTemperature;

        pcs.firePropertyChange("temperature", oldTemperature, newTemperature);
    }
}

