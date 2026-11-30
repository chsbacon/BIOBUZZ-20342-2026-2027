package org.firstinspires.ftc.teamcode.TeleOp;

import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;
import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.FORWARD;
import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.REVERSE;

import com.acmerobotics.roadrunner.Pose2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.MecanumDrive;

@TeleOp(name = "FakeTeleOp")
public class FakeTeleOp extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {

        MecanumDrive drive = new MecanumDrive(hardwareMap, new Pose2d(0, 0, 0));
        FakeIntake intake = new FakeIntake(hardwareMap);
        FakeTransfer transfer = new FakeTransfer(hardwareMap);
        FakeLaunch launch = new FakeLaunch(hardwareMap);

        DcMotorEx leftFront, leftBack, rightBack, rightFront;

        leftFront = hardwareMap.get(DcMotorEx.class, "leftFront");
        leftBack = hardwareMap.get(DcMotorEx.class, "leftBack");
        rightBack = hardwareMap.get(DcMotorEx.class, "rightBack");
        rightFront = hardwareMap.get(DcMotorEx.class, "rightFront");

        leftBack.setDirection(FORWARD);
        leftFront.setDirection(FORWARD);
        rightFront.setDirection(REVERSE);
        rightBack.setDirection(REVERSE);

        leftBack.setZeroPowerBehavior(BRAKE);
        leftFront.setZeroPowerBehavior(BRAKE);
        rightFront.setZeroPowerBehavior(BRAKE);
        rightBack.setZeroPowerBehavior(BRAKE);

        waitForStart();

        while(opModeIsActive()){
            double max;

            double xInput = -gamepad1.left_stick_x;
            double yInput = -gamepad1.left_stick_y;
            double rotationalInput = gamepad1.right_stick_x;

            double leftFrontPower, leftBackPower, rightFrontPower, rightBackPower;

            leftFrontPower = yInput + xInput + rotationalInput;
            rightFrontPower = yInput - xInput - rotationalInput;
            leftBackPower = yInput - xInput + rotationalInput;
            rightBackPower = yInput + xInput - rotationalInput;

            max = Math.max(Math.abs(leftFrontPower), Math.abs(rightFrontPower));
            max = Math.max(max, Math.abs(leftBackPower));
            max = Math.max(max, Math.abs(rightBackPower));

            if (max > 1.0) {
                leftFrontPower /= max;
                rightFrontPower /= max;
                leftBackPower /= max;
                rightBackPower /= max;
            }

            leftFront.setPower(leftFrontPower);
            leftBack.setPower(leftBackPower);
            rightFront.setPower(rightFrontPower);
            rightBack.setPower(rightBackPower);

            intake.update(gamepad1.x, gamepad1.a);
            transfer.update(gamepad1.right_bumper, gamepad1.left_bumper);
            launch.update(gamepad1.y, gamepad1.b);

            telemetry.addData("xInput yInput", "%4.2f, %4.2f", xInput, yInput);
            telemetry.addData("Front Left/Right", "%4.2f, %4.2f", leftFrontPower, rightFrontPower);
            telemetry.addData("Back  Left/Right", "%4.2f, %4.2f", leftBackPower, rightBackPower);
            telemetry.addData("Intake Power", intake.getPower());
            telemetry.addData("Transfer Power", transfer.getPower());
            telemetry.addData("Launch Power", launch.getPower());
            telemetry.update();
        }
    }
}
