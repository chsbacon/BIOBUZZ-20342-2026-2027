package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class FakeLaunch {

    private DcMotorEx launchMotor;
    private double launchPower;
    private boolean launchDebounce = false;

    public FakeLaunch(HardwareMap hardwareMap) {
        launchMotor = hardwareMap.get(DcMotorEx.class, "launchMotor");
    }

    public void update(boolean buttonY, boolean buttonB) {

        if(!buttonB && !buttonY) {
            launchDebounce = false;
        }

        if(launchPower < 1.0 && buttonB && !launchDebounce) {
            launchPower += 0.025;
            launchDebounce = true;
        }

        if(launchPower > 0.0 && buttonY && !launchDebounce) {
            launchPower -= 0.025;
            launchDebounce = true;
        }

        launchMotor.setPower(launchPower);
    }
    public double getPower() {
        return launchPower;
    }
}
