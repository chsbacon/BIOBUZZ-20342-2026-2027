package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Subsystems {
    private DcMotorEx intakeMotor;
    private CRServo leftIntakeServo;
    //private CRServo rightIntakeServo;
    private DcMotorEx launchMotor;
    private DcMotorEx transferMotor;
    private Servo launchServo;
    private NormalizedColorSensor colorSensor;

    private double launchPower = 0.0;
    private double transferPower = 0.0;
    private boolean transferDebounce;

    private double intakePower = 0.0;
    private double targetVelocity;
   // private boolean intakeDebounce = false;

    public enum DetectedColor {
        RNECTAR,
        POLLEN,
        BNECTAR,
        UNKNOWN
    }

    public Subsystems(HardwareMap hardwareMap) {
        intakeMotor = hardwareMap.get(DcMotorEx.class, "intakeMotor");
       // leftIntakeServo = hardwareMap.get(CRServo.class, "leftIntakeServo");
        // rightIntakeServo = hardwareMap.get(CRServo.class, "rightIntakeServo");
        transferMotor = hardwareMap.get(DcMotorEx.class, "transferMotor");
        launchMotor = hardwareMap.get(DcMotorEx.class, "launchMotor");
        launchMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        double F = 32767.0/1920;
        double P = .1 * F;
        double I = .1 * P;
        double D = 0.0;
        launchMotor.setVelocityPIDFCoefficients(P, I, D, F);
        targetVelocity = .5*1920;
        /*launchServo = hardwareMap.get(Servo.class, "launchServo");
        colorSensor = hardwareMap.get(NormalizedColorSensor.class, "colorSensor");
        colorSensor.setGain(8);*/
    }

    /*public void updateIT(boolean RB, boolean LB ) {
        if (RB && !LB) {
            intakePower = 0.8;
            transferPower = 0.5;

        }
        else if (LB && !RB) {
            intakePower = -0.8;
            transferPower = -0.5;

        } else {
            intakePower = 0.0;
            transferPower = 0.0;
        }

        intakeMotor.setPower(intakePower);
        transferMotor.setPower(transferPower);
    }

    public void updateTL(boolean buttonA) {

        if (buttonA) {
            launchPower = .7;
            transferPower = 0.5;
        } else {
            launchPower = 0.0;
            transferPower = 0.0;
            intakePower = 0.0;
        }

        launchMotor.setPower(launchPower);
        transferMotor.setPower(transferPower);

    }*/

    public void updateAuto(boolean L, boolean I) {
        if (L) {
            launchPower = .6;
            transferPower = 0.5;
        } else if (I) {
            //leftIntakeServo.setPower(1.0);
            intakePower = 0.8;
            transferPower = 0.5;
        } else {
            launchPower = 0.0;
            transferPower = 0.0;
            intakePower = 0.0;
        }
    }
    /*public void updateTele(boolean launch, boolean transfer, double joystick) {

        if (launch) {
            launchPower = targetVelocity;
            if (transfer) {
                transferPower = 0.4;
                intakePower = 1.0;
            }
        }
        else if (joystick < -.3) {
            leftIntakeServo.setPower(-1.0);
            intakePower = 0.8;
            transferPower = 0.35;
        }
        else if (joystick > .3) {
            leftIntakeServo.setPower(1.0);
            intakePower = -0.8;
            transferPower = -0.15;
        } else {
            leftIntakeServo.setPower(0.0);
            launchPower = 0.0;
            transferPower = 0.0;
            intakePower = 0.0;
        }
        launchMotor.setVelocity(launchPower);
        transferMotor.setPower(transferPower);
        intakeMotor.setPower(intakePower);
    }*/

    public void updateTransfer(boolean LB, double leftJoystick) {
        if (LB) {
            transferPower = 0.25;
            intakePower = 1.0;
        }
        else if (leftJoystick < -.3) {
            transferPower = 0.3;
        } else if (leftJoystick > .3) {
            transferPower = -0.25;
        } else {
            transferPower = 0.0;
            intakePower = 0.0;
        }
        transferMotor.setPower(transferPower);
        intakeMotor.setPower(intakePower);

    }

    public void updateLaunch(boolean RB) {
        if (RB) {
            launchPower = .55;
        } else {
            launchPower = 0.0;
        }
        launchMotor.setPower(launchPower);
    }

    public void updateIntake(double rightJoystick) {
        if (rightJoystick > .3) {
            intakePower = -0.4;
        } else if (rightJoystick < -.3) {
            intakePower = 0.7;
        } else {
            intakePower = 0.0;
        }
        intakeMotor.setPower(intakePower);
    }

    public DetectedColor getDetectedColor(Telemetry telemetry) {
        NormalizedRGBA colors = colorSensor.getNormalizedColors();
        if (colors.alpha < 0.01f) return DetectedColor.UNKNOWN;

        float normRed = colors.red / colors.alpha;
        float normGreen = colors.green / colors.alpha;
        float normBlue = colors.blue / colors.alpha;

        if (telemetry != null) {
            telemetry.addData("RGB", "%.2f, %.2f, %.2f", normRed, normGreen, normBlue);
        }
        if (normRed > 0.35 && normGreen < 0.3 && normBlue < 0.3) {
            return DetectedColor.RNECTAR;
        }
        if (normRed > 0.35 && normGreen > 0.35 && normBlue < 0.25) {
            return DetectedColor.POLLEN;
        }
        if (normRed < 0.2 && normGreen < 0.5 && normBlue > 0.5) {
            return DetectedColor.BNECTAR;
        }
        return DetectedColor.UNKNOWN;
    }

    public void updateServo(Telemetry telemetry) {
        if (getDetectedColor(telemetry) == DetectedColor.BNECTAR || getDetectedColor(telemetry) == DetectedColor.RNECTAR) {
            launchServo.setPosition(0.25);
        } else if (getDetectedColor(telemetry) == DetectedColor.POLLEN) {
            launchServo.setPosition(0.75);
        }
    }

    public double getTransferPower() {
        return transferPower;
    }
    public double getLaunchPower() {
        return launchMotor.getVelocity();
    }

    public boolean checkVelocity() {
        if (launchMotor.getVelocity() >= targetVelocity) {
            return true;
        } else {
            return false;
        }
    }
    public double getIntakePower() {
        return intakePower;
    }

}
