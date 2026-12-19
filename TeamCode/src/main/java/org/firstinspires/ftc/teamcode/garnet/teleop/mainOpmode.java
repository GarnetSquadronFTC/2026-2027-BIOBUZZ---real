package org.firstinspires.ftc.teamcode.garnet.teleop;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.garnet.hardware.Intake;
import org.firstinspires.ftc.teamcode.garnet.hardware.OutTake;
import org.firstinspires.ftc.teamcode.pedro.Constants;


@TeleOp(name="touse maker")
public class mainOpmode extends OpMode {
    OutTake out;
    Intake in;
    Follower follower;
    @Override
    public void init() {
        //pedro stuff
        follower = Constants.create(hardwareMap);

        //sub sys
        out = new OutTake(hardwareMap);
        in = new Intake(hardwareMap);


    }
    boolean flywheelOn = false;
    @Override
    public void loop() {
        //inputs
        if (gamepad1.aWasPressed()){
            flywheelOn = !flywheelOn;
        }

        boolean intakeOn = gamepad1.right_bumper;
        boolean dumpIntake = gamepad1.left_bumper;

        //outputs
        if (flywheelOn){out.RunFlywheel(6000.0,10.0);}else {out.stopFlyWheel();}
        if (intakeOn){in.RunIntake();}else{in.StopIntake();}
        //edge the buzz balls
        if (dumpIntake){in.RunRevIntake();}else{in.StopIntake();}


        //telemetry
        telemetry.addData("intake", intakeOn);
        telemetry.addData("fly wheel", flywheelOn);
        telemetry.addData("fly speed", out.flyWheelMotor.GetRpm());

        //movement
        follower.manual(
                -gamepad1.left_stick_y,
                gamepad1.left_stick_x,
                gamepad1.right_stick_x
        );

        follower.update();
    }
}
