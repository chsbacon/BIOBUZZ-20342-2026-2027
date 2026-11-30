package org.firstinspires.ftc.teamcode.AutoPeriod;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.MecanumDrive;

@Autonomous
public class LaunchGarden extends LinearOpMode {

    public void runOpMode() throws InterruptedException {

            Pose2d beginPose = new Pose2d(60, -13, Math.toRadians(180));
            MecanumDrive drive = new MecanumDrive(hardwareMap, beginPose);
            DcMotorEx intakeMotor = hardwareMap.get(DcMotorEx.class, "intakeMotor");
            CRServo leftIntakeServo = hardwareMap.get(CRServo.class, "leftIntakeServo");
            CRServo rightIntakeServo = hardwareMap.get(CRServo.class, "rightIntakeServo");
            waitForStart();
            Actions.runBlocking(
                    drive.actionBuilder(beginPose)
                            /*.strafeToLinearHeading(new Vector2d(56, -13), Math.toRadians(-90))
                            .afterDisp(0, () -> {
                                intakeMotor.setPower(0.6);
                                leftIntakeServo.setPower(1);
                                rightIntakeServo.setPower(1);
                            })
                            .setTangent(Math.toRadians(-90))
                            .splineToConstantHeading(new Vector2d(61, -61), Math.toRadians(-90))
                            .afterDisp(0, () -> {
                                intakeMotor.setPower(0);
                                leftIntakeServo.setPower(0);
                                rightIntakeServo.setPower(0);
                            })
                            .build());*/
                            .strafeTo(new Vector2d(40,-13))
                            //launch()
                            .waitSeconds(2)
                            //launchOff()
                            .setTangent(Math.toRadians(-90))
                            .splineToSplineHeading(new Pose2d(56,-60,Math.toRadians(0)),Math.toRadians(0))
                            .strafeTo(new Vector2d(66,-60))
                            .afterDisp(0, () -> {
                                intakeMotor.setPower(.8);
                                leftIntakeServo.setPower(-1);
                                rightIntakeServo.setPower(1);
                            })
                            .waitSeconds(2)
                            .afterDisp(0, () -> {
                                intakeMotor.setPower(0);
                                leftIntakeServo.setPower(0);
                                rightIntakeServo.setPower(0);
                            })
                            .setTangent(Math.toRadians(180))
                            .splineToSplineHeading(new Pose2d(0,-43,Math.toRadians(90)), Math.toRadians(180))
                            .splineToSplineHeading(new Pose2d(-40,-13,Math.toRadians(0)), Math.toRadians(90))
                            //launch()
                            .waitSeconds(2)
                            //launchOff()
                            .strafeTo(new Vector2d(-40,-60))
                            .build());
    }
}
