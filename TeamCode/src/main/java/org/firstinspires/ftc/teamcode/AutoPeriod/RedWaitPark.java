package org.firstinspires.ftc.teamcode.AutoPeriod;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.MecanumDrive;

@Autonomous
public class RedWaitPark extends LinearOpMode {

    public void runOpMode() throws InterruptedException {

            Pose2d beginPose = new Pose2d(60, 12, Math.toRadians(180));
            MecanumDrive drive = new MecanumDrive(hardwareMap, beginPose);
            DcMotorEx launchMotor = hardwareMap.get(DcMotorEx.class, "launchMotor");
            DcMotorEx intakeMotor = hardwareMap.get(DcMotorEx.class, "intakeMotor");
            DcMotorEx transferMotor = hardwareMap.get(DcMotorEx.class, "transferMotor");
            waitForStart();
            Actions.runBlocking(
                    drive.actionBuilder(beginPose)
                            .strafeTo(new Vector2d(38,12))
                            .stopAndAdd(() -> {
                                launchMotor.setPower(.55);
                                intakeMotor.setPower(1.0);
                            } )
                            .waitSeconds(4)
                            .stopAndAdd(() -> {
                                transferMotor.setPower(1.0);
                            } )
                            .waitSeconds(.5)
                            .stopAndAdd(() -> {
                                transferMotor.setPower(0.0);
                            } )
                            .waitSeconds(.5)
                            .stopAndAdd(() -> {
                                transferMotor.setPower(1.0);
                            } )
                            .waitSeconds(.5)
                            .stopAndAdd(() -> {
                                transferMotor.setPower(0.0);
                            } )
                            .waitSeconds(.5)
                            .stopAndAdd(() -> {
                                transferMotor.setPower(1.0);
                            } )
                            .waitSeconds(.5)
                            .stopAndAdd(() -> {
                                transferMotor.setPower(0.0);
                            } )
                            .waitSeconds(.5)
                            .stopAndAdd(() -> {
                                transferMotor.setPower(1.0);
                            } )
                            .stopAndAdd(() -> {
                                launchMotor.setPower(0.0);
                                intakeMotor.setPower(0.0);
                                transferMotor.setPower(0.0);
                            } )
                            .waitSeconds(.5)
                            .setTangent(Math.toRadians(90))
                            .strafeToLinearHeading(new Vector2d(45, 55), Math.toRadians(90))
                            .build());
    }
}
