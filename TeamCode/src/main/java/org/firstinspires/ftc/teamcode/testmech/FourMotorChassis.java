package org.firstinspires.ftc.teamcode.testmech;

import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class FourMotorChassis {

    private DcMotor frontLeft = null;
    private DcMotor frontRight = null;
    private DcMotor backLeft = null;
    private DcMotor backRight = null;

    public FourMotorChassis(HardwareMap hardwareMap){

        frontLeft = hardwareMap.get(DcMotor.class,  "frontLeft");
        frontRight = hardwareMap.get(DcMotor.class,  "frontRight");
        backLeft = hardwareMap.get(DcMotor.class,  "backLeft");
        backRight = hardwareMap.get(DcMotor.class,  "backRight");

        frontLeft.setDirection(DcMotor.Direction.FORWARD);
        frontRight.setDirection(DcMotor.Direction.REVERSE);
        backLeft.setDirection(DcMotor.Direction.FORWARD);
        backRight.setDirection(DcMotor.Direction.REVERSE);

        frontLeft.setZeroPowerBehavior(BRAKE);
        frontRight.setZeroPowerBehavior(BRAKE);
        backLeft.setZeroPowerBehavior(BRAKE);
        backRight.setZeroPowerBehavior(BRAKE);
    }

    private void setPowers(double fl, double fr, double bl, double br){
        double maxSpeed = 1.0;
        maxSpeed = Math.max(maxSpeed, Math.abs(fl));
        maxSpeed = Math.max(maxSpeed, Math.abs(fr));
        maxSpeed = Math.max(maxSpeed, Math.abs(bl));
        maxSpeed = Math.max(maxSpeed, Math.abs(br));

        fl /= maxSpeed;
        fr /= maxSpeed;
        bl /= maxSpeed;
        br /= maxSpeed;

        frontLeft.setPower(fl);
        frontRight.setPower(fr);
        backLeft.setPower(bl);
        backRight.setPower(br);
    }

}
