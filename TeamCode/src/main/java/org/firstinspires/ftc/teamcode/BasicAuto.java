package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Autonomous(name="Q1 Auto")
public class BasicAuto extends LinearOpMode {
    public MechanumDrive mechanumDrive = new MechanumDrive(this);

    public void initialize() {
        mechanumDrive.initMotors( DcMotorSimple.Direction.REVERSE,
                // Front right
                DcMotorSimple.Direction.FORWARD,
                // Back left
                DcMotorSimple.Direction.FORWARD,
                // Back right
                DcMotorSimple.Direction.REVERSE);
    }

    @Override
    public void runOpMode() {
        initialize();
        mechanumDrive.setDriveChainPower(1.0,1.0,1.0,1.0);

        this.sleep(2000);

        mechanumDrive.setDriveChainPower();
    }
}
