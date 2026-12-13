package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp
public class FlywheelPIDF extends LinearOpMode {
    @Override
    public void runOpMode() {
        DcMotorEx launchMotor = hardwareMap.get(DcMotorEx.class, "launchMotor");
        launchMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.a) {
                launchMotor.setPower(1.0);
            } else {
                launchMotor.setPower(0.0);
            }
            telemetry.addData("Current Velocity", launchMotor.getVelocity());
            telemetry.update();
        }
    }
}
