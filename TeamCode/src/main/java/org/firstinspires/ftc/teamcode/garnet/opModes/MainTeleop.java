package org.firstinspires.ftc.teamcode.garnet.opModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.garnet.hardware.Intake;
import org.firstinspires.ftc.teamcode.garnet.hardware.OutTake;

@TeleOp(name = "touse maker")
public class MainTeleop extends OpMode {
    //hardware classes
    public OutTake outTake;
    public Intake intake;

    @Override
    public void init() {
        //init hardware classes
        outTake = new OutTake(hardwareMap);
        intake = new Intake(hardwareMap);

    }

    //defines the inputs for the functions of the robot, not that deep
    //              aka INPUTS!!!!!!
    boolean startIntake = gamepad1.a;
    boolean startFlyWheel = gamepad1.b;
    //dont worry guys, im gonna make a thing to do this better and stuff for flywheel going in a better way or smth idk


    //

    @Override
    public void loop() {

    }

    //hardware class names

}
