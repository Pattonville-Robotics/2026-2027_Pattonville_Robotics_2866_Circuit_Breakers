/* Copyright (c) 2021 FIRST. All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without modification,
 * are permitted (subject to the limitations in the disclaimer below) provided that
 * the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice, this list
 * of conditions and the following disclaimer.
 *
 * Redistributions in binary form must reproduce the above copyright notice, this
 * list of conditions and the following disclaimer in the documentation and/or
 * other materials provided with the distribution.
 *
 * Neither the name of FIRST nor the names of its contributors may be used to endorse or
 * promote products derived from this software without specific prior written permission.
 *
 * NO EXPRESS OR IMPLIED LICENSES TO ANY PARTY'S PATENT RIGHTS ARE GRANTED BY THIS
 * LICENSE. THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS
 * "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
 * THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
import java.util.Arrays;

/*
 * This file contains an example of a Linear "OpMode".
 * An OpMode is a 'program' that runs in either the autonomous or the teleop period of an FTC match.
 * The names of OpModes appear on the menu of the FTC Driver Station.
 * When a selection is made from the menu, the corresponding OpMode is executed.
 *
 * This particular OpMode illustrates driving a 4-motor Omni-Directional (or Holonomic) robot.
 * This code will work with either a Mecanum-Drive or an X-Drive train.
 * Both of these drives are illustrated at https://gm0.org/en/latest/docs/robot-design/drivetrains/holonomic.html
 * Note that a Mecanum drive must display an X roller-pattern when viewed from above.
 *
 * Also note that it is critical to set the correct rotation direction for each motor.  See details below.
 *
 * Holonomic drives provide the ability for the robot to move in three axes (directions) simultaneously.
 * Each motion axis is controlled by one Joystick axis.
 *
 * 1) Axial:    Driving forward and backward               Left-joystick Forward/Backward
 * 2) Lateral:  Strafing right and left                     Left-joystick Right and Left
 * 3) Yaw:      Rotating Clockwise and counterclockwise    Right-joystick Right and Left
 *
 * This code is written assuming that the right-side motors need to be reversed for the robot to drive forward.
 * When you first test your robot, if it moves backward when you push the left stick forward, then you must flip
 * the direction of all 4 motors (see code below).
 *
 * Use Android Studio to Copy this Class, and Paste it into your team's code folder with a new name.
 * Remove or comment out the @Disabled line to add this OpMode to the Driver Station OpMode list
 */

@TeleOp(name="Basic: Omni Linear OpMode: 2026 5 QOL 5", group="Linear OpMode")


public class BasicOmniOpMode_Linear extends LinearOpMode {
    double power = 0;
    // Declare OpMode members for each of the 4 motors.
    private ElapsedTime runtime = new ElapsedTime();
    private DcMotor frontLeftDrive = null;
    private DcMotor backLeftDrive = null;
    private DcMotor frontRightDrive = null;
    private DcMotor backRightDrive = null;

    private DcMotor band = null;

    private DcMotor tiny = null;
    private DcMotor big = null;

    @Override
    public void runOpMode() {

        // Initialize the hardware variables. Note that the strings used here must correspond
        // to the names assigned during the robot configuration step on the DS or RC devices.
        frontLeftDrive = hardwareMap.get(DcMotor.class, "front_left_drive");
        backLeftDrive = hardwareMap.get(DcMotor.class, "back_left_drive");
        frontRightDrive = hardwareMap.get(DcMotor.class, "front_right_drive");
        backRightDrive = hardwareMap.get(DcMotor.class, "back_right_drive");
        band = hardwareMap.get(DcMotor.class, "band");
        tiny = hardwareMap.get(DcMotor.class, "tiny");
        big = hardwareMap.get(DcMotor.class, "big");

        // ########################################################################################
        // !!!            IMPORTANT Drive Information. Test your motor directions.            !!!!!
        // ########################################################################################
        // Most robots need the motors on one side to be reversed to drive forward.
        // The motor reversals shown here are for a "direct drive" robot (the wheels turn the same direction as the motor shaft)
        // If your robot has additional gear reductions or uses a right-angled drive, it's important to ensure
        // that your motors are turning in the correct direction.  So, start out with the reversals here, BUT
        // when you first test your robot, push the left joystick forward and observe the direction the wheels turn.
        // Reverse the direction (flip FORWARD <-> REVERSE ) of any wheel that runs backward
        // Keep testing until ALL the wheels move the robot forward when you push the left joystick forward.
        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontRightDrive.setDirection(DcMotor.Direction.REVERSE);
        backRightDrive.setDirection(DcMotor.Direction.FORWARD);
        tiny.setDirection(DcMotor.Direction.REVERSE);
        big.setDirection(DcMotor.Direction.REVERSE);

        // Wait for the game to start (driver presses START)
        telemetry.addData("Status", "Initialized");
        telemetry.update();

        TurnedAxisManager manager = new TurnedAxisManager();
        TurnedAxisFunction identity = (double[] coordinates) -> coordinates;
        manager.add(identity);
        TurnedAxisFunction rotate = (double[] coordinates) -> new double[] {
                coordinates[0]*Math.cos(-Math.PI/4) - coordinates[1]*Math.sin(-Math.PI/4),
                coordinates[0]*Math.sin(-Math.PI/4) + coordinates[1]*Math.cos(-Math.PI/4),
                coordinates[2]*Math.sin(-Math.PI/4) + coordinates[3]*Math.cos(-Math.PI/4),
                coordinates[2]*Math.cos(-Math.PI/4) - coordinates[3]*Math.sin(-Math.PI/4)
        };
        manager.add(rotate);
        TurnedAxisFunction squareFit = (double[] coordinates) -> new double[] {
                (coordinates[0]==0) ? 0 : coordinates[0] * (Math.sqrt(Math.pow(coordinates[0], 2) + Math.pow(coordinates[1], 2)) / Math.max(Math.abs(coordinates[0]), Math.abs(coordinates[1]))),
                (coordinates[1]==0) ? 0 : coordinates[1] * (Math.sqrt(Math.pow(coordinates[0], 2) + Math.pow(coordinates[1], 2)) / Math.max(Math.abs(coordinates[0]), Math.abs(coordinates[1]))),
                (coordinates[2]==0) ? 0 : coordinates[2] * (Math.sqrt(Math.pow(coordinates[2], 2) + Math.pow(coordinates[3], 2)) / Math.max(Math.abs(coordinates[2]), Math.abs(coordinates[3]))),
                (coordinates[3]==0) ? 0 : coordinates[3] * (Math.sqrt(Math.pow(coordinates[2], 2) + Math.pow(coordinates[3], 2)) / Math.max(Math.abs(coordinates[2]), Math.abs(coordinates[3])))
        };
        manager.add(squareFit);
        TurnedAxisFunction squarer = (double[] coordinates) -> Arrays.stream(coordinates)
                .map(coordinate -> Math.pow(coordinate, 2)*Math.signum(coordinate))
                .toArray();
        manager.add(squareFit);

        waitForStart();
        runtime.reset();

        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {
            double[] outputCoordinates = manager.compute(gamepad1.left_stick_x, gamepad1.left_stick_y, gamepad1.right_stick_x, gamepad1. right_stick_y);

            double intakePower = gamepad1.b ? 1.0 : 0.0;  // B gamepad
            //gamepad1.y,gamepad1.b,gamepad1.a,gamepad1.x
            if (gamepad1.y) {
                band.setPower(0);
                tiny.setPower(.25);
                big.setPower(.25);
            }
            if (gamepad1.b) {
                band.setPower(.20);
                big.setPower(0);
                tiny.setPower(0);
            }
            if (gamepad1.a) {
                band.setPower(0);
                big.setPower(-.25);
                tiny.setPower(-.25);
            }
            if (gamepad1.xWasPressed()) {
                power = power - .1;
                big.setPower(-power);
               tiny.setPower(power);
               telemetry.addData("power", power);
            }

            /*intake with dpad*/
            if (gamepad1.dpad_up) {
                band.setPower(1.0);
            } else if (gamepad1.dpad_down) {
                band.setPower(-1.0);
            } else if (gamepad1.dpad_left) {
                band.setPower(0.0);
            } else if (gamepad1.dpad_right) {
                band.setPower(0.0);
                big.setPower(0.0);
                tiny.setPower(0.0);
            }

            //outputs wheel speeds
            frontLeftDrive.setPower(outputCoordinates[0]);
            backLeftDrive.setPower(outputCoordinates[1]);
            frontRightDrive.setPower(outputCoordinates[2]);
            backRightDrive.setPower(outputCoordinates[3]);

            // Show the elapsed game time and wheel power.
            telemetry.addData("Status", "Run Time: " + runtime.toString());
            telemetry.addData("Front left/Right", "%4.2f, %4.2f", outputCoordinates[0], outputCoordinates[2]);
            telemetry.addData("Back  left/Right", "%4.2f, %4.2f", outputCoordinates[1], outputCoordinates[3]);
            telemetry.update();
        }
    }
}