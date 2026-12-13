package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class FakeTransfer {

    private DcMotorEx transferMotor;
    private double transferPower;
    private boolean transferDebounce;

    public FakeTransfer(HardwareMap hardwareMap) {
        transferMotor = hardwareMap.get(DcMotorEx.class, "transferMotor");
    }

    public void update(boolean buttonRB, boolean buttonLB) {

        if(!buttonRB && !buttonLB) {
            transferDebounce = false;
        }

        if(transferPower < 1.0 && buttonRB && !transferDebounce) {
            transferPower += 0.05;
            transferDebounce = true;
        }

        if(transferPower > 0.0 && buttonLB && !transferDebounce) {
            transferPower -= 0.05;
            transferDebounce = true;
        }

        transferMotor.setPower(transferPower);
    }
    public double getPower() {
        return transferPower;
    }
}

