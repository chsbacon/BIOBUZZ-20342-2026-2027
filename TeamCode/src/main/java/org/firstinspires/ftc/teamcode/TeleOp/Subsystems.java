package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Subsystems {
    private DcMotorEx intakeMotor;
    private CRServo leftIntakeServo;
    private CRServo rightIntakeServo;
    private DcMotorEx launchMotor;
    private DcMotorEx transferMotor;
    private Servo launchServo;
    private NormalizedColorSensor colorSensor;

    private double launchPower;
    private boolean launchDebounce = false;

    private double transferPower;
    private boolean transferDebounce;

    private double intakePower = 0.0;
    private boolean intakeDebounce = false;

    public enum DetectedColor{
        RNECTAR,
        POLLEN,
        BNECTAR,
        UNKNOWN
    }

    public Subsystems(HardwareMap hardwareMap) {
        intakeMotor = hardwareMap.get(DcMotorEx.class, "intakeMotor");
        leftIntakeServo = hardwareMap.get(CRServo.class, "leftIntakeServo");
        rightIntakeServo = hardwareMap.get(CRServo.class, "rightIntakeServo");
        //launchMotor = hardwareMap.get(DcMotorEx.class, "launchMotor");
        //transferMotor = hardwareMap.get(DcMotorEx.class, "transferMotor");
        launchServo = hardwareMap.get(Servo.class, "launchServo");
        colorSensor = hardwareMap.get(NormalizedColorSensor.class, "colorSensor");
        colorSensor.setGain(8);
    }

    public void updateI(boolean buttonX, boolean buttonA) {
        if (!buttonX && !buttonA) {
            intakeDebounce = false;
        }
        if (intakePower < 1.0 && buttonX && !intakeDebounce) {
            intakePower = Math.min(1.0, intakePower + 0.1);
            intakeDebounce = true;
        }
        if (intakePower > 0.0 && buttonA && !intakeDebounce) {
            intakePower = Math.max(0.0, intakePower - 0.1);
            intakeDebounce = true;
        }

        if (intakePower != 0.0) {
            leftIntakeServo.setPower(-1.0);
            rightIntakeServo.setPower(1.0);
        } else {
            leftIntakeServo.setPower(0.0);
            rightIntakeServo.setPower(0.0);
        }

        intakeMotor.setPower(intakePower);
        /*leftIntakeServo.setPower(-1.0);
        rightIntakeServo.setPower(1.0);*/
    }

    public void updateL(boolean buttonY, boolean buttonB) {

        if(!buttonB && !buttonY) {
            launchDebounce = false;
        }

        if(launchPower < 1.0 && buttonB && !launchDebounce) {
            launchPower += 0.1;
            launchDebounce = true;
        }

        if(launchPower > 0.0 && buttonY && !launchDebounce) {
            launchPower -= 0.1;
            launchDebounce = true;
        }

        launchMotor.setPower(launchPower);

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
    public void updateT(boolean buttonRB, boolean buttonLB) {

        if(!buttonRB && !buttonLB) {
            transferDebounce = false;
        }

        if(transferPower < 1.0 && buttonRB && !transferDebounce) {
            transferPower += 0.1;
            transferDebounce = true;
        }

        if(transferPower > 0.0 && buttonLB && !transferDebounce) {
            transferPower -= 0.1;
            transferDebounce = true;
        }

        transferMotor.setPower(transferPower);
    }
    public double getTransferPower() {
        return transferPower;
    }
    public double getLaunchPower() {
        return launchPower;
    }

    public double getIntakePower() {
        return intakePower;
    }

    public double getServoLeftPower() {
        return leftIntakeServo.getPower();
    }

    public double getServoRightPower() {
        return rightIntakeServo.getPower();
    }
}
