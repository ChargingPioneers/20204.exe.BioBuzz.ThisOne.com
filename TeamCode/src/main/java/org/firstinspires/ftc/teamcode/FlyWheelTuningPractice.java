package org.firstinspires.ftc.teamcode;/*package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@TeleOp
public class FlyWheelTuningPractice extends OpMode {

    public DcMotorEx flywheelMotor;
    public double highVelocity = 900;
    public double lowVelocity = 700;

    double curTargetVelocity = highVelocity;


  double F = 0;
  double P = 0;
  double [] stopSizes = { 10.0, 1.0, 0.1, 0.001};
  int stepIndex = 1;

@Override
public void init() {
    flywheelMotor = hardwareMap.get(DcMotorEx.class, "FWM");
    flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    flywheelMotor.setDirection(DcMotorSimple.Direction.REVERSE);

    PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
    flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);


}

@Override
public void loop() {
    if (gamepad2.aWasPressed()) {
    }
}
}

 */