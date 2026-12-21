package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.mechanisms.MechMechDrive;

public class Intakey {

    private DcMotor intake = null;

    double intakePower = 1.0;

    public Intakey (HardwareMap hardwareMap){
        intake = hardwareMap.get(DcMotor.class, "intake");
        intake.setDirection(DcMotorSimple.Direction.FORWARD);

    }
    public void run(double i){
        intake.setPower(i);
    }
    public void reverse(){
        intake.setPower(-.5);
    }
    public void stop(){
        intake.setPower(0);
    }


    @Autonomous()
    public static class AutoSlide extends LinearOpMode {
        private MechMechDrive drive = null;
        private Intakey intake = null;
        private ElapsedTime runTime = null;

        public void runOpMode() {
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
        }
    }
}
