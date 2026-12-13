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

@Autonomous(name="Two Tip :)")
public class twoTipPush extends CommandOpMode {
    Robot robot;

    boolean oneFailed = false;

    int shooterSpeed = 1560;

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
                        instant(() -> robot.flywheel.setTarget(shooterSpeed)),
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
                        waitMs(1500),
                        follow(robot.drivetrain.follower, aligningFour()).with(
                                robot.unshoot()
                        ),
                        race(
                                sequential(
                                        follow(robot.drivetrain.follower, intakeFour()),
                                        waitMs(500)
                                ),

                                waitMs(1000)
                        ),

                        race(
                                follow(robot.drivetrain.follower, goBackFour()),
                                //tune this?
                                waitMs(300)
                        ),
                        race(
                                sequential(
                                        follow(robot.drivetrain.follower, intakeFour()),
                                        waitMs(500)
                                ),

                                waitMs(1000)
                        ),
                        parallel(
                                follow(robot.drivetrain.follower, goBackFour()),
                                sequential(
                                        waitMs(1000),
                                        robot.intake.stop()
                                        )
                        ),

                        follow(robot.drivetrain.follower, shootFour()),
                        //instant(() -> robot.flywheel.setTarget(1550)),

                        ///if onefailed is on (as set by the beginning init loop), then skip and just do assurance shots
                        conditional(
                                () -> oneFailed,
                                waitMs(10),
                                race(
                                        sequential(
                                                waitUntil(() -> (robot.sensors.getAprilTag() == Sensors.AprilTag.RED_AUDIENCE) || (robot.sensors.getAprilTag() == Sensors.AprilTag.BLUE_FIELD)),
                                                instant(() -> oneFailed = true)
                                        ),
                                        ///TODO: tune wait time
                                        sequential(
                                                waitMs(300),
                                                instant(() -> oneFailed = false)
                                        )

                                )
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
                                waitUntil(() -> robot.drivetrain.follower.completion() > .3).then(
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
                        instant(() -> robot.flywheel.setTarget(shooterSpeed - 10)),
                        parallel(
                            race(
                                    parallel(
                                            follow(robot.drivetrain.follower, intakeFlower1())
                                            //waitMs(1000)

                                    ),
                                    sequential(
                                            //if robot doesnt finish in 1500, stop
                                            waitMs(2000),
                                            instant(() -> robot.drivetrain.follower.stop())
                                    )
                            ),
                            sequential(
                                    instant(robot.flywheel::activate),
                                    waitMs(500),
                                    instant(() -> robot.intake.flower()),
                                    robot.shoot(3000)
                            )
                        ),
                        //waitMs(2000),
//                        parallel(
//                                sequential(
//                                        waitMs(500),
//                                        instant(() -> robot.intake.unflower())
//                                ),
//                            follow(robot.drivetrain.follower, shootFlower1())
//                        ),
//                        robot.shoot(),
                        parallel(
                                follow(robot.drivetrain.follower, getReadyFlower2()),
                                sequential(
                                        waitMs(2100),
                                        instant(() -> robot.intake.flower())
                                ),
                                sequential(
                                        waitMs(1500),
                                        instant(() -> robot.unshoot())
                                )
                        ),
                        robot.intake.start(),
                        race(
                                sequential(
                                        follow(robot.drivetrain.follower, intakeFlower2())
                                ),
                                waitMs(1500)
                        ),
                        waitMs(800),
                        parallel(
                                sequential(
                                        waitMs(1000),
                                        instant(() -> robot.intake.unflower())
                                ),
                                follow(robot.drivetrain.follower, backUpFlower2())
                        ),
                        //follow(robot.drivetrain.follower, pushing()),
                        //robot.intake.stop(),
                        instant(() -> robot.flywheel.setTarget(shooterSpeed + 10)),
                        robot.intake.stop(),
                        follow(robot.drivetrain.follower, shootFlower2()).with(
                                parallel(
                                        waitUntil(() -> robot.drivetrain.follower.completion() > .4).then(
                                                        instant(robot.flywheel::activate)
                                        )
                                )

                        ),
                        robot.shoot(),
                        follow(robot.drivetrain.follower, parking()).with(
                                robot.unshoot())
                ));
    }

    @Override
    public void init_loop() {
        if (gamepad1.xWasPressed()) {
            oneFailed = !oneFailed;
        }
        if (gamepad1.dpadUpWasPressed()) {
            shooterSpeed += 5;
        }
        if (gamepad1.dpadDownWasPressed()) {
            shooterSpeed -= 5;
        }
        telemetry.addData("apriltag?", robot.sensors.getAprilTag());
        telemetry.addData("shooterspeed?", shooterSpeed);
        telemetry.addData("assume first failed? (corner four needed to tip): ", oneFailed);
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
