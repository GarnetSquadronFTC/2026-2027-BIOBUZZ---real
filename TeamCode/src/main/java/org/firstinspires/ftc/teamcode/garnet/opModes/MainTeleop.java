package org.firstinspires.ftc.teamcode.garnet.opModes;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.garnet.hardware.Intake;
import org.firstinspires.ftc.teamcode.garnet.hardware.OutTake;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name = "touse maker")
public class MainTeleop extends OpMode {
    //hardware classes
    public OutTake outTake;
    public Intake intake;

    //pedro variables
    Follower follower;

    @Override
    public void init() {
        //init hardware classes
        outTake = new OutTake(hardwareMap);
        intake = new Intake(hardwareMap);


        //stuff for pedro
        follower = Constants.create(hardwareMap);

    }



    @Override
    public void loop() {
        //defines the inputs for the functions of the robot, not that deep
        //              aka >>>>>>>>INPUTS!!!!!!<<<<<<
        boolean startIntake = gamepad1.a;
        boolean startFlyWheel = gamepad1.b;
        //dont worry guys, im gonna make a thing to do this better and stuff for flywheel going in a better way or smth idk

        //all this vvv could prolly be put in movement but like, whose checking, and its inputs
//        double forward = -gamepad1.left_stick_y;
//        double lateral = -gamepad1.left_stick_x;
//        double turn = -gamepad1.right_stick_x;
        //this is for headless
        DrivePowers powers = ManualDrive.fieldCentric(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x,
                follower.pose().heading()
        );

        // doing moving stuff and stuff
        //           aka >>>OUPUTS!!!!<<<<<
        if(startIntake){
            intake.SpinUpIntake(500.0,0.5);
        }
        if(startFlyWheel){
            outTake.SpinUpFlywheel(1000.0,0.5);
        }

        //robot can move so uh
        //   >>>>>>MOVEMENT!!!!<<<<<<<
        ManualDrive.driveOrHold(follower, powers);



        //logging n'stuff for telemetry
        //     >>>>>TELEMETRY!!!<<<<<<<


        //maybe i could keep .update at the end, keep that in mind
        follower.update();

    }

    //hardware class names

}
