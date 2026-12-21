package org.firstinspires.ftc.teamcode;/*package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@TeleOp
public class FlyFlyTuneCopyPasta extends OpMode {
    public DcMotorEx flywheelMotor;

    public double highVelocity = 1500;

    public double lowVelcity = 1000;

    double curTargetVelocity = highVelocity;
    double F = 0;
    double P =0;
    double I = 0;
    double D = 0;
    double[] stopSizes = { 10.0, 1.0, 0.1, 0.001};

    int stepIndex = 1;

    @Override
    public void init() {
        flywheelMotor = hardwareMap.get(DcMotorEx.class,"FWM");
        flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheelMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P,I,D,F);
        flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

    }


    @Override
    public void loop() {
        if (gamepad2.aWasPressed()){
            if (curTargetVelocity == highVelocity){
                curTargetVelocity = lowVelcity;
            } else { curTargetVelocity = highVelocity; }
        }

        if (gamepad2.bWasPressed()){
            stepIndex = (stepIndex + 1) % stopSizes.length;
        }

        if (gamepad2.dpadUpWasPressed()){
            P += stopSizes[stepIndex];
        }
        if (gamepad2.dpadDownWasPressed()){
            P -= stopSizes[stepIndex];
        }

        if (gamepad2.dpadRightWasPressed()){
            F += stopSizes[stepIndex];
        }
        if (gamepad2.dpadLeftWasPressed()){
            F -= stopSizes[stepIndex];
        }
        if (gamepad1.dpadUpWasPressed()){
            I += stopSizes[stepIndex];
        }
        if (gamepad1.dpadDownWasPressed()){
            I -= stopSizes[stepIndex];
        }
        if (gamepad1.dpadRightWasPressed()){
            D += stopSizes[stepIndex];
        }
        if (gamepad1.dpadLeftWasPressed()){
            D -= stopSizes[stepIndex];
        }

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P,I,D,F);
        flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        flywheelMotor.setVelocity(curTargetVelocity);

        double curVelocity = flywheelMotor.getVelocity();
        double error = curTargetVelocity = curVelocity;

        telemetry.addData("Hit Target Value", curTargetVelocity);
        telemetry.addData("Current Velocity", "%.2f",curVelocity);
        telemetry.addData("Error","%.2f",error);
        telemetry.addLine("-------------------");
        telemetry.addData("Tuning P","%.4f (D-Pad U/D)");
        telemetry.addData("Tuning F","%.4f (D-Pad R/L)");

    }
}

 */
