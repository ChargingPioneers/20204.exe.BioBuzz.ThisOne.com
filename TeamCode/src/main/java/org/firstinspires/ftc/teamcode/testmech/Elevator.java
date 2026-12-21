package org.firstinspires.ftc.teamcode.testmech;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
public class Elevator {

    private DcMotor transfer = null;

    double transferPower = 1.0;

    public Elevator(HardwareMap hardwareMap){
        transfer = hardwareMap.get(DcMotor.class, "transfer");
        transfer.setDirection(DcMotorSimple.Direction.FORWARD);

    }
    public void runT(double i){
        transfer.setPower(i);
    }
    public void reverse(){
        transfer.setPower(-.5);
    }
    public void stop(){
        transfer.setPower(0);
    }











}
