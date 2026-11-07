package org.firstinspires.ftc.teamcode.garnet.opModes;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.garnet.hardware.GarnetMotor;
import org.firstinspires.ftc.teamcode.garnet.hardware.GarnetServo;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp (name = "do you have your drivers license? yes")
public class Movement extends OpMode {
    private Follower follower;


    int number = 10;

    GarnetServo left = null;
    GarnetServo right = null;


    @Override
    public void init()
    {
        follower = Constants.create(hardwareMap);
        follower.setX(0);
        follower.setY(0);

        right = new GarnetServo(hardwareMap,"RServo");
        left = new GarnetServo(hardwareMap,"LServo");
//        left.SetPosition(90);
        left.setDirection(Servo.Direction.REVERSE);
    }

    @Override
    public void loop() {
        telemetry.addData("x", follower.pose().x());
        telemetry.addData("y", follower.pose().y());

//        telemetry.addData("left", left.GetPosition());
//        telemetry.addData("right", right.GetPosition());
//        if(gamepad1.a){
//            telemetry.addData("a",true);
//            left.SetPosition(90);
//            right.SetPosition(10);
//        }
//        if (gamepad1.b){
//            telemetry.addData("b",true);
//            left.SetPosition(0);
//            right.SetPosition(0);
//
//        }
        if(follower == null){
            telemetry.addData("null", true);

        }else{
            telemetry.addData("null", false);
        }
        telemetry.update();

        double forward = -gamepad1.left_stick_y;
        double lateral = -gamepad1.left_stick_x;
        double turn = -gamepad1.right_stick_x;

        follower.manual(forward, lateral, turn);
//        follower.manual(1, 1, 1);

        follower.update();
    }
}
