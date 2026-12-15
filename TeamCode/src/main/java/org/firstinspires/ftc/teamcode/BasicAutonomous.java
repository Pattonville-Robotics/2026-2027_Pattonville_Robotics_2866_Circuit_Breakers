package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous
public class BasicAutonomous extends LinearOpMode {

    DcMotor backLeftDrive;
    DcMotor backRightDrive;
    DcMotor frontLeftDrive;
    DcMotor frontRightDrive;

    final double power = 0.4;

    @Override
    public void runOpMode() {

        frontLeftDrive = hardwareMap.get(DcMotor.class, "leftFront");
        frontRightDrive = hardwareMap.get(DcMotor.class, "rightFront");

        backLeftDrive = hardwareMap.get(DcMotor.class, "leftBack");
        backRightDrive = hardwareMap.get(DcMotor.class, "rightBack");

        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        backRightDrive.setDirection(DcMotor.Direction.FORWARD);

        waitForStart();
        //robot go forward
        backRightDrive.setPower(power);
        backLeftDrive.setPower(power);
        frontLeftDrive.setPower(power);
        frontRightDrive.setPower(power);
        sleep(1000);
        //robot go sideways
        frontLeftDrive.setPower(1);
        frontRightDrive.setPower(-1);
        backRightDrive.setPower(1);
        backLeftDrive.setPower(-1);
        sleep(1000);
        backRightDrive.setPower(-power);
        backLeftDrive.setPower(-power);
        frontLeftDrive.setPower(-power);
        frontRightDrive.setPower(-power);
        sleep(1000);
        frontLeftDrive.setPower(-1);
        frontRightDrive.setPower(1);
        backRightDrive.setPower(-1);
        backLeftDrive.setPower(1);
        sleep(1000);


        frontLeftDrive.setPower(0);
        backLeftDrive.setPower(0);

        frontRightDrive.setPower(0);
        backRightDrive.setPower(0);
    }

}
















