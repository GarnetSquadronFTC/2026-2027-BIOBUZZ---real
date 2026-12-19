package org.firstinspires.ftc.teamcode.garnet.hardware;

import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.garnet.utils.FlywheelPID;

public class OutTake {
    //Hardware Names
//    public String hoodServoName = "HoodServo";
    public String flyWheelMotorName = "FlyWheelMotor";

    //hardware variables
    public GarnetServo hoodServo;
    public GarnetMotor flyWheelMotor;
    public double hoodAngle;

    //PID Class
    private FlywheelPID velPID;
    double kp = .01;
    double ki = 0;
    double kd = 0;
    public OutTake(HardwareMap hardwareMap){
//        hoodServo = new GarnetServo(hardwareMap, hoodServoName);
        flyWheelMotor = new GarnetMotor(hardwareMap, flyWheelMotorName);
        flyWheelMotor.setDirection(DcMotorSimple.Direction.REVERSE);;

        velPID = new FlywheelPID(kp, ki, kd);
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
        flyWheelMotor.setPower(output);

        if(flyWheelMotor.GetRpm() > TargetRPM - ErrorMargin || flyWheelMotor.GetRpm() < TargetRPM+ErrorMargin){
            return true;
        }else return false;

    }
    public void stopFlyWheel(){
        flyWheelMotor.setPower(0.);
    }
    // Initialize PID class function
    // (replace with tuned values)
    private void Initialize() {
        double kp = 0.1;
        double ki = 0.0;
        double kd = 0.0;
        velPID = new FlywheelPID(kp, ki, kd);
    }
}
