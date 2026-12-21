package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.mechanisms.MechMechDrive;
//Forward More
@Autonomous
public class TeenyTinyForwardyAuto extends LinearOpMode {

    private MechMechDrive drive = null;

    private Intakey intake = null;

    private ElapsedTime runTime = null;

    public void runOpMode() {

        drive = new MechMechDrive(hardwareMap);
        runTime = new ElapsedTime();

        waitForStart();

        runTime.reset();

        while (opModeIsActive() && (runTime.seconds() < 1.0)) {
            drive.drive(-.15, 0.0, 0.0);
            sleep(1500);
        }


    }


}
