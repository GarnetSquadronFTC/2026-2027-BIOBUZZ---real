package org.firstinspires.ftc.teamcode.garnet.hardware;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.ServoImplEx;

public class GarnetServo {
    Servo servo;
    double position;

    public GarnetServo(HardwareMap hardwareMap, String name){
        servo = hardwareMap.get(ServoImplEx.class, name);
    }

    public void SetPosition(double pos){
        servo.setPosition(pos);
        position = position;
    }
    public double GetPosition(){
        return position;
    }
}
