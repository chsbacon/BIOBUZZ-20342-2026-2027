package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "launchTest")
public class LaunchTest extends LinearOpMode {

    public void runOpMode() throws InterruptedException {
        double launchPower = 0.0;
        DcMotorEx launchMotor;
        launchMotor = hardwareMap.get(DcMotorEx.class, "launchMotor");
        boolean launchDebounce = false;
        waitForStart();

        while (opModeIsActive()) {
            if (!gamepad1.a && !gamepad1.x) {
                launchDebounce = false;
            }
            if (launchPower < 1 && gamepad1.x && !launchDebounce) {
                launchPower = Math.min(1.0, launchPower + 0.1);
                launchDebounce = true;
            }
            if (launchPower > 0 && gamepad1.a && !launchDebounce) {
                launchPower = Math.max(0.0, launchPower - 0.1);
                launchDebounce = true;
            }
            launchMotor.setPower(launchPower);
        }
    }
}
