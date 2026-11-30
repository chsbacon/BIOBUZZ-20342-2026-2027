package org.firstinspires.ftc.teamcode.AutoPeriod;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.MecanumDrive;

@Autonomous
public class ImmLaunchRed extends LinearOpMode {

    public void runOpMode() throws InterruptedException {

            Pose2d beginPose = new Pose2d(60, -13, Math.toRadians(180));
            MecanumDrive drive = new MecanumDrive(hardwareMap, beginPose);
            //DcMotorEx launchMotor = hardwareMap.get(DcMotorEx.class, "launchMotor");
            waitForStart();
            Actions.runBlocking(
                    drive.actionBuilder(beginPose)
                            .strafeTo(new Vector2d(40,-13))
                            //.afterDisp(0, () -> launchMotor.setPower(1))
                            .waitSeconds(3)
                            //.afterDisp(0, () -> launchMotor.setPower(0))
                            .setTangent(Math.toRadians(-90))
                            .splineToSplineHeading(new Pose2d(0,-40,Math.toRadians(90)), Math.toRadians(180))
                            .splineToSplineHeading(new Pose2d(-30,-60,Math.toRadians(90)),Math.toRadians(180))
                            .build());
    }
}
