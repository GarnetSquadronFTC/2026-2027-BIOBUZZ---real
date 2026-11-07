package org.firstinspires.ftc.teamcode.garnet.hardware;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.ftccommon.internal.manualcontrol.parameters.SetMotorEnableParameters;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class GarnetMotor {
    DcMotorEx motor;

    //enums cause i can ig, if you dont like it you can just look away


    public GarnetMotor(HardwareMap hardwareMap, String name){
        motor = hardwareMap.get(DcMotorEx.class, name);
    }

    public void setPower(Double power){
        motor.setPower(power);
    }


    public void setBrakeOn0(boolean brakeOn0) {
        motor.setZeroPowerBehavior(brakeOn0 ? DcMotor.ZeroPowerBehavior.BRAKE : DcMotor.ZeroPowerBehavior.FLOAT);
    }


    /**
     * @param velocity as target rpm
     */
    public boolean setVelocity(Double velocity){
        double rpmtVel = (velocity*(2*Math.PI))/60;
        motor.setVelocity(rpmtVel, AngleUnit.RADIANS);
        motor.setVelocityPIDFCoefficients(0.1,0,0,0);
        return false;
    }

    public void setDirection(DcMotorSimple.Direction dir){
        motor.setDirection(dir);
    }
    public Double GetVelocity(){
        return motor.getVelocity();
    }
    public Double GetRpm(){
        return (motor.getVelocity(AngleUnit.RADIANS)*60)/2*Math.PI;
    }
}
