package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.mechanisms.MechMechDrive;

public class MechFieldOrientatedOpmode extends OpMode {
    MechMechDrive drive = null;
    double forward, strafe, rotate;

    @Override
    public void init() {
        drive = new MechMechDrive(hardwareMap);
    }

    @Override
    public void loop() {
        forward = gamepad1.right_stick_y;
        strafe = gamepad1.right_stick_x;
        rotate = -gamepad1.left_stick_x;
        //change if a driver wants it to be changed

        drive.drive(forward, strafe, rotate);
    }
}