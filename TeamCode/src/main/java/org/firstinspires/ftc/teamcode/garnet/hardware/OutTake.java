package org.firstinspires.ftc.teamcode.garnet.hardware;

import com.qualcomm.robotcore.hardware.HardwareMap;

public class OutTake {
    //Hardware Names
    public String hoodServoName = "HoodServo";
    public String flyWheelMotorName = "FlyWheelMotor";

    //hardware variables
    public GarnetServo hoodServo;
    public GarnetMotor flyWheelMotor;

    public OutTake(HardwareMap hardwareMap){
        hoodServo = new GarnetServo(hardwareMap, hoodServoName);
        flyWheelMotor = new GarnetMotor(hardwareMap, flyWheelMotorName);
    }

    public void SetHoodAngle(double angle){
        hoodServo.SetPosition(angle);
    }

    public boolean SpinUpFlywheel(Double TargetRPM, double ErrorMargin){

        flyWheelMotor.setVelocity(TargetRPM);

        if(flyWheelMotor.GetRpm() > TargetRPM - ErrorMargin || flyWheelMotor.GetRpm() < TargetRPM+ErrorMargin){
            return true;
        }else return false;

    }
}
