package Model;

public class Temperature {
    private final float value;
    private final Unit unit;

    public Temperature(float value, Unit unit) {
        this.value = value;
        this.unit = unit;
    }

    public float getValue() {
        return value;
    }

    public Unit getUnit() {
        return unit;
    }

    public boolean isFever() {
        if (unit == Unit.CELSIUS) {
            return value > 37.2f;
        } else {
            return value > 99.0f;
        }
    }

    public boolean isLow() {
        if (unit == Unit.CELSIUS) {
            return value < 36.0f;
        } else {
            return value < 97.0f;
        }
    }

    public enum Unit {
        CELSIUS, FAHRENHEIT
    }
}
