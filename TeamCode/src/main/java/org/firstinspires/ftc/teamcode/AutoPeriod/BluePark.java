package org.firstinspires.ftc.teamcode.AutoPeriod;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.MecanumDrive;

@Autonomous
public class BluePark extends LinearOpMode {

    public void runOpMode() throws InterruptedException {

            Pose2d beginPose = new Pose2d(62, 60, Math.toRadians(-90));
            MecanumDrive drive = new MecanumDrive(hardwareMap, beginPose);
            waitForStart();
            Actions.runBlocking(
                    drive.actionBuilder(beginPose)
                            .setTangent(Math.toRadians(180))
                            .splineToSplineHeading(new Pose2d(45, 58, Math.toRadians(-90)), Math.toRadians(180))
                            .build());
    }
}
