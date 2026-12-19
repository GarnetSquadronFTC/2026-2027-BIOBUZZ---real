package org.firstinspires.ftc.teamcode.garnet.utils;
import com.qualcomm.robotcore.util.ElapsedTime;

public class PIDController {
    protected double kp;
    protected double ki;
    protected double kd;


    protected double target;
    protected double integral;
    protected double prevError;
    protected double prevPrevError;
    protected double prevTime;

    protected ElapsedTime timer;

    public PIDController(double kp, double ki, double kd) {
        this.kp = kp;
        this.ki = ki;
        this.kd = kd;

        this.target = 0.0;
        this.integral = 0.0;
        this.prevError = 0.0;
        this.prevPrevError = 0.0;
        this.prevTime = 0.0;

        this.timer = new ElapsedTime();
    }

    public void setTarget(double target) {
        this.target = target;
        this.integral = 0.0;
        this.prevError = 0.0;
    {

    }
    }
//    public double getTarget(){
//
//    }

    public double calculate(double currentValue) {
        double time = this.timer.milliseconds();
        double error = target - currentValue;
        double deltaTime = time - prevTime;

        double proportionalTerm = kp * error;
        integral += error * deltaTime;
        double integralTerm = ki * integral;
        double derivativeTerm = kd * ((error - prevError) / deltaTime);

        double output = proportionalTerm + integralTerm + derivativeTerm;

        prevError = error;
        prevTime = time;

        return output;
    }


}
