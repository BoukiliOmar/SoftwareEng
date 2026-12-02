import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TemperatureRegulatorTest {

    @Test
    void currentBelowTargetMinusTol_shouldReturnHeat() {
        TemperatureRegulator regulator = new TemperatureRegulator();
        TemperatureRegulator.Action result = regulator.compute(19.0, 20.0);
        assertEquals(TemperatureRegulator.Action.HEAT, result, "19.0 with target 20.0 should return HEAT");
    }

    @Test
    void currentAboveTargetPlusTol_shouldReturnCool() {
        TemperatureRegulator regulator = new TemperatureRegulator();
        TemperatureRegulator.Action result = regulator.compute(21.0, 20.0);
        assertEquals(TemperatureRegulator.Action.COOL, result, "21.0 with target 20.0 should return COOL");
    }

    @Test
    void currentEqualsTarget_shouldReturnStandby() {
        TemperatureRegulator regulator = new TemperatureRegulator();
        TemperatureRegulator.Action result = regulator.compute(20.0, 20.0);
        assertEquals(TemperatureRegulator.Action.STANDBY, result, "20.0 with target 20.0 should return STANDBY");
    }

    @Test
    void currentAtLowerBoundary_shouldReturnStandby() {
        TemperatureRegulator regulator = new TemperatureRegulator();
        TemperatureRegulator.Action result = regulator.compute(19.5, 20.0);
        assertEquals(TemperatureRegulator.Action.STANDBY, result, "19.5 with target 20.0 should return STANDBY");
    }

    @Test
    void currentAtUpperBoundary_shouldReturnStandby() {
        TemperatureRegulator regulator = new TemperatureRegulator();
        TemperatureRegulator.Action result = regulator.compute(20.5, 20.0);
        assertEquals(TemperatureRegulator.Action.STANDBY, result, "20.5 with target 20.0 should return STANDBY");
    }
}