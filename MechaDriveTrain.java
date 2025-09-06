package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

import static java.lang.Math.abs;
import static java.lang.Math.round;
import static java.lang.Math.PI;
import static java.lang.Math.sin;

public class MechaDriveTrain {
    
    private HardwareMap hardwareMap;
    private LinearOpMode opModeTool;
    private BotState state;
    
    public DcMotorEx leftFrontMotor, rightFrontMotor, leftBackMotor, rightBackMotor;
    
    private double magThreshold, turnThreshold;
    public double kp, correction, headingOffset, heading, zeroHeading;
    
    //private int avgEncoderValue;
    
    // Constructor
    public MechaDriveTrain(BotState state, HardwareMap hardwareMap, LinearOpMode opModeTool) {
        this.hardwareMap = hardwareMap;
        this.opModeTool = opModeTool;
        this.state = state;
        magThreshold = 0.01;
        turnThreshold = 0.01;
        kp = 0.35;
        correction = 0.0;
        headingOffset = 1.57;
        zeroHeading = 0;
        //heading = state.getYaw();
    }  // end constructor
    
    
    public void initializeMotors() {
        
        // Initialize the hardware variables.
        rightFrontMotor = hardwareMap.get(DcMotorEx.class, "right_front");
        leftFrontMotor  = hardwareMap.get(DcMotorEx.class, "left_front");
        leftBackMotor  = hardwareMap.get(DcMotorEx.class, "left_back");
        rightBackMotor = hardwareMap.get(DcMotorEx.class, "right_back");

        // Set motor operating parameters
        leftFrontMotor.setDirection(DcMotorEx.Direction.FORWARD);
        rightFrontMotor.setDirection(DcMotorEx.Direction.REVERSE);
        leftBackMotor.setDirection(DcMotorEx.Direction.FORWARD);
        rightBackMotor.setDirection(DcMotorEx.Direction.REVERSE);

        leftFrontMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        rightFrontMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        leftBackMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        rightBackMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

        leftFrontMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        rightFrontMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        leftBackMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        rightBackMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);

        leftFrontMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        rightFrontMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        leftBackMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        rightBackMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

    }  // end method
    
    void resetEncoders(){
        leftFrontMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        rightFrontMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        leftBackMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        rightBackMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);

        leftFrontMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        rightFrontMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        leftBackMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        rightBackMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
    }
    
    
    
   
    
    public void turnToEncoder(int angle, int speed) {

        leftFrontMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        rightFrontMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        leftBackMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        rightBackMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        
        double tmp = angle*7.2;//648 ticks per 90 deg turn = 7.2 ticks per degree
        int encoderTicks = (int)round(tmp);
        opModeTool.telemetry.addData("tmp ", tmp);
        opModeTool.telemetry.addData("encoder ", encoderTicks);
        opModeTool.telemetry.update();
        
        leftFrontMotor.setTargetPosition(-1 * encoderTicks);
        leftFrontMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        rightFrontMotor.setTargetPosition(encoderTicks);
        rightFrontMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        leftBackMotor.setTargetPosition(-1 * encoderTicks);
        leftBackMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        rightBackMotor.setTargetPosition(encoderTicks);
        rightBackMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        leftFrontMotor.setVelocity(speed);
        rightFrontMotor.setVelocity(speed);
        leftBackMotor.setVelocity(speed);
        rightBackMotor.setVelocity(speed);
        while(leftFrontMotor.isBusy() && leftBackMotor.isBusy() && rightFrontMotor.isBusy() && rightBackMotor.isBusy() && !opModeTool.isStopRequested()) {
        }
        opModeTool.sleep(100);
    }
    
    public void strafeEncoder(double distance, double speed) {

        leftFrontMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        rightFrontMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        leftBackMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        rightBackMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        
        int encoderTicks = (int)round(distance*(356/26.5)); 
        
        leftFrontMotor.setTargetPosition(encoderTicks);
        leftFrontMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        rightFrontMotor.setTargetPosition(-encoderTicks);
        rightFrontMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        leftBackMotor.setTargetPosition(-encoderTicks);
        leftBackMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        rightBackMotor.setTargetPosition(encoderTicks);
        rightBackMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        leftFrontMotor.setVelocity(speed);
        rightFrontMotor.setVelocity(speed);
        leftBackMotor.setVelocity(speed);
        rightBackMotor.setVelocity(speed);
        while(leftFrontMotor.isBusy() && leftBackMotor.isBusy() && rightFrontMotor.isBusy() && rightBackMotor.isBusy() && !opModeTool.isStopRequested()) {
        }
        opModeTool.sleep(100);
    }
    
    public void moveEncoder(int distance, double speed) {

        leftFrontMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        rightFrontMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        leftBackMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        rightBackMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        
        
        int encoderTicks = (int)round(distance*(356/(9.6*PI))); 
        
        leftFrontMotor.setTargetPosition(encoderTicks);
        leftFrontMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        rightFrontMotor.setTargetPosition(encoderTicks);
        rightFrontMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        leftBackMotor.setTargetPosition(encoderTicks);
        leftBackMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        rightBackMotor.setTargetPosition(encoderTicks);
        rightBackMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        leftFrontMotor.setVelocity(speed);
        rightFrontMotor.setVelocity(speed);
        leftBackMotor.setVelocity(speed);
        rightBackMotor.setVelocity(speed);
        while(leftFrontMotor.isBusy() && leftBackMotor.isBusy() && rightFrontMotor.isBusy() && rightBackMotor.isBusy() && !opModeTool.isStopRequested()) {
        }
        opModeTool.sleep(100);
    }
    
    public void freeze(int delay){
        while(leftFrontMotor.isBusy() && leftBackMotor.isBusy() && rightFrontMotor.isBusy() && rightBackMotor.isBusy() && !opModeTool.isStopRequested()) {
        }
        opModeTool.sleep(delay);
    }
    
    public void turnTo(double turnPower, double toHeading){
        double turnOffset = 0.3;//0.15 FOR 0.2 SPEED
        opModeTool.telemetry.addData("Bot Heading: ", abs(heading));
        if(abs(toHeading)>abs(heading)){
            int count=0;
            while (abs(toHeading) - abs(heading) > turnOffset){ 
                leftFrontMotor.setPower(turnPower);
                rightFrontMotor.setPower(-turnPower);
                leftBackMotor.setPower(turnPower);
                rightBackMotor.setPower(-turnPower);
                heading = state.getYaw();
                count++;
                opModeTool.telemetry.addData("Turn Heading: ", heading);
                opModeTool.telemetry.addData("Count: ", count);
                opModeTool.telemetry.update();
            }
        }
        else if (abs(toHeading) < abs(heading)){
            while (abs(heading) - abs(toHeading) > turnOffset){ 
                opModeTool.telemetry.addData("Turn Heading:", heading);
                opModeTool.telemetry.update();
                leftFrontMotor.setPower(turnPower);
                rightFrontMotor.setPower(-turnPower);
                leftBackMotor.setPower(turnPower);
                rightBackMotor.setPower(-turnPower);
                heading = state.getYaw();
            }  
        }
        leftFrontMotor.setPower(0.0);
        rightFrontMotor.setPower(0.0);
        leftBackMotor.setPower(0.0);
        rightBackMotor.setPower(0.0);
        heading = state.getYaw();
    }
    
    
    public void goVector(DriveVector vector) {
        
        if (abs(vector.magnitude()) < magThreshold) {
            
            if (abs(vector.turn()) < turnThreshold) {
                // case: at stop
                leftFrontMotor.setPower(0.0);
                rightFrontMotor.setPower(0.0);
                leftBackMotor.setPower(0.0);
                rightBackMotor.setPower(0.0);
                heading = state.getYaw();
            } else {
                // case: turn (only) the robot
                // make a turn method for here
            }  // end if-else turn
            
        } else {
            
            if (abs(vector.turn()) < turnThreshold) {
                // case: drive the robot without turning
                headingOffset = state.getYaw() - heading;
                if (abs(headingOffset) < PI/4.0) {
                    correction = (kp * headingOffset) / (PI/4.0);
                } else if (abs(headingOffset) < PI/3.0) {
                    correction = kp * 1.0;  // can make this proportional tp PI/3
                } else {
                    correction = 0.0;  // prevents spin of death
                }  // end if-else bearing calculation
                leftFrontMotor.setPower(vector.magnitude() * -1.0 * sin(vector.angle() - heading - PI/4.0) + correction);
                rightFrontMotor.setPower(vector.magnitude() * 1.0 * sin(vector.angle() - heading + PI/4.0 ) - correction);
                leftBackMotor.setPower(vector.magnitude() * 1.0 * sin(vector.angle() - heading + PI/4.0 ) + correction);
                rightBackMotor.setPower(vector.magnitude() * -1.0 * sin(vector.angle() - heading - PI/4.0 ) - correction);
            } else {
                // case: drive and turn the robot at the same time
                leftFrontMotor.setPower(vector.magnitude() * -1.0 * sin(vector.angle() - heading - PI/4.0) + vector.turn() );
                rightFrontMotor.setPower(vector.magnitude() * 1.0 * sin(vector.angle() - heading + PI/4.0 ) - vector.turn() );
                leftBackMotor.setPower(vector.magnitude() * 1.0 * sin(vector.angle() - heading + PI/4.0 ) + vector.turn() );
                rightBackMotor.setPower(vector.magnitude() * -1.0 * sin(vector.angle() - heading - PI/4.0 ) - vector.turn() );
                heading = state.getYaw();
            }
            
        }  // end if-else
        
    }  // end method goVector
    
    //Old Manual Headless adjustment
    /*public void resetHeading(){
        zeroHeading = state.getYaw();
    }*/
    
    /*private void adjustHeading(){
        if (state.getYaw()<-1.57 && zeroHeading != 0.0){
            heading = abs(state.getYaw())-zeroHeading;//2PI
            opModeTool.telemetry.addData("Dead Quadrant: ", heading);
        }
        else{
            heading = state.getYaw()- zeroHeading;
        }
    }*/
    
    public void driverGoVector(DriveVector vector) {
        if (vector.magnitude() < magThreshold) {
            
            if (abs(vector.turn()) < turnThreshold) {
                // case: at stop
                //setPowerZero();
                leftFrontMotor.setPower(0.0);
                rightFrontMotor.setPower(0.0);
                leftBackMotor.setPower(0.0);
                rightBackMotor.setPower(0.0);
                //adjustHeading();
                heading = state.getYaw();
            } else {
                // case: turn (only) the robot
                // make a turn method for here
                leftFrontMotor.setPower(vector.turn() );
                rightFrontMotor.setPower(-1.0 * vector.turn() );
                leftBackMotor.setPower(vector.turn() );
                rightBackMotor.setPower(-1.0 * vector.turn() );
                //adjustHeading();
                heading = state.getYaw();
            }  // end if-else turn
            
        } else {
            leftFrontMotor.setPower(vector.magnitude() * -1.0 * sin(vector.angle() - heading - PI/4.0) + vector.turn() );
            rightFrontMotor.setPower(vector.magnitude() * 1.0 * sin(vector.angle() - heading + PI/4.0 ) - vector.turn() );
            leftBackMotor.setPower(vector.magnitude() * 1.0 * sin(vector.angle() - heading + PI/4.0 ) + vector.turn() );
            rightBackMotor.setPower(vector.magnitude() * -1.0 * sin(vector.angle() - heading - PI/4.0 ) - vector.turn() );
            //adjustHeading();
            heading = state.getYaw();
        }  // end if-else
        
    }  // end method goVector
    
    
    /*
    private void setPowerZero() {
       
    }  // end method
    */

    
}  // end class

