package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous
public class BasicAutonomous extends LinearOpMode {

    DcMotor motorLeftback;
    DcMotor motorRightback;
    DcMotor motorLeft;
    DcMotor motorRight;

    final double power = 0.4;

    @Override
    public void runOpMode() {

        motorLeft = hardwareMap.get(DcMotor.class, "leftFront");
        motorRight = hardwareMap.get(DcMotor.class, "rightFront");

        motorLeftback = hardwareMap.get(DcMotor.class, "leftBack");
        motorRightback = hardwareMap.get(DcMotor.class, "rightBack");

        motorLeft.setDirection(DcMotor.Direction.FORWARD);
        motorLeftback.setDirection(DcMotor.Direction.FORWARD);
        motorRight.setDirection(DcMotor.Direction.FORWARD);
        motorRightback.setDirection(DcMotor.Direction.REVERSE);

        waitForStart();

        motorRightback.setPower(power);
        motorLeftback.setPower(power);
        motorLeft.setPower(power);
        motorRight.setPower(power);
        sleep(1000);
        motorLeft.setPower(1);
        motorRight.setPower(-1);
        motorRightback.setPower(1);
//front right go back front left go forwards back right go forwards back left go backwards
        motorLeftback.setPower(-1);
        sleep(1000);

        motorLeft.setPower(0);
        motorLeftback.setPower(0);

        motorRight.setPower(0);
        motorRightback.setPower(0);
    }

}
















