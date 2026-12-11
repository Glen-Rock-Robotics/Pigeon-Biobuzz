package org.firstinspires.ftc.teamcode.config.paths;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;

public class hive2TipOptimized {
    public static final PoseFactory poseFactory = PoseFactory.degrees();

    public static final Pose startPose = poseFactory.of(7.5, 14, 270);

    public static final Pose shootPreloads = poseFactory.of(14.1, 15, 223);
    public static final Pose getReadyFour = poseFactory.of(7.5, 20, 270);
    public static final Pose intakeFour = poseFactory.of(7.5, 9, 270);
    public static final Pose shootFour = poseFactory.of(14.1, 15, 223);
    public static final Pose getReadyFlower1 = poseFactory.of(61, 133, 90);

    public static final Pose controlPoint1 = poseFactory.of(52, 51, 90);
    public static final Pose controlPoint4 = poseFactory.of(23, 125, 90);

    public static final Pose controlPoint5 = poseFactory.of(27, 113, 90);
    public static final Pose controlPoint6 = poseFactory.of(55.5, 119, 90);
    public static final Pose intakeFlower1 = poseFactory.of(48, 133, 102);
    public static final Pose shootFlower1 = poseFactory.of(60, 130, 90);

    public static final Pose getReadyFlower2 = poseFactory.of(23, 47, 180);
    public static final Pose point10Control1 = poseFactory.of(23, 130, 0);
    public static final Pose intakeFlower2 = poseFactory.of(11.5, 48.5, 180);
    public static final Pose getReadyToPush = poseFactory.of(23, 47, 180);
    public static final Pose pushing = poseFactory.of(12, 87, 270);
    public static final Pose shootFlower2 = poseFactory.of(24.2924, 122.9272, 135);
    public static Pose point2Control1 = poseFactory.of(47.3761, 81.6931, 0);
    public static Pose park = poseFactory.of(12, 125, 135);
    /*
    public static final Pose readyShootFlower2 = poseFactory.of(59, 124, 90);
    public static final Pose shootFlower2 = poseFactory.of(60, 125, 90);
    public static final Pose point14Control1 = poseFactory.of(33, 83, 0);
    public static final Pose point14Control2 = poseFactory.of(29, 130, 0);
    public static final Pose park = poseFactory.of(12, 125, 180);
    */
    public static final Pose controlPoint2 = poseFactory.of(16, 8, 90);
    public static final Pose controlPoint3 = poseFactory.of(42, 130, 90);

    public static Path ready() {
        return Paths.line(startPose, shootPreloads).linear(startPose, shootPreloads);
    }

    public static Path aligningFour() {
        return Paths.line(shootPreloads, getReadyFour).linear(shootPreloads, getReadyFour);
    }

    public static Path intakeFour() {
        return Paths.line(getReadyFour, intakeFour).constant(getReadyFour);
    }

    public static Path goBackFour() {
        return Paths.line(intakeFour, getReadyFour).constant(getReadyFour);
    }

    public static Path intakeFour2() {
        return Paths.line(getReadyFour, intakeFour).constant(intakeFour);
    }

    public static Path goBackFour2() {
        return Paths.line(intakeFour, getReadyFour).constant(intakeFour);
    }

    public static Path shootFour() {
        return Paths.line(getReadyFour, shootFour).linear(getReadyFour, shootFour);
    }


    public static Path getReadyFlower1() {
        return Paths.line(shootFour, getReadyFlower1).linear(shootFour, getReadyFlower1, 0.1);
    }

    public static Path intakeFlower1() {
        return Paths.curve(shootFour, controlPoint1, controlPoint2, controlPoint3, controlPoint4, intakeFlower1).heading(Interpolator.piecewise().until(0.5, Interpolator.tangent).until(1, Interpolator.linear(88.8, 102)));
    }

    public static Path getReadyFlower2() {
        return Paths.curve(getReadyFlower1, point10Control1, getReadyFlower2).linear(shootFlower1, getReadyFlower2);
    }

    public static Path intakeFlower2() {
        return Paths.line(getReadyFlower2, intakeFlower2).constant(intakeFlower2);
    }

    public static  Path getReadyToPush() {
        return Paths.line(intakeFlower2, getReadyToPush).constant(getReadyToPush);
    }

    public static Path pushing() {
        return Paths.line(getReadyToPush, pushing).reverseTangent();
    }
/*
    public static Path readyShootFlower2() {
        return Paths.curve(pushing, point14Control1, point14Control2, readyShootFlower2).constant(pushing);
    }
*/
    public static Path shootFlower2() {
        return Paths.curve(pushing, point2Control1, shootFlower2).linear(pushing, shootFlower2);
    }


    public static Path parking() {
        return Paths.line(shootFlower2, park).constant(shootFlower2);
    }


    public static Path makeLastTip() {
        return Paths.line(shootFlower2, shootFour).linear(shootFlower2, shootFour, 0.1);
    }

    public static Path otherParking(){
        return Paths.curve(shootFour, controlPoint2, controlPoint3, park).constant(shootFour);
    }

}
