package org.firstinspires.ftc.teamcode.opmodes.Auto;

import static com.pedropathing.ivy.commands.Commands.conditional;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static com.pedropathing.ivy.pedro.PedroCommands.hold;


import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.config.CommandOpMode;
import org.firstinspires.ftc.teamcode.config.robot.Robot;
import org.firstinspires.ftc.teamcode.config.subsystems.Sensors;

import static org.firstinspires.ftc.teamcode.config.paths.hive2Tip.*;

@Autonomous(name="Two Tip Push")
public class twoTipPush extends CommandOpMode {
    Robot robot;

    boolean oneFailed = false;
    boolean twoFailed = false;

    int limelightWaitTime = 500;

    @Override
    public void init() {
        robot = new Robot(hardwareMap);
        robot.drivetrain.follower.setPose(startPose);
        robot.drivetrain.follower.update();
        robot.sensors.llOn();


        //multipleTelemetry = new MultipleTelemetry(FtcDashboard.getInstance().getTelemetry(), telemetry);
        robot.intake.block();

        schedule(
                sequential(
                        instant(() -> robot.flywheel.setTarget(1600)),
                        instant(robot.flywheel::activate),
                        parallel(
                                //follow(robot.drivetrain.follower, shootingPreloads()).with(),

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
                        waitMs(2000),
                        robot.unshoot(),
                        robot.intake.start(),
                        follow(robot.drivetrain.follower, aligningFour()),
                        race(
                                follow(robot.drivetrain.follower, intakeFour()),
                                waitMs(1000)
                        ),
                        waitMs(500),
                        follow(robot.drivetrain.follower, goBackFour()),
                        waitMs(500),
                        race(
                                follow(robot.drivetrain.follower, intakeFour()),
                                waitMs(1000)
                        ),
                        waitMs(500),
                        follow(robot.drivetrain.follower, goBackFour()),
                        robot.intake.stop(),
                        follow(robot.drivetrain.follower, shootFour()),
                        instant(() -> robot.flywheel.setTarget(1550)),

                        ///if onefailed is on (as set by the beginning init loop), then skip and just do assurance shots
                        conditional(
                                () -> oneFailed,
                                race(
                                        sequential(
                                                waitUntil(() -> (robot.sensors.getAprilTag() == Sensors.AprilTag.RED_AUDIENCE) || (robot.sensors.getAprilTag() == Sensors.AprilTag.BLUE_FIELD)),
                                                instant(() -> oneFailed = true)
                                        ),
                                        ///TODO: tune wait time
                                        sequential(
                                                waitMs(limelightWaitTime),
                                                instant(() -> oneFailed = false)
                                        )

                                ),
                                waitMs(10)
                        ),



                        conditional(
                                () -> (oneFailed),
                                sequential(
                                        instant(robot.flywheel::activate),
                                        robot.shoot()
                                        ),
                                waitMs(10)
                        ),
                        follow(robot.drivetrain.follower, getReadyFlower1()).with(
                                waitUntil(() -> robot.drivetrain.follower.completion() > .5).then(
                                        instant(robot.flywheel::activate)
                                )

                        ),
                        conditional(
                                () -> (oneFailed),
                                sequential(
                                        waitMs(10)
                                ),
                                sequential(
                                        robot.shoot()
                                )
                        ),

                        instant(() -> robot.intake.start()),
                        parallel(
                            race(
                                follow(robot.drivetrain.follower, intakeFlower1()),
                                waitMs(3000)
                            ),
                            sequential(
                                    waitMs(500),
                                    instant(() -> robot.intake.flower())
                            )
                        ),
                        waitMs(2000),
                        instant(robot.flywheel::activate),
                        parallel(
                                sequential(
                                        waitMs(500),
                                        instant(() -> robot.intake.unflower())
                                ),
                            follow(robot.drivetrain.follower, shootFlower1())
                        ),
                        robot.shoot(),
                        parallel(
                                follow(robot.drivetrain.follower, getReadyFlower2()),
                                sequential(
                                        waitMs(1000),
                                        instant(() -> robot.intake.flower())
                                )
                        ),
                        robot.intake.start(),
                        follow(robot.drivetrain.follower, intakeFlower2()),
                        waitMs(1500),
                        parallel(
                                sequential(
                                        waitMs(500),
                                        instant(() -> robot.intake.unflower())
                                ),
                                follow(robot.drivetrain.follower, getReadyToPush())
                        ),
                        follow(robot.drivetrain.follower, pushing()),
                        //robot.intake.stop(),
                        follow(robot.drivetrain.follower, readyShootFlower2()),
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
                        conditional(
                                () -> twoFailed,
                                waitMs(10),
                                race(
                                        sequential(
                                                waitUntil(() -> (robot.sensors.getAprilTag() == Sensors.AprilTag.BLUE_AUDIENCE) || (robot.sensors.getAprilTag() == Sensors.AprilTag.RED_FIELD)),
                                                instant(() -> twoFailed = true)
                                        ),
                                        ///TODO: tune wait time
                                        sequential(
                                                waitMs(limelightWaitTime),
                                                instant(() -> twoFailed = false)
                                        )

                                )
                        ),



                        conditional(
                                () -> (twoFailed),
                                sequential(
                                        instant(robot.flywheel::activate),
                                        robot.shoot(),
                                        follow(robot.drivetrain.follower, parking()).with(
                                                robot.unshoot())

                                ),
                                sequential(
                                        follow(robot.drivetrain.follower, makeLastTip()).with(
                                                waitUntil(() -> robot.drivetrain.follower.completion() > .5).then(
                                                        instant(robot.flywheel::activate)
                                                )

                                        ),
                                        robot.shoot(),
                                        follow(robot.drivetrain.follower, otherParking()).with(
                                                robot.unshoot())


                                )
                        )


                ));
    }

    @Override
    public void init_loop() {
        if (gamepad1.xWasPressed()) {
            oneFailed = !oneFailed;
        }

        if(gamepad1.circleWasPressed()){
            twoFailed = !twoFailed;
        }
        telemetry.addData("apriltag?", robot.sensors.getAprilTag());
        telemetry.addData("assume first failed? (corner four needed to tip): ", oneFailed);
        telemetry.addData("assume second tip failed? (flower #2 is needed to tip): ", twoFailed);
        telemetry.update();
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
        telemetry.addData("first failed?", oneFailed);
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
