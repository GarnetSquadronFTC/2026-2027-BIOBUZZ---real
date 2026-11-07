package org.firstinspires.ftc.teamcode.garnet.hardware;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.ServoImplEx;

import org.firstinspires.ftc.robotcore.internal.network.WifiDirectDeviceNameManager;

public class GarnetServo {
    Servo servo;
    double position;

    public GarnetServo(HardwareMap hardwareMap, String name){
        servo = hardwareMap.get(ServoImplEx.class, name);
    }

    public void setDirection(Servo.Direction direction){
        servo.setDirection(direction);
    }

    public void SetPosition(double pos){
        servo.setPosition(pos);
        position = position;
    }
    public double GetPosition(){
        return position;
    }
}
