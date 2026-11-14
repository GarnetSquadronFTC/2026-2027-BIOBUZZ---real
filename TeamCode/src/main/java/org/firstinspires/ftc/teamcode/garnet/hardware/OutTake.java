package org.firstinspires.ftc.teamcode.garnet.hardware;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.garnet.utils.FlywheelPID;

public class OutTake {
    //Hardware Names
    public String hoodServoName = "HoodServo";
    public String flyWheelMotorName = "FlyWheelMotor";

    //hardware variables
    public GarnetServo hoodServo;
    public GarnetMotor flyWheelMotor;
    public double hoodAngle;

    //PID Class
    private FlywheelPID velPID;
    public OutTake(HardwareMap hardwareMap){
        hoodServo = new GarnetServo(hardwareMap, hoodServoName);
        flyWheelMotor = new GarnetMotor(hardwareMap, flyWheelMotorName);
    }

    public void SetHoodAngle(double angle){
        this.hoodAngle = angle;
        hoodServo.SetPosition(angle);
    }
    public void MoveHood(double value){
        this.hoodAngle += value;
        hoodServo.SetPosition(this.hoodAngle);
    }


    public boolean RunFlywheel(Double TargetRPM, double ErrorMargin){
        // set the target velocity for pid calculations
        velPID.setTarget(TargetRPM);
        // calculate PID
        double output = velPID.calculate(flyWheelMotor.GetRpm());
        flyWheelMotor.setVelocity(output);

        if(flyWheelMotor.GetRpm() > TargetRPM - ErrorMargin || flyWheelMotor.GetRpm() < TargetRPM+ErrorMargin){
            return true;
        }else return false;

    }
    // Initialize PID class function
    // (replace with tuned values)
    private void Initialize() {
        double kp = 0.0;
        double ki = 0.0;
        double kd = 0.0;
        velPID = new FlywheelPID(kp, ki, kd);
    }
}
