package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.MechMechDrive;
import org.firstinspires.ftc.teamcode.testmech.Elevator;


@TeleOp()
public class TauhTeleOp extends OpMode {
    MechMechDrive drive = null;
    double forward, strafe, rotate;
    private Intakey intake = null;
    private Elevator transfer = null;

    private Gatey gate = null;

    private Outakey outtake = null;




    //TeleOP with the rookies
    @Override
    public void init() {
        drive = new MechMechDrive(hardwareMap);
        intake = new Intakey(hardwareMap);
        transfer = new Elevator(hardwareMap);
        gate = new Gatey(hardwareMap);
        outtake = new Outakey(hardwareMap);

    }

    @Override

public void loop () {
        forward = gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        //change if a driver wants it to be changed
        drive.drive(forward, strafe, rotate);

        if (gamepad1.a) {
            intake.run(1);
        }

        if (gamepad1.b) {
            intake.stop();
            gate.stop();
        }
        if (gamepad1.dpad_down){
            intake.reverse();
            transfer.reverse();
        }
        if (gamepad2.a){
            transfer.runT(1.0);
        }
        if (gamepad2.b){
            transfer.stop();
        }
        if (gamepad1.y) {
            gate.runT(1.0);
        }
            if (gamepad2.right_bumper) {
                //outtake.runT(1.0);
                outtake.run(); //best rpm is 1138 - 1140
            }
        if (gamepad2.left_bumper) {
            outtake.stop();

        }


        }


        }































