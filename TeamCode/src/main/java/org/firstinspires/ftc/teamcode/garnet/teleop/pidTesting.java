package org.firstinspires.ftc.teamcode.garnet.teleop;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.garnet.hardware.GarnetMotor;
import org.firstinspires.ftc.teamcode.garnet.utils.FlywheelPID;
import org.firstinspires.ftc.teamcode.garnet.utils.MathUtils;

@TeleOp(name = "pid")
public class pidTesting extends OpMode {
    //hardware classes
//    public OutTake outTake;
//    public Intake intake;
    public GarnetMotor testMotor;



    public FlywheelPID velPID;
    //global vars
    public static double target;


    // 290 286 289 289

    //pedro variables
    Follower follower;

    double kp = .1; //1
    double ki = 10; //21
    double kd = 0;

    @Override
    public void init() {
        //init hardware classes
//        outTake = new OutTake(hardwareMap);
//        intake = new Intake(hardwareMap);
        testMotor = new GarnetMotor(hardwareMap, "testmotor");
        velPID = new FlywheelPID(kp, ki, kd);
        target = 60;
        velPID.setTarget(target);

        //stuff for pedro
//        follower = Constants.create(hardwareMap);

        //tune



    }

    //public void start(){
//        double bestK = 0.1;
//        double bestI = 0;
//        double bestD = 0;

//        double BestTime = 10000.0;
//
//        double time = 0;
//        for(double target = 0.1; target < 1; target += 0.05){
//            velPID.setTarget(target);
//            double output = velPID.calculate(testMotor.GetRpm()/100);
//            while(target != output){
//                time += 0.01;
//                output = velPID.calculate(testMotor.GetRpm()/100);
//                testMotor.setPower(output);
//                telemetry.addData("time",time);
//                telemetry.addData("target", velPID.getTarget());
//                telemetry.addData("output", output);
//                telemetry.update();
//            }
//        }
//    }


    @Override
    public void loop() {
        if(gamepad1.dpadUpWasPressed()){
            ki += 0.01;
        }
        if(gamepad1.dpadDownWasPressed()){
            ki -= 0.01;
        }
        if(gamepad1.dpadLeftWasPressed()){
            ki -= 0.1;
        }
        if(gamepad1.dpadRightWasPressed()){
            ki += 0.1;
        }
        if(gamepad1.yWasPressed()){
            kd += 0.01;
        }
        if(gamepad1.aWasPressed()){
            kd -= 0.01;
        }
        if(gamepad1.xWasPressed()){
            kd -= 0.1;
        }
        if(gamepad1.bWasPressed()){
            kd += 0.1;
        }

        if(gamepad1.rightBumperWasPressed()){
            kp += 0.01;
        }
        if(gamepad1.leftBumperWasPressed()){
            kp -= 0.01;
        }
        if(gamepad1.leftTriggerWasPressed()){
            kp -= 0.1;
        }
        if(gamepad1.rightTriggerWasPressed()){
            kp += 0.1;
        }
        velPID.seti(ki);
        velPID.setP(kp);
        velPID.setD(kp);
        double output = velPID.calculate(testMotor.GetRpm());
        telemetry.addData("power", output);
        telemetry.addData("error", velPID.GetError());
        telemetry.addData("Target", target);
        telemetry.addData("rpm", testMotor.GetRpm());
        telemetry.addData("i", ki);
        telemetry.addData("p", kp);
        telemetry.addData("d", kd);


        testMotor.setPower(MathUtils.clamp(-1.0, 1.0, output));
        //auto tuner
//        if ()
//        if (gamepad1.dpad_up) {
//            target += 0.05;
//            velPID.setTarget(target);
//        } if (gamepad1.dpad_down) {
//            target -= 0.05;
//            velPID.setTarget(target);
//        }


        //defines the inputs for the functions of the robot, not that deep
        //              aka >>>>>>>>INPUTS!!!!!!<<<<<<
//        boolean startIntake = gamepad1.a;
//        boolean startFlyWheel = gamepad1.b;
//        boolean raiseHood = gamepad1.dpad_up;
//        boolean lowerHood = gamepad1.dpad_down;
        //don't worry guys, I'm gonna make a thing to do this better and stuff for flywheel going in a better way or smth idk

        //all this vvv could prolly be put in movement but like, whose checking, and its inputs
//        double forward = -gamepad1.left_stick_y;
//        double lateral = -gamepad1.left_stick_x;
//        double turn = -gamepad1.right_stick_x;
        //this is for headless
//        DrivePowers powers = ManualDrive.fieldCentric(
//                -gamepad1.left_stick_y,
//                -gamepad1.left_stick_x,
//                -gamepad1.right_stick_x,
//                follower.pose().heading()
//        );

        // doing moving stuff and stuff
        //           aka >>>OUPUTS!!!!<<<<<
//        if(startIntake){intake.RunIntake(500.0);}
//
//        if(startFlyWheel){outTake.RunFlywheel(1000.0,0.5);}
//
//        if(raiseHood) {outTake.MoveHood(5.0);
//        } else if(lowerHood) {outTake.MoveHood(-5.0);}

        //robot can move so uh
        //   >>>>>>MOVEMENT!!!!<<<<<<<
//        ManualDrive.driveOrHold(follower, powers);



        //logging and stuff for telemetry
        //     >>>>>TELEMETRY!!!<<<<<<<

        telemetry.update();
        //maybe I could keep .update at the end, keep that in mind
//        follower.update();
    }
    //hardware class names
}
