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
    //public static final Pose shootFlower1 = poseFactory.of(60, 130, 90);

    public static final Pose controlPoint2 = poseFactory.of(16, 8, 90);
    public static final Pose controlPoint3 = poseFactory.of(42, 130, 90);

    public static final Pose intakeFlower2 = poseFactory.of(11.6541, 47, 180);
    public static final Pose point1Control1 = poseFactory.of(43.2688, 98.2007, 0);
    public static final Pose point1Control2 = poseFactory.of(7.285, 81.9232, 0);
    public static final Pose point1Control3 = poseFactory.of(48.5524, 40.1998, 0);
    public static final Pose point1Control4 = poseFactory.of(19.7525, 46.3889, 0);
    public static final Pose point1Segment1Heading = poseFactory.of(11.6541, 47, 102);
    public static final Pose point1Segment3Heading = poseFactory.of(11.6541, 47, 180);
    public static final Pose pushing = poseFactory.of(11.6074, 83.6878, -93.7038);
    public static final Pose point2Control1 = poseFactory.of(48.8985, 44.1509, 0);
    public static final Pose point2Control2 = poseFactory.of(10.2579, 62.8408, 0);
    public static final Pose point2Segment1Heading = poseFactory.of(11.6074, 83.6878, 180);
    public static final Pose shootFlower2 = poseFactory.of(24.4808, 127.5724, 130);
    public static final Pose point3Control1 = poseFactory.of(49.9951, 79.5351, 0);
    public static final Pose point3Segment1Heading = poseFactory.of(24.4808, 127.5724, 270);
    public static final Pose point3Segment2Heading = poseFactory.of(24.4808, 127.5724, 130);
    public static final Pose parking = poseFactory.of(15.8117, 124.0796, 180);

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

    public static Path shootFour() {
        return Paths.line(getReadyFour, shootFour).linear(getReadyFour, shootFour);
    }

    public static Path getReadyFlower1() {
        return Paths.line(shootFour, getReadyFlower1).linear(shootFour, getReadyFlower1, 0.1);
    }

    public static Path intakeFlower1() {
        return Paths.curve(shootFour, controlPoint1, controlPoint2, controlPoint3, controlPoint4, intakeFlower1).heading(Interpolator.piecewise().until(0.5, Interpolator.tangent).until(1, Interpolator.linear(88.8, 102)));
    }
    public static Path intakeFlower2() {
        return Paths.curve(intakeFlower1, point1Control1, point1Control2, point1Control3, point1Control4, intakeFlower2).heading(Interpolator.piecewise().until(0.1337, Interpolator.constant(point1Segment1Heading)).until(0.8175, Interpolator.tangent).until(1, Interpolator.constant(point1Segment3Heading)));
    }

    public static Path pushing() {
        return Paths.curve(intakeFlower2, point2Control1, point2Control2, pushing).heading(Interpolator.piecewise().until(0.4762, Interpolator.constant(point2Segment1Heading)).until(1, Interpolator.tangent.reverse()));
    }

    public static Path shootFlower2() {
        return Paths.curve(pushing, point3Control1, shootFlower2).heading(Interpolator.piecewise().until(0.8719, Interpolator.constant(point3Segment1Heading)).until(1, Interpolator.constant(point3Segment2Heading)));
    }

    public static Path park() {
        return Paths.line(shootFlower2, parking).constant(parking);
    }

}
