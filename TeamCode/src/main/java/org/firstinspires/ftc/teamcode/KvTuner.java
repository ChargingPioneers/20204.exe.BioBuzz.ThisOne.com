package org.firstinspires.ftc.teamcode;/*package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.Outakey;
@TeleOp
//feedforward
public class KvTuner extends OpMode {

    Outakey outtake = new Outakey();



    public static double kv = 0;

    public double ks = 0;
    public double goalRPM = 1140;

    double[] increments = {0.000001, 0.00001, 0.0001, 0.001, 0.01};
    int incermentIdx = 3; //start at 0.001
    @Override
    public void init(){
        outtake.init(hardwareMap);
    }

    @Override
    public void loop() {

        if (gamepad1.dpadRightWasPressed() && incermentIdx < 4) {
            incermentIdx++;
        }else if(gamepad1.dpadLeftWasPressed() && incermentIdx > 0){
            incermentIdx--;
        }
        double currentStep = increments[incermentIdx];


        if(gamepad1.dpadUpWasPressed()) {
            kv += currentStep;
        }
        if (gamepad1.dpadDownWasPressed()){
            kv -= currentStep;
        }
            double power = (kv * goalRPM) + ks;
        outtake.setMotorPower(power);

        if (gamepad1.a){
            goalRPM =1140;
        } else if (gamepad1.b) {
            goalRPM = 1139;
        }


        outtake.setMotorPower(kv);
        telemetry.addData("Step","%.6f",currentStep);
        telemetry.addData("kV", "%.6f",kv);
        telemetry.addData("RPM", outtake.getRPM());
        telemetry.addData("Ticks per sec", outtake.getTicksPerSec());



    }

}

 */
