package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.mechanisms.MechMechDrive;


@Autonomous()
public class auto extends LinearOpMode {
    private MechMechDrive drive = null;
    private Intakey intake = null;
    private ElapsedTime runTime = null;

    public void runOpMode(){
        drive = new MechMechDrive(hardwareMap);
        runTime = new ElapsedTime();

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        waitForStart();

        runTime.reset();

//Phase 1: Move forward
        while (opModeIsActive() && (runTime.seconds() < 1.0)) {
            drive.drive(-0.25, 0.0, 0.0);
            telemetry.addData("Number of Seconds in Phase 1", runTime.seconds());
            telemetry.update();
        }

        //reset after Phase 1
        drive.drive(0.0, -0.559, 0.0);
        sleep(1000);
        runTime.reset();
        drive.drive(0.25, 0.0, 0.0);
        sleep(500);
        runTime.reset();

    }//closes loop

//further along stop auto too, remember
}//closes class


