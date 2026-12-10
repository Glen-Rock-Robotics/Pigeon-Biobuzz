package org.firstinspires.ftc.teamcode.config.subsystems;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.CommandBuilder;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

@Disabled
public class Intake {

    private DcMotorEx intake;
    private Servo flowerLeft, flowerRight;
    public Servo blocker;

    public boolean intakeOn = false;
    public boolean flowerEngaged = false;

    public Intake(HardwareMap hardwareMap) {
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        intake.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        blocker = hardwareMap.get(Servo.class, "stopperServo");
        flowerLeft = hardwareMap.get(Servo.class, "flowerServoLeft");
        flowerRight = hardwareMap.get(Servo.class, "flowerServo");
        flowerRight.setDirection(Servo.Direction.REVERSE);
    }


    public void flowerCustom(double servoPos){
        ///TODO: change servos or something because they are travelling in opposite directions
        flowerLeft.setPosition(servoPos);
        flowerRight.setPosition(servoPos);
    }

    public void flowerZero(double servoPos){
        flowerCustom(0);
    }
    public void flower(){
        flowerCustom(0.105);
        flowerEngaged = true;
    }

    public void upperflower(){
        flowerCustom(0.1);
        flowerEngaged = true;
    }

    public void unflower(){
        flowerCustom(.65);
        flowerEngaged = false;
    }

    public Command start(){
        //return instant(() -> intake.setPower(1));
        return instant(() -> intake.setVelocity(2000));
    }

    public Command stop(){
        return instant(() -> intake.setPower(0));
    }

    public Command reverse(){
        return instant(() -> intake.setPower(-1));
    }

    public void block(){
        blocker.setPosition(0.35);
    }

    public void unblock(){
        blocker.setPosition(0.5);
    }
}
