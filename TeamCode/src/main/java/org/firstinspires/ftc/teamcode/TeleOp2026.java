package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp(name = "2026Teleop")
public class TeleOp2026 extends LinearOpMode {

    private DcMotor rLaunch, launch2;
    private CRServo transferServo, transfer2Servo;
    private MechanumDrive.MotorStatus intake, transfer, transfer2;

    @Override
    public void runOpMode() {

        rLaunch = this.hardwareMap.get(DcMotor.class, "rLauncher");
        launch2 = this.hardwareMap.get(DcMotor.class, "launcher2");
        transferServo = this.hardwareMap.get(CRServo.class, "transferServo");
        transfer2Servo = this.hardwareMap.get(CRServo.class, "transfer2Servo");

        intake = MechanumDrive.MotorStatus.OFF;
        transfer = MechanumDrive.MotorStatus.OFF;
        transfer2 = MechanumDrive.MotorStatus.OFF;

        MechanumDrive mechanumDrive = new MechanumDrive(this);

        mechanumDrive.initMotors(
                // Front left
                DcMotorSimple.Direction.REVERSE,
                // Front right
                DcMotorSimple.Direction.REVERSE,
                // Back left
                DcMotorSimple.Direction.FORWARD,
                // Back right
                DcMotorSimple.Direction.FORWARD
        );

        telemetry.addData("Status", "Initialized");
        telemetry.update();

        mechanumDrive.drivingSelected = MechanumDrive.DrivingMode.BRUTE;

        waitForStart();

        while (opModeIsActive()) {

            mechanumDrive.drivingLoop();

            if (gamepad1.dpadUpWasPressed()) {
                intakeToggleForward();
            }

            if (gamepad1.dpadLeftWasPressed()) {
                transferToggle();
            }
/*
            if (gamepad1.dpadRightWasPressed()) {

            }
*/
            telemetry.addData("Status: ",yes());

            mechanumDrive.drivingTelemetry();

            telemetry.addData("Intake speed", this.rLaunch.getPower());
            telemetry.update();
        }
    }

    public void intakeToggleForward() {
        switch (intake) {
            case FORWARD -> {
                intake = MechanumDrive.MotorStatus.OFF;
                this.rLaunch.setPower(0);
                this.launch2.setPower(0);
            }
            case OFF,BACKWARD -> {
                intake = MechanumDrive.MotorStatus.FORWARD;
                this.rLaunch.setPower(1);
                this.launch2.setPower(-(this.rLaunch.getPower()));
                while (Math.abs(rLaunch.getPower() - 1) >= 0.03) {

                }
                this.transfer2Servo.setPower(1);
            }
        }

    }

    public String yes(){
        return "GOD HELP";
    }

    public void transferToggle() {
        switch (transfer) {
            case FORWARD -> {
                transfer = MechanumDrive.MotorStatus.OFF;
                this.transferServo.setPower(0);
                this.transfer2Servo.setPower(0);
            }
            case OFF -> {
                transfer = MechanumDrive.MotorStatus.FORWARD;
                this.transferServo.setPower(-1);
                this.transfer2Servo.setPower(1);
            }
            default -> {}
        }
    }
}
// PlEASE HELP GOD PLEASE, C IS BETTER