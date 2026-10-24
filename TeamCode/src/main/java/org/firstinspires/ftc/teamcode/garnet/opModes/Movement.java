package org.firstinspires.ftc.teamcode.garnet.opModes;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.garnet.hardware.GarnetServo;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp (name = "do you have your drivers license? yes")
public class Movement extends OpMode {
    private Follower follower;
    GarnetServo left;
    GarnetServo right;
    @Override
    public void init()
    {
        follower = Constants.create(hardwareMap);
        right = new GarnetServo(hardwareMap,"RServo");
        left = new GarnetServo(hardwareMap,"LServo");
    }

    @Override
    public void loop() {
        telemetry.addData("left", left.GetPosition());
        telemetry.addData("right", right.GetPosition());
        if(gamepad1.a){
            telemetry.addData("a",true);
            right.SetPosition(90);
            left.SetPosition(90);
        }
        if (gamepad1.b){
            telemetry.addData("b",true);
            right.SetPosition(0);
            left.SetPosition(0);

        }
        if(follower == null){
            telemetry.addData("null", true);

        }else{
            telemetry.addData("null", false);
        }
        telemetry.update();

        double forward = -gamepad1.left_stick_y;
        double lateral = gamepad1.left_stick_x;
        double turn = gamepad1.right_stick_x;

        follower.manual(forward, lateral, turn);
//        follower.manual(1, 1, 1);

        follower.update();
    }
}
