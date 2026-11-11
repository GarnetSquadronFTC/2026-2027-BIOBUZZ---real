package org.firstinspires.ftc.teamcode.garnet.hardware;

import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    //hardware names
    public String IntakeName = "intakeMotor";
    public String TransferName = "transferMotor";

    //hardware variables
    public GarnetMotor intakeMotor;
    public GarnetMotor transferMotor;



    public Intake(HardwareMap hardwareMap){
        intakeMotor = new GarnetMotor(hardwareMap, IntakeName);
        transferMotor = new GarnetMotor(hardwareMap, TransferName);

        intakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        transferMotor.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void RunIntake(Double TargetRPM){
        intakeMotor.setVelocity(TargetRPM);
        transferMotor.setVelocity(TargetRPM);
    }
}
