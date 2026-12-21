package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Gatey {

        private DcMotor gate = null;

        double transferPower = 1.0;

        public Gatey(HardwareMap hardwareMap) {
            gate = hardwareMap.get(DcMotor.class, "gate");
            gate.setDirection(DcMotorSimple.Direction.FORWARD);

        }

        public void runT(double i) {
            gate.setPower(i);
        }

        public void reverse() {
            gate.setPower(-.5);
        }

        public void stop() {
            gate.setPower(0);
        }
    }


