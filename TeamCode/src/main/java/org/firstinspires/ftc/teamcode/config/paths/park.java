package org.firstinspires.ftc.teamcode.config.paths;

import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;
    public class park {

        public static final PoseFactory poseFactory = PoseFactory.degrees();

        public static final Pose start = poseFactory.of(7.5, 132.5, 90);
        public static final Pose endPose = poseFactory.of(11.5, 122.5, 90);

        public static Path parking() {
            return Paths.line(start, endPose).constant(endPose);
        }
    }
