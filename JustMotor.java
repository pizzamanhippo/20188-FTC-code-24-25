/*
 * This linear op mode drives the mechanum drivetrain in a
 * manual mode, i.e., without any IMU control or correction
 * of the orientation. 
 *
 * This opmode is self-contained. It does not use any other
 * custom classes to drive the drivetrain.
*/

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

import static java.lang.Math.PI;
import static java.lang.Math.sqrt;
import static java.lang.Math.abs;
import static java.lang.Math.sin;
import static java.lang.Math.atan;
import static java.lang.Math.atan2;

@TeleOp(name="Just 1 Motor OpMode", group="Linear OpMode")

public class JustMotor extends LinearOpMode {

    // Declare OpMode members.
    private ElapsedTime runtime;
    private DcMotor intakeMotor;
    
    private double stickX, stickY, magnitude, angle, turnL, turnR, turn;

    @Override
    public void runOpMode() {
        
        //runtime = new ElapsedTime(ElapsedTime.Resolution.MILLISECONDS);
        runtime = new ElapsedTime(ElapsedTime.Resolution.SECONDS);
        
        // Initialize the hardware variables.
        intakeMotor  = hardwareMap.get(DcMotor.class, "intakeMotor");

        // Set motor operating parameters
        intakeMotor.setDirection(DcMotor.Direction.FORWARD);
        
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        
        intakeMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        
        intakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        
        stickX = 0.0;
        stickY = 0.0;
        //magnitude = 0.0;
        //angle = 0.0;
        //turn = 0.0;
        
        telemetry.addData("Status", "Initialized, Rev 3");
        telemetry.update();
        // Wait for the game to start (driver presses PLAY)
        waitForStart();
        runtime.reset();
        
        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {

            stickX = gamepad1.right_stick_x;
            stickY = -gamepad1.right_stick_y;
            
            turnL = gamepad1.left_trigger;
            turnR = gamepad1.right_trigger;
            turn = turnR - turnL;
            
            magnitude = Range.clip(sqrt(stickY * stickY + stickX * stickX), 0.0, 1.0);
            angle = (atan2(stickY, stickX) - PI/2.0);
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            
            // Send calculated power to wheels
            intakeMotor.setPower(magnitude * -1.0 * sin(angle - PI/4.0) + turn);

            // Show the elapsed game time and wheel power.
            telemetry.addData("Status", "Run Time: " + runtime.toString());
            telemetry.addData("Motors", "X (%.2f), Y (%.2f)", stickX, stickY);
            telemetry.addData("Motors", "Mag (%.2f), Angle (%.2f)", magnitude, angle);
            
            telemetry.addData("Triggers", "Left (%.2f), Right (%.2f)", turnL, turnR);
            
            telemetry.update();
            
        }  // end while opModeIsActive
    }  // end method runOpMode
}  // end class
