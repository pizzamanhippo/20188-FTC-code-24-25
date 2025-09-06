package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.util.Range;

import static java.lang.Math.PI;
import static java.lang.Math.sqrt;
import static java.lang.Math.atan2;

public class DriveVector {

    private double magnitude;
    private double angle;
    private double turn;

    private double scaleTurn, scaleMag;

    public void setTurn(double turn) {
        this.turn = turn;
    }

    public void setMag(double mag){
        this.magnitude = mag;
    }

    public void setAngle(double angle){
        this.angle = angle;
    }

    public DriveVector() {
        this.magnitude = 0.0;
        this.angle = 0.0;
        this.turn = 0.0;
        this.scaleMag = 0.4;
        this.scaleTurn = 0.5;
    }  // end constructor

    public void make(double stickX, double stickY, double left_stickX, double triggerFast, double triggerSlow) {
        if (left_stickX < 0.01 && left_stickX > -0.01){
            left_stickX = 0;
        }

        if (triggerFast > 0.4){
            scaleMag = triggerFast;
            scaleTurn = triggerFast;
        }
        else if (-triggerSlow < -0.55){
            scaleMag = 0.3;
            scaleTurn = 0.3;
        }
        else{
            scaleMag = 0.4;
            scaleTurn = 0.4;
        }
        this.turn = scaleTurn * left_stickX;
        this.magnitude = scaleMag * Range.clip(sqrt(stickY * stickY + stickX * stickX), 0.0, 1.0);
        this.angle = (atan2(stickY, -1.0*stickX) - PI/2.0);
        if (angle < -PI) {
            angle += 2*PI;
        }

        // end if
    }  // end method

    // Vector Getters
    public double magnitude() {
        return magnitude;
    }  // end method

    public double angle() {
        return angle;
    }  // end method

    public double turn() {
        return turn;
    }  // end method

}  // end clas