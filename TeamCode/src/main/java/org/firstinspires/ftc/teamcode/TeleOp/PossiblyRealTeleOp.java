package org.firstinspires.ftc.teamcode.TeleOp;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.MecanumDrive;

@TeleOp
public class PossiblyRealTeleOp extends LinearOpMode {
    private static final Vector2d shootSpotBlue1 = new Vector2d(-38, 12);
    private static final Vector2d shootSpotBlue2 = new Vector2d(38, 12);
    private static final Vector2d shootSpotRed1 = new Vector2d(36, 24);
    private static final Vector2d shootSpotRed2 = new Vector2d(36, 24);
    private static final double shootRightSideHeading = Math.toRadians(0);
    private static final double shootBLeftSideHeading = Math.toRadians(180);

    @Override
    public void runOpMode() throws InterruptedException {

        MecanumDrive drive = new MecanumDrive(hardwareMap, new Pose2d(0,0,0));
        /*FakeIntake intake = new FakeIntake(hardwareMap);
        FakeTransfer transfer = new FakeTransfer(hardwareMap);
        FakeLaunch launch = new FakeLaunch(hardwareMap);*/
        Subsystems subsystems = new Subsystems(hardwareMap);
        Action alignAction = null;

        double headingOffset = 0;

        waitForStart();

        while (opModeIsActive()) {
            drive.updatePoseEstimate();
            Pose2d pose = drive.localizer.getPose();
            if (gamepad1.start || gamepad1.options) {
                headingOffset = pose.heading.toDouble();
            }

            double currentHeading = pose.heading.toDouble() - headingOffset;

            double speedMultiplier = gamepad1.right_trigger > 0.2 ? 0.4 : 1.0;

            boolean sticksMoved = Math.abs(gamepad1.left_stick_y) > 0.1 ||
                                  Math.abs(gamepad1.left_stick_x) > 0.1 ||
                                  Math.abs(gamepad1.right_stick_x) > 0.1;


            if (gamepad1.x && alignAction == null && !sticksMoved) {
                double distToSpot0 = pose.position.minus(shootSpotBlue1).norm();
                double distToSpot1 = pose.position.minus(shootSpotBlue2).norm();

                Vector2d targetSpot;
                double targetHeading;

                if (distToSpot0 <= distToSpot1) {
                    targetSpot = shootSpotBlue1;
                    targetHeading = shootRightSideHeading;
                } else {
                    targetSpot = shootSpotBlue2;
                    targetHeading = shootBLeftSideHeading;
                }

                alignAction = drive.actionBuilder(pose)
                        .strafeToLinearHeading(targetSpot, targetHeading)
                        .build();
            } else if (sticksMoved) {
                alignAction = null;
            }

            if (alignAction != null) {
                if (!alignAction.run(new TelemetryPacket())) {
                    alignAction = null;
                }
            } else {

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
            }

            /*intake.update(gamepad1.x, gamepad1.a);
            transfer.update(gamepad1.right_bumper, gamepad1.left_bumper);
            launch.update(gamepad1.y, gamepad1.b);*/

            //subsystems.updateTele(gamepad2.right_bumper, gamepad2.left_bumper, gamepad2.right_stick_y);
            subsystems.updateTransfer(gamepad2.left_bumper, gamepad2.left_stick_y);
            subsystems.updateIntake(gamepad2.right_stick_y);
            subsystems.updateLaunch(gamepad2.right_bumper);
            //subsystems.updateT(gamepad1.right_bumper, gamepad1.left_bumper);
            //subsystems.updateTL(gamepad2.a);
            //subsystems.updateServo(telemetry);

            telemetry.addData("Heading (deg)", "%.1f", Math.toDegrees(currentHeading));
            telemetry.addData("Slow Mode", speedMultiplier < 1.0 ? "ON" : "OFF");
            telemetry.addData("Intake Power", subsystems.getIntakePower());
            //telemetry.addData("Left Servo Power", subsystems.getServoLeftPower());
            //telemetry.addData("Right Servo Power", subsystems.getServoRightPower());
            telemetry.addData("Transfer Power", subsystems.getTransferPower());
            telemetry.addData("Launch Velocity", subsystems.getLaunchPower());
            telemetry.addData("At Velocity", subsystems.checkVelocity());
            telemetry.update();
        }
    }
}
