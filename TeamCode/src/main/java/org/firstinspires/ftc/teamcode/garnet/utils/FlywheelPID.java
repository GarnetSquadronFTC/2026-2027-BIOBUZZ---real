package org.firstinspires.ftc.teamcode.garnet.utils;

public class FlywheelPID extends PIDController {

    public FlywheelPID(double kp, double ki, double kd) {
        super(kp, ki, kd);
    }
    @Override
    public double calculate(double vel) {
        double error = target - vel;

        double proportionalTerm = kp * (error - prevError);
        double integralTerm = ki * error;
        double derivativeTerm = kd * ((error - 2*prevError + prevPrevError));

        double output = (proportionalTerm + integralTerm + derivativeTerm);

        prevPrevError = prevError;
        prevError = error;

        return output;
    }
}
