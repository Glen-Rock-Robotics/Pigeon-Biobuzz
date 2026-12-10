package org.firstinspires.ftc.teamcode.config.subsystems;


import static com.pedropathing.ivy.pedro.PedroCommands.hold;

import com.pedropathing.controllers.Controller;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.config.pedro.Constants;

public class Drivetrain {
    private DcMotorEx frontLeft, frontRight, backLeft, backRight;
    public Follower follower;
    private boolean hold = false, field = true;
    private boolean lockHeading = false;
    public double headingTargetRadians = 0; //whatever the target heading is

    Controller headingController = Controller.pid(1.75, 0, 0.09); //TODO: tune PID values

    public Drivetrain(HardwareMap hardwareMap/*, Pose start */){
        follower = Constants.create(hardwareMap);
        //follower.setPose(start);

//        frontLeft = hardwareMap.get(DcMotorEx.class, "frontLeft");
//        frontRight = hardwareMap.get(DcMotorEx.class, "frontRight");
//        backLeft = hardwareMap.get(DcMotorEx.class, "backLeft");
//        backRight = hardwareMap.get(DcMotorEx.class, "backRight");
////
////        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
////        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
////        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
////        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//
//        backRight.setDirection(DcMotor.Direction.REVERSE);
//        //frontLeft.setDirection(DcMotor.Direction.REVERSE);
//        frontRight.setDirection(DcMotor.Direction.REVERSE);
    }

    private static double signedSquare(double raw) {
        return Math.signum(raw) * Math.pow(raw, 2);
    }

    /*
    public void movingAutoAlign(){
        DrivePowers powers = ManualDrive.headingLock(
                follower,
                Constants.foresightConfig.headingFeedback.get(),
                new DrivePowers(
                        -gamepad1.left_stick_y,
                        -gamepad1.left_stick_x,
                        -gamepad1.right_stick_x
                ),
                autoAlign(),
                Constants.foresightConfig.headingBrakeCoefficients.get().x(),
                Constants.foresightConfig.headingBrakeCoefficients.get().y(),
                0.5
        );
        follower.manual(powers);
    }*/

    public double autoAlign() {

        double x = follower.pose().x();
        double y = follower.pose().y();

        double botAngle = Math.toDegrees(follower.pose().heading());

        //double aimPosX = 0;
        //double aimPosY = 0;
        double angleOne;
        double angleTwo;

        if (y < 72) {
            /*
            if (x > 48 && x < 68 && y > 12) {
                if (x < 55) {
                    angleOne = Math.toDegrees(Math.atan2(60 - y, 67 - x)) + 180;
                } else {
                    angleOne = Math.toDegrees(Math.atan2(60 - y, 48 - x)) + 180;
                }
            }*/
                angleOne = Math.toDegrees(Math.atan2(52 - y, 48 - x)) + 180;
                angleTwo = Math.toDegrees(Math.atan2(52 - y, 68 - x)) + 180;
                angleOne = (angleOne + angleTwo) * .5;

        }else {
            /*
            if (x > 48 && x < 68 && y < 132) {
                if (x < 55) {
                    angleOne = Math.toDegrees(Math.atan2(80 - y, 67 - x)) + 180;
                } else {
                    angleOne = Math.toDegrees(Math.atan2(80 - y, 48 - x)) + 180;
                }
            }*/
                angleOne = Math.toDegrees(Math.atan2(88 - y, 48 - x)) + 180;
                angleTwo = Math.toDegrees(Math.atan2(88 - y, 68 - x)) + 180;
                angleOne = (angleOne + angleTwo) * .5;

        }



       /* if(y < 72) {
            if (x > 48 && x < 67) {
                aimPosX = x;
                aimPosY = 60;
                if (y > 12) {
                    if (aimPosX < 55) {
                        aimPosX = 67;
                    } else {
                        aimPosY = 48;
                    }
                }
            } else if (x < 48) {
                aimPosX = 67;
                aimPosY = 50 + 5 / 24 * x;
            } else {
                aimPosX = 48;
                aimPosY = 50 + (77 / 48) * x;
            }
        } else {
            if (x > 48 && x < 67) {
                aimPosX = x;
                aimPosY = 80;
                if (y > 12) {
                    if (aimPosX < 55) {
                        aimPosX = 67;
                    } else {
                        aimPosY = 48;
                    }
                }
            } else if (x < 48) {
                aimPosX = 67;
                aimPosY = 70 + (5 / 24) * x;
            } else {
                aimPosX = 48;
                aimPosY = 70 + (77 / 48) * x;
            } */


        //is the math.todegrees necessary here?
        double aimAngle = angleOne;

        if(aimAngle > 360){
            aimAngle -= 360;
        }else if (aimAngle < 0){
            aimAngle += 360;
        }

        return aimAngle;
    }

    public double distance() {

        double x = follower.pose().x();
        double y = follower.pose().y();

        double botAngle = Math.toDegrees(follower.pose().heading());

        double aimPosX = 0;
        double aimPosY = 0;
        double angleOne;
        double angleTwo;

        if (y < 72) {
            /*
            if (x > 48 && x < 68 && y > 12) {
                if (x < 55) {
                    aimPosX = 67;
                    aimPosY = 60;
                } else {
                    aimPosX = 48;
                    aimPosY = 60;
                }
            } */
            angleOne = Math.toDegrees(Math.atan2(52 - y, 48 - x)) + 180;
            angleTwo = Math.toDegrees(Math.atan2(52 - y, 68 - x)) + 180;
            angleOne = (angleOne + angleTwo) * .5;

            aimPosY = 52;
            aimPosX = x + (aimPosY - y) / Math.tan(Math.toRadians(angleOne));


        } else {
            /*
            if (x > 48 && x < 68 && y < 132) {
                if (x < 55) {
                    aimPosX = 67;
                    aimPosY = 80;
                } else {
                    aimPosX = 48;
                    aimPosY = 80;
                }
            }*/
            angleOne = Math.toDegrees(Math.atan2(88 - y, 48 - x)) + 180;
            angleTwo = Math.toDegrees(Math.atan2(88 - y, 68 - x)) + 180;
            angleOne = (angleOne + angleTwo) * .5;

            aimPosY = 88;
            aimPosX = x + (aimPosY - y) / Math.tan(Math.toRadians(angleOne));


        }
        return Math.sqrt(Math.pow(x - aimPosX, 2) + Math.pow(y - aimPosY, 2));
    }


    public void startDrive(double forward, double lateral, double turn){
        //follower.manual(forward, lateral, turn);

        frontLeft.setPower(forward + lateral + turn);
        backLeft.setPower(forward - lateral + turn);
        frontRight.setPower(forward - lateral - turn);
        backRight.setPower(forward + lateral - turn);

    }

    public void arcadeDrive(double forward, double strafe, double turn/*, Alliance alliance*/) {
        double headingRadians = follower.pose().heading();



        forward = signedSquare(forward);
        strafe = signedSquare(strafe);

        if (lockHeading) {
            turn = -headingController.calculate((AngleUnit.normalizeRadians(headingTargetRadians)) /*target*/, (AngleUnit.normalizeRadians(headingTargetRadians - headingRadians)) /*error*/);
            //turn = -headingController.run();
        } else {
            turn = signedSquare(turn);
        }


        /*if (alliance == Alliance.BLUE) headingRadians += Math.PI;*/

        double x = strafe * Math.cos(headingRadians) + forward * Math.sin(headingRadians);
        double y = strafe * -Math.sin(headingRadians) + forward * Math.cos(headingRadians);
//        double x = strafe;
//        double y = forward;
        y *= 1.1;

        double denominator = Math.max(Math.abs(x) + Math.abs(y) + Math.abs(turn), 1);

        frontLeft.setPower((y + x + turn) / denominator);
        frontRight.setPower((y - x - turn) / denominator);
        backLeft.setPower((y - x + turn) / denominator);
        backRight.setPower((y + x - turn) / denominator);
    }


    public Command turnTo(double targetHeading){
        return hold(follower, new Pose(follower.pose().x(), follower.pose().y(), targetHeading));
    }

    public Command faceHive(){
        return turnTo(headingTargetRadians);
    }

    public void periodic(){
        headingTargetRadians = Math.toRadians(autoAlign());
        follower.update();
    }

}
