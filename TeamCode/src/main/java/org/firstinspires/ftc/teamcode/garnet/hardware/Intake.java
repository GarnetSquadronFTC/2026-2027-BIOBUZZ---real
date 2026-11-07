package org.firstinspires.ftc.teamcode.garnet.hardware;

import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    //hardware names
    public String LeftName = "leftIntakeMotor";
    public String RightName = "rightIntakeMotor";

    //hardware variables
    public GarnetMotor leftMotor;
    public GarnetMotor rightMotor;



    public Intake(HardwareMap hardwareMap){
        leftMotor = new GarnetMotor(hardwareMap, LeftName);
        rightMotor = new GarnetMotor(hardwareMap, RightName);

        leftMotor.setDirection(DcMotorSimple.Direction.REVERSE);
//        rightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public boolean SpinUpIntake(Double TargetRPM, double ErrorMargin){

        leftMotor.setVelocity(TargetRPM);
        rightMotor.setVelocity(TargetRPM);


        if(rightMotor.GetRpm() > TargetRPM - ErrorMargin && leftMotor.GetRpm() > TargetRPM - ErrorMargin || rightMotor.GetRpm() < TargetRPM + ErrorMargin && leftMotor.GetRpm() < TargetRPM + ErrorMargin){
            return true;
        }else return false;

    }
}
