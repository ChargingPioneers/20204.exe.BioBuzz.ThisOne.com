package org.firstinspires.ftc.teamcode.testmech;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@TeleOp
public class FlyWheelTuner extends OpMode {
    public DcMotorEx outtake;

    public double highVelocity = 1150; // Originally was 900'
    // - Gavin

    public double lowVelcity = 1600;

    double curTargetVelocity = highVelocity;
    double F = 14.695; // I got -14.695
    double P = 0.6; //increase p lower f.
    double[] stepSizes = { 10.0, 1.0, 0.1, 0.001};

    int stepIndex = 1;

    PIDFCoefficients pidfCoefficients;

    @Override
    public void init() {
        outtake = hardwareMap.get(DcMotorEx.class,"Outake");
        outtake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        outtake.setDirection(DcMotorSimple.Direction.FORWARD);

        pidfCoefficients = new PIDFCoefficients(120.6,0,0,15.965);
        outtake.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

    }


    @Override
    public void loop() {
        if (gamepad1.aWasPressed()){
            if (curTargetVelocity == highVelocity){
                curTargetVelocity = lowVelcity;
            } else { curTargetVelocity = highVelocity; }
        }

        if (gamepad1.bWasPressed()){
            stepIndex = (stepIndex + 1) % stepSizes.length;
        }

        if (gamepad1.dpadUpWasPressed()){
            P += stepSizes[stepIndex];
        }
        if (gamepad1.dpadDownWasPressed()){
            P -= stepSizes[stepIndex];
        }

        if (gamepad1.dpadRightWasPressed()){
            F += stepSizes[stepIndex];
        }
        if (gamepad1.dpadLeftWasPressed()){
            F -= stepSizes[stepIndex];
        }

        pidfCoefficients = new PIDFCoefficients(120.6,0,0,15.965);
        outtake.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        outtake.setVelocity(curTargetVelocity);

        double curVelocity = outtake.getVelocity();
        double error = curTargetVelocity - curVelocity;

        telemetry.addData("Target Velocity", curTargetVelocity);
        telemetry.addData("Current Velocity", "%.2f",curVelocity);
        telemetry.addData("Error","%.2f",error);
        telemetry.addLine("--------------------------");
        telemetry.addData("Tuning P",P);
        telemetry.addData("Tuning F",F);
        telemetry.addData("Step Size", "%.4f (B-Button", stepSizes[stepIndex]);
        telemetry.addLine("--------------------------");
        telemetry.addData("a button pressed", gamepad1.a);


    }
}


