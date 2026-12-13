package org.firstinspires.ftc.teamcode.opmodes.Auto;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.config.CommandOpMode;
import org.firstinspires.ftc.teamcode.config.robot.Robot;

import static org.firstinspires.ftc.teamcode.config.paths.hive1Tip.*;
@Autonomous(name="One Tip + Push :(")
public class oneTipPush extends CommandOpMode {
    Robot robot;

    @Override
    public void init() {
        robot = new Robot(hardwareMap);
        robot.drivetrain.follower.setPose(startPose);
        robot.drivetrain.follower.update();

        //multipleTelemetry = new MultipleTelemetry(FtcDashboard.getInstance().getTelemetry(), telemetry);
        robot.intake.block();

        schedule(
//                Commands.infinite(robot::periodic),
//                Commands.infinite(() -> {

//                    telemetry.addData("Shooter Velocity: ", robot.flywheel.getVelocity());
//                    telemetry.addData("Shooter Target", robot.flywheel.getTarget());
//                    telemetry.update();
//                }),
                sequential(
                        parallel(
                                instant(() -> robot.flywheel.setTarget(1580)),
                                instant(robot.flywheel::activate)
                        ),
                        instant(robot.intake::unblock),
                        waitMs(1000),
                        robot.intake.start(),
                        waitMs(3000),
                        robot.unshoot(),
                        robot.intake.stop(),
                        follow(robot.drivetrain.follower, alignToPush()),
                        follow(robot.drivetrain.follower, pushing()).until(() -> robot.drivetrain.follower.completion() > 0.95),
                        follow(robot.drivetrain.follower, leaving())
                ));
    }

    @Override
    public void init_loop() {
        if (gamepad1.xWasPressed()) {
        }

    }

    @Override
    public void start() {

    }

    @Override
    public void loop(){
        robot.drivetrain.follower.update();
        robot.periodic();
        Scheduler.execute();

        telemetry.addData("Shooter Velocity: ", robot.flywheel.getVelocity());
        telemetry.addData("Shooter Target", robot.flywheel.getTarget());
        telemetry.addData("Completeion Mode", robot.drivetrain.follower.completion());
        telemetry.addData("servo", robot.intake.blocker.getPosition());
        telemetry.addData("X", robot.drivetrain.follower.pose().x());
        telemetry.addData("Y", robot.drivetrain.follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(robot.drivetrain.follower.pose().heading()));
        telemetry.addData("Follower Mode", robot.drivetrain.follower.mode());
        telemetry.update();
    }

    @Override
    public void stop(){
        robot.startPose = robot.drivetrain.follower.pose();
    }
}
