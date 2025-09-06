package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp(name="20188 Driver Control", group="Linear OpMode")
public class TeleOpTest extends LinearOpMode {
    private ElapsedTime runtime;
    private Servo handlerUp, handlerDown;
    private MechaDriveTrain drive;
    private org.firstinspires.ftc.teamcode.BotState state;

    private static final double SLOW_SPEED = 0.5;
    private static final double NORMAL_SPEED = 1.0;
    private double driveSpeed = NORMAL_SPEED;

    @Override
    public void runOpMode() {
        runtime = new ElapsedTime(ElapsedTime.Resolution.SECONDS);

        state = new org.firstinspires.ftc.teamcode.BotState();

        // Initialize hardware
        drive = new MechaDriveTrain(state, hardwareMap, this);
        drive.initializeMotors();

        waitForStart();
        runtime.reset();

        // Main loop
        while (opModeIsActive()) {
            // Adjust drive speed based on bumper inputs
            if (gamepad1.left_bumper) {
                driveSpeed = SLOW_SPEED;
            } else if (gamepad1.right_bumper) {
                driveSpeed = NORMAL_SPEED;
            }

            // Get joystick values for mecanum control
            double forward = gamepad1.left_stick_y;   // Forward/backward
            double turn = gamepad1.right_stick_x;       // Turning
            double strafe = -gamepad1.left_stick_x;    // Strafing

            // Calculate motor powers based on mecanum drive formula
            double frontLeftPower = (forward + turn + strafe) * driveSpeed;
            double frontRightPower = (forward - turn - strafe) * driveSpeed;
            double backLeftPower = (forward + turn - strafe) * driveSpeed;
            double backRightPower = (forward - turn + strafe) * driveSpeed;

            // Apply calculated powers to each motor
            drive.leftFrontMotor.setPower(frontLeftPower);
            drive.rightFrontMotor.setPower(frontRightPower);
            drive.leftBackMotor.setPower(backLeftPower);
            drive.rightBackMotor.setPower(backRightPower);

            // Telemetry for debugging and monitoring
            telemetry.addData("Drive Speed", driveSpeed == NORMAL_SPEED ? "Normal" : "Slow");
            telemetry.addData("Front Left Power", frontLeftPower);
            telemetry.addData("Front Right Power", frontRightPower);
            telemetry.addData("Back Left Power", backLeftPower);
            telemetry.addData("Back Right Power", backRightPower);
            telemetry.update();
        }
    }
}
