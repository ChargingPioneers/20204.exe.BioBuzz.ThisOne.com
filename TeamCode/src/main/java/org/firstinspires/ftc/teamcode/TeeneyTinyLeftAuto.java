package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.mechanisms.MechMechDrive;

@Autonomous
public class TeeneyTinyLeftAuto extends LinearOpMode {
// Shift to the left more
    private MechMechDrive drive = null;
    private Intakey intake = null;
    private ElapsedTime runTime = null;

    public void runOpMode() {
        drive = new MechMechDrive(hardwareMap);
        runTime = new ElapsedTime();

        waitForStart();

        runTime.reset();

        while (opModeIsActive() && (runTime.seconds() < 1.0)) {
            drive.drive(-.125,  0.0, 0.0);

        }

        drive.drive(0.0, -0.65, 0.0);
        sleep(1500);
        runTime.reset();
    }


}
