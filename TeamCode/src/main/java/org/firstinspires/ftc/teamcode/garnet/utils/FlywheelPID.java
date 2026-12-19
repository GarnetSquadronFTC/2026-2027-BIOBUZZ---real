package org.firstinspires.ftc.teamcode.garnet.utils;

public class FlywheelPID extends PIDController {

    double error;
    double prev_out = 0;
    public FlywheelPID(double kp, double ki, double kd) {
        super(kp, ki, kd);
    }
    @Override
    public double calculate(double vel) {
        error = target - vel;

        double proportionalTerm = kp * (error - prevError);
        double integralTerm = ki * error;
        double derivativeTerm = kd * ((error - 2*prevError + prevPrevError));

        double output = (proportionalTerm + integralTerm + derivativeTerm);

        prevPrevError = prevError;
        prevError = error;

        double temp = prev_out;
        prev_out = temp + output;

        return prev_out;
    }
    public double GetError(){
        return error;
    }
    public void setP(double p){
        kp = p;
    }
    public void seti(double i){
        ki = i;
    }
    public void setD(double d) {
        kd = d;
    }
}
