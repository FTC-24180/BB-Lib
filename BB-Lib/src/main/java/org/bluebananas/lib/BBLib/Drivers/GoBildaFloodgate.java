package org.bluebananas.lib.BBLib.Drivers;

import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.AnalogInputController;
import com.qualcomm.robotcore.hardware.configuration.annotations.AnalogSensorType;
import com.qualcomm.robotcore.hardware.configuration.annotations.DeviceProperties;

@DeviceProperties(
        name = "goBILDA Floodgate Power Switch V2",
        description = "goBILDA Floodgate MOSFET Switch with 80A Current Sensing",
        xmlTag = "GoBildaFloodgateV2"
)
@AnalogSensorType
@SuppressWarnings("UnusedDeclaration") // This is a library file
public class GoBildaFloodgate extends AnalogInput {

    private static final double AMPS_PER_VOLT = 80.0 / 3.3;

    /**
     * Standard SDK reflection constructor.
     */
    public GoBildaFloodgate(AnalogInputController controller, int channel) {
        super(controller, channel);
    }

    /**
     * Gets the real-time calculated current draw passing through the Floodgate switch.
     *
     * @return Current throughput measured in Amperes.
     */
    public double getAmps() {
        return super.getVoltage() * AMPS_PER_VOLT;
    }

    /**
     * Returns the 0V to 3.3V analog data signal carrying the current measurement.
     * <p>
     * <b>CRITICAL CONTEXT NOTE:</b> This method returns the raw sensor <i>signal</i> voltage
     * from the Floodgate internal logic board (where 0.0V = 0A and 3.3V = 80A). This does
     * <b>NOT</b> represent the robot's main 12V battery rail/system voltage.
     * </p>
     *
     * @return The raw internal signaling voltage (0.0V to 3.3V).
     * @see #getAmps()
     */
    @Override
    public double getVoltage() {
        return super.getVoltage();
    }
}
