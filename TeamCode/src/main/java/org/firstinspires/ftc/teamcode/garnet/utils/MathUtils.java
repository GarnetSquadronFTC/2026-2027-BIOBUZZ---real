package org.firstinspires.ftc.teamcode.garnet.utils;

public class MathUtils {
    public static double norm(double min, double max, double value){
        return 1-((value - min)/(max-min));
    }
    public static double clamp(double min, double max, double value) {
        if (value > max) {
            return max;
        } else if (value < min) {
            return min;
        } else {
            return value;
        }
    }

}
