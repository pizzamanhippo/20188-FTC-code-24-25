package org.firstinspires.ftc.teamcode;

public class BotState {
    
    private boolean killThread = true;
    
    private double yaw, pitch, roll;
    
    private double SparkFunPosX, SparkFunPosY;
    
    // Constructor
    public BotState() {
        killThread = false;
        yaw = 0.0;
        pitch = 0.0;
        roll = 0.0;
        SparkFunPosX = 0.0;
        SparkFunPosY = 0.0;

    }  // end constructor
    
    public void setSparkFunPosX(double SparkFunPosX) {
        this.SparkFunPosX = SparkFunPosX;
    }  // end method
    
    public double getSparkFunPosX() {
        return SparkFunPosX;
    }  // end method
    
    public void setSparkFunPosY(double SparkFunPosY) {
        this.SparkFunPosY = SparkFunPosY;
    }  // end method
    
    public double getSparkFunPosY() {
        return SparkFunPosY;
    }  // end method
    

    public double getYaw() {
        return yaw;
    }  // end method
    
    public void setYaw(double yaw) {
        this.yaw = yaw;
    }  // end method
    
    public double getPitch() {
        return pitch;
    }  // end method
    
    public void setPitch(double pitch) {
        this.pitch = pitch;
    }  // end method
    
    public double getRoll() {
        return roll;
    }  // end method
    
    public void setRoll(double roll) {
        this.roll = roll;
    }  // end method
    
    
    public void endThreads() {
        killThread = true;
    }  // end method
    
    public boolean killThreads() {
       return killThread; 
    }  // end method

    
}  // end class
