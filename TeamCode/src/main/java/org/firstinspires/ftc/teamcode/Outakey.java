package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

public class Outakey {


    private DcMotorEx outtake = null;

    private double encoderCPM  = 28;

   // private double kV, kS, kP;

    double F = 15.965; // I got -14.695
    double P = 120.6; // - .6

    double velocity = 1180;

    public Outakey(HardwareMap hardwareMap) {
        outtake = hardwareMap.get(DcMotorEx.class, "Outake");
        outtake.setDirection(DcMotorSimple.Direction.FORWARD);
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(120.6, 0, 0, 15.965);
        outtake.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
    }




    public double getTicksPerSec(){
        return outtake.getVelocity();
    }
    public double getRPM(){
        return ((getTicksPerSec()/encoderCPM) * 60);
    }

    public void run() {
        outtake.setVelocity(velocity);
    }
    public void stop() {
        outtake.setPower(0);
    }
//motor get velocity, velocity get RPM, Velcotity and backspin = arc,

    public void init(HardwareMap hardwareMap) {
        //Same as above for Ks tunning
    }

}
