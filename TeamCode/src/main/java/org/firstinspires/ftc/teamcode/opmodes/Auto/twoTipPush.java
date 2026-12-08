package org.firstinspires.ftc.teamcode.opmodes.Auto;

import static com.pedropathing.ivy.commands.Commands.conditional;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.config.CommandOpMode;
import org.firstinspires.ftc.teamcode.config.robot.Robot;
import org.firstinspires.ftc.teamcode.config.subsystems.Sensors;

import static org.firstinspires.ftc.teamcode.config.paths.hive2Tip.*;

@Autonomous(name="Two Tip Push")
public class twoTipPush extends CommandOpMode {
    Robot robot;

    boolean startTwoTip = false;

    @Override
    public void init() {
        robot = new Robot(hardwareMap);
        robot.drivetrain.follower.setPose(startPose);
        robot.drivetrain.follower.update();
        robot.sensors.llOn();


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
                                //follow(robot.drivetrain.follower, shootingPreloads()).with(),
                                instant(() -> robot.flywheel.setTarget(1600)),
                                instant(robot.flywheel::activate),
                                follow(robot.drivetrain.follower, ready())
                        ),
                        race(
                                waitMs(1000),
                                waitUntil(() -> robot.flywheel.atTarget())
                        ),
                        parallel(
                                instant(robot.intake::unblock),
                                robot.intake.start()
                        ),
                        waitMs(1200),
                        robot.unshoot(),
                        robot.intake.start(),
                        follow(robot.drivetrain.follower, aligningFour()),
                        race(
                                follow(robot.drivetrain.follower, intakeFour()),
                                waitMs(1000)
                        ),
                        waitMs(1000),
                        follow(robot.drivetrain.follower, goBackFour()),
                        race(
                                follow(robot.drivetrain.follower, intakeFour()),
                                waitMs(1000)
                        ),
                        waitMs(1000),
                        follow(robot.drivetrain.follower, goBackFour()),
                        robot.intake.stop(),
                        follow(robot.drivetrain.follower, shootFour()),
                        instant(() -> robot.flywheel.setTarget(1550)),

                        conditional(
                                ///TODO: double check condition
                                () -> (robot.sensors.getAprilTag() == Sensors.AprilTag.RED_AUDIENCE) || (robot.sensors.getAprilTag() == Sensors.AprilTag.BLUE_FIELD),
                                sequential(
                                        robot.shoot()
                                ),
                                sequential(
                                        //waitMs(10),
                                        instant(() -> startTwoTip = true)
                                )
                        ),

                        follow(robot.drivetrain.follower, getReadyFlower1()).with(
                                waitUntil(() -> robot.drivetrain.follower.completion() > .5).then(
                                        instant(robot.flywheel::activate)
                                )

                        ),

                        instant(() -> robot.intake.flower()),
                        conditional(
                                () -> (startTwoTip),
                                sequential(
                                        robot.shoot()
                                ),
                                sequential(
                                        waitMs(10)
                                )
                        ),

                        instant(() -> robot.intake.start()),
                        follow(robot.drivetrain.follower, intakeFlower1()),
                        instant(robot.flywheel::activate),
                        follow(robot.drivetrain.follower, shootFlower1()),
                        robot.shoot(),
                        follow(robot.drivetrain.follower, getReadyFlower2()),
                        robot.intake.start(),
                        instant(() -> robot.intake.flower()),
                        follow(robot.drivetrain.follower, intakeFlower2()),
                        waitMs(1500),
                        follow(robot.drivetrain.follower, getReadyToPush()),
                        instant(() -> robot.intake.unflower()),
                        follow(robot.drivetrain.follower, pushing()),
                        //robot.intake.stop(),
                        follow(robot.drivetrain.follower, shootFlower2()).with(
                                parallel(
                                        waitUntil(() -> robot.drivetrain.follower.completion() > .5).then(
                                                parallel(
                                                        instant(robot.flywheel::activate),
                                                        instant(() -> robot.intake.unflower())
                                                )
                                        )
                                )

                        ),//.until(() -> robot.drivetrain.follower.completion() > .8),
                        robot.shoot(),
                        follow(robot.drivetrain.follower, parking()).with(
                                robot.unshoot())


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
