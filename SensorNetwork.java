package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.DistanceSensor;



public class SensorNetwork extends Thread {
    private HardwareMap hardwareMap;
    private LinearOpMode opModeTool;
    private BotState botState;

    private ElapsedTime timer;

    private DistanceSensor centerDist;
    //private double distance;
    private SensorSparkFunOTOS2 myOtos;

    public SensorNetwork(BotState state, HardwareMap hardwareMap, LinearOpMode opModeTool, SensorSparkFunOTOS2 myOtos) {

        this.hardwareMap = hardwareMap;
        this.opModeTool = opModeTool;
        this.botState = state;
        this.myOtos = myOtos;
        
        while(!botState.killThreads()) {
            //SensorSparkFunOTOS2.Pose2D pos = myOtos.getPosition();
            //state.setYaw(myOtos.getH());

                botState.setSparkFunPosX(myOtos.getX());

            //state.setSparkFunPosY(myOtos.getY());
            
            // Print x and y coordinates
            // distance = centerDist.getDistance(DistanceUnit.CM);
            // state.setCenterDistance(distance);
        } 
        //distance = -1.0;
        //centerDist = hardwareMap.get(DistanceSensor.class, "DC");
    }  // end constructor

    public void run() {

        while(!botState.killThreads()) {
            //SensorSparkFunOTOS2.Pose2D pos = myOtos.getPosition();
            //state.setYaw(myOtos.getH());

                botState.setSparkFunPosX(myOtos.getX());

            //state.setSparkFunPosY(myOtos.getY());
            
            // Print x and y coordinates
            // distance = centerDist.getDistance(DistanceUnit.CM);
            // state.setCenterDistance(distance);
        }  // end while
    }  // end method run
  // end class
}