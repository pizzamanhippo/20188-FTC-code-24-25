package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

import java.util.concurrent.TimeUnit;
import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.hardware.Gyroscope;

import static java.lang.Math.PI;
import static java.lang.Math.sqrt;
import static java.lang.Math.abs;
import static java.lang.Math.sin;
import static java.lang.Math.atan;
import static java.lang.Math.atan2;

@TeleOp(name="20188 Driver Control", group="Linear OpMode")

public class DriveMechanum extends LinearOpMode {

    // Declare OpMode members.
    private ElapsedTime runtime;
    private Servo handlerUp, handlerDown, winchServo, planeServo;
    private DriveVector vector;
    private MechaDriveTrain drive;
    private org.firstinspires.ftc.teamcode.BotState state;

    private double stickX, stickY, magnitude, angle, turnL, turnR, turn, intakePower;


    void servoTime(long time, double pos){
        handlerUp.setPosition(pos);
        sleep(time);
        handlerUp.setPosition(0.5);
    }

    @Override
    public void runOpMode() {

        //runtime = new ElapsedTime(ElapsedTime.Resolution.MILLISECONDS);
        runtime = new ElapsedTime(ElapsedTime.Resolution.SECONDS);

        state = new org.firstinspires.ftc.teamcode.BotState();

        // Initialize the hardware variables.
        handlerUp = hardwareMap.get(Servo.class, "intake_a");
        handlerDown = hardwareMap.get(Servo.class, "intake_b");
        vector = new DriveVector();

        drive = new MechaDriveTrain(state, hardwareMap, this);
        drive.initializeMotors();
        

        stickX = 0.0;
        stickY = 0.0;

        

        // Wait for the game to start (driver presses PLAY)

        waitForStart();
        runtime.reset();

        // run until the end of the match (driver presses STOP)
        
        while (opModeIsActive()) {
            telemetry.addData("Position:", gamepad1.right_stick_x);
            telemetry.update();
            if (gamepad1.right_stick_x > 0.05){
                handlerUp.setPosition(1);
            }
            else if (gamepad1.right_stick_x < -0.05){
                handlerUp.setPosition(0);
            }
            else{
            handlerUp.setPosition(0.5);
            }
            
            
            
        }  // end while opModeIsActive
        state.endThreads();
    }  // end method runOpMode
}  // end class
