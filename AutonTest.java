package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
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
import com.qualcomm.robotcore.hardware.HardwareMap;


import static java.lang.Math.PI;
import static java.lang.Math.sqrt;
import static java.lang.Math.abs;
import static java.lang.Math.sin;
import static java.lang.Math.atan;
import static java.lang.Math.atan2;

import org.firstinspires.ftc.teamcode.SensorSparkFunOTOS2;


@Autonomous(name="20188 Auton Control", group="Linear OpMode")

public class AutonTest extends LinearOpMode{
    private ElapsedTime runtime;
    private Servo handlerUp, handlerDown, winchServo, planeServo;
    private DriveVector vector;
    private MechaDriveTrain drive;
    private BotState state = new BotState();
    private double stickX, stickY, magnitude, angle, turnL, turnR, turn, intakePower;
    private SensorSparkFunOTOS2 myOtos; 
    //private SparkFunOTOS dataOtos; 
    private SensorNetwork sensors;
    
    void turn(long turnTime, double turnPower){
        drive.leftFrontMotor.setPower(turnPower);
        drive.rightFrontMotor.setPower(turnPower);
        drive.leftBackMotor.setPower(turnPower);
        drive.rightBackMotor.setPower(-1.0 * turnPower);
        sleep(turnTime);
        drive.leftFrontMotor.setPower(0);
        drive.rightFrontMotor.setPower(0);
        drive.leftBackMotor.setPower(0);
        drive.rightBackMotor.setPower(0);
        }
        
        
    void driveForwardTime(long time, double power){
        drive.leftFrontMotor.setPower(power);
        drive.rightFrontMotor.setPower(-1*power);
        drive.leftBackMotor.setPower(power);
        drive.rightBackMotor.setPower(power);
        sleep(time);
        drive.leftFrontMotor.setPower(0);
        drive.rightFrontMotor.setPower(0);
        drive.leftBackMotor.setPower(0);
        drive.rightBackMotor.setPower(0);
        }
        
    void strafeTime(long time, double power){
        drive.leftFrontMotor.setPower(power);
        drive.rightFrontMotor.setPower(power);
        drive.leftBackMotor.setPower(-power);
        drive.rightBackMotor.setPower(power);
        sleep(time);
        drive.leftFrontMotor.setPower(0);
        drive.rightFrontMotor.setPower(0);
        drive.leftBackMotor.setPower(0);
        drive.rightBackMotor.setPower(0);
    }
    
    void stopMotors(){
        drive.leftFrontMotor.setPower(0);
        drive.rightFrontMotor.setPower(0);
        drive.leftBackMotor.setPower(0);
        drive.rightBackMotor.setPower(0);
    }
        
    @Override
    public void runOpMode() {
        runtime = new ElapsedTime(ElapsedTime.Resolution.SECONDS);
        
        // Initialize the hardware variables
        drive = new MechaDriveTrain(state, hardwareMap, this);
        drive.initializeMotors();
        
        //dataOtos = hardwareMap.get(SparkFunOTOS.class, "OTOS");
        myOtos = new SensorSparkFunOTOS2();
        // Getting the sensor
        
        
        
        
        sensors = new SensorNetwork(state, hardwareMap, this, myOtos);
        
        
        //THIS LINE CRASHES THE CODE
        
    
        waitForStart();       
        sensors.start();
        
        telemetry.addData("4", myOtos.getX());
        telemetry.update();
        
        while (opModeIsActive()) {
            telemetry.addData("X coordinate", myOtos.getX());
            telemetry.update();
            // double position_x = state.getSparkFunPosX();
            // telemetry.addData("X coordinate", position_x);
        
        }
    }
}
