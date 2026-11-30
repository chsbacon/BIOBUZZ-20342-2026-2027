package org.firstinspires.ftc.teamcode.TeleOp;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.MecanumDrive;

@TeleOp
public class PossiblyRealTeleOp extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {

        MecanumDrive drive = new MecanumDrive(hardwareMap, new Pose2d(0,0,0));
        /*FakeIntake intake = new FakeIntake(hardwareMap);
        FakeTransfer transfer = new FakeTransfer(hardwareMap);
        FakeLaunch launch = new FakeLaunch(hardwareMap);*/
        Subsystems subsystems = new Subsystems(hardwareMap);

        double headingOffset = 0;

        waitForStart();

        while (opModeIsActive()) {
            drive.updatePoseEstimate();
            Pose2d pose = drive.localizer.getPose();
            double currentHeading = pose.heading.toDouble() - headingOffset;

            if (gamepad1.touchpad || gamepad1.options) {
                headingOffset = pose.heading.toDouble();
            }

            double speedMultiplier = gamepad1.right_trigger > 0.2 ? 0.4 : 1.0;

            double forwardInput = -gamepad1.left_stick_y * speedMultiplier;
            double strafeInput = -gamepad1.left_stick_x * speedMultiplier;
            double rotationalInput = -gamepad1.right_stick_x * speedMultiplier;

            Vector2d input = new Vector2d(forwardInput, strafeInput);
            double magnitude = Math.hypot(input.x, input.y);
            double angle = Math.atan2(input.y, input.x) - currentHeading;
            Vector2d fieldOrientedInput = new Vector2d(
                    magnitude * Math.cos(angle),
                    magnitude * Math.sin(angle)
            );

            drive.setDrivePowers(new PoseVelocity2d(fieldOrientedInput, rotationalInput));

            /*intake.update(gamepad1.x, gamepad1.a);
            transfer.update(gamepad1.right_bumper, gamepad1.left_bumper);
            launch.update(gamepad1.y, gamepad1.b);*/

            subsystems.updateI(gamepad1.x, gamepad1.a);
            //subsystems.updateT(gamepad1.right_bumper, gamepad1.left_bumper);
            //subsystems.updateL(gamepad1.y, gamepad1.b);
            subsystems.updateServo(telemetry);

            telemetry.addData("Heading (deg)", "%.1f", Math.toDegrees(currentHeading));
            telemetry.addData("Slow Mode", speedMultiplier < 1.0 ? "ON" : "OFF");
            telemetry.addData("Intake Power", subsystems.getIntakePower());
            telemetry.addData("Left Servo Power", subsystems.getServoLeftPower());
            telemetry.addData("Right Servo Power", subsystems.getServoRightPower());
            /*telemetry.addData("Transfer Power", subsystems.getTransferPower());
            telemetry.addData("Launch Power", subsystems.getLaunchPower());*/
            telemetry.update();
        }
    }
}
