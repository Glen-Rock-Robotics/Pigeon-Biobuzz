package org.firstinspires.ftc.teamcode.config.subsystems;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

import smile.interpolation.BilinearInterpolation; //I CAN SMILE NOW :DDDDDDDDD
import smile.interpolation.Interpolation2D;
//https://www.aihalo.dev/interpolation

public class Flywheel {
    private DcMotorEx shooter;

    private boolean shooterOn = false;
    private double targetSpeed = 1570;
    private double adjustSpeed = 0;

    public static double kS = 0.03, kV = 0.0004, kP = 0.005;
    //kS stands for "static." It's the greatest power you can give the flywheel motor(s) without it moving. So it should be a really small number below like 0.05 or something. You should increase it until it begins to move and then decrease it until it stops moving again.
    //kV is the next number you tune. Pick a velocity like 1500 or something and then increase kV until it gets there.
    //Tune P. Send a ball through the launcher and increase P until it doesn't overshoot past the target velocity in the recovery phase. Keep increasing though because unless you see overshoot you're fine.


    private static final double[] xs = {0, 15, 30, 45, 60, 75, 90, 105, 120, 141.5};
    private static final double[] ys = {8.5, 13.5, 18.5}; //8.5 as first coord is good because robot physically can't go past this point
    private static final double[][] velocities = {
            ///TODO: tune 13.5 and 18.5
            {1660, 1620, 1640}, //0 coord to ensure robot doesn't error mid match
            {1650, 1610, 1600},
            {1640, 1590, 1560},
            {1625, 1580, 1610},
            {1600, 1610, 1590},
            {1590, 1540, 1510},
            {1605, 1570, 1540},
            {1665, 1640, 1620},
            {1720, 1720, 1720},
            {1730, 1730, 1730}, //141.5 coord to ensure robot doesn't error mid match
    };
    public static final Interpolation2D velocityInterpolation = new BilinearInterpolation(xs, ys, velocities);


    public static double velocityTransfer = 1; //make lower if undershooting, make higher if overshooting!

// Calculates theoretical flywheel RPM from horizontal distance.
// Distance is measured in inches from the ball's launch COM to the target.

    public double calculateRPM(double distance) {

        // Constants (all imperial units)
        double g = 386.09;                  // Gravity (in/s^2)
        double angle = Math.toRadians(60);  // 30 degrees from vertical
        double deltaY = 44;                 // Target COM displacement (in)

        // 72 mm flywheel converted to inches
        double radius = 72.0 / 25.4 / 2.0;

        // Check for physically impossible trajectories
        double denominator =
                2 * Math.pow(Math.cos(angle), 2) *
                        (distance * Math.tan(angle) - deltaY);

        if (distance <= 0 || denominator <= 0 ||
                velocityTransfer <= 0) {
            return Double.NaN;
        }

        // Calculate required ball launch velocity (in/s)
        double velocity = Math.sqrt(
                (g * Math.pow(distance, 2)) / denominator
        );

        // Convert required ball velocity into flywheel RPM.
        // k = ball velocity / flywheel surface velocity.
        double rpm =
                (velocity * 60) /
                        (2 * Math.PI * radius * velocityTransfer);

        return rpm;
    }




    public double xDistance = 0;
    public double yDistance = 0;
    public Flywheel(HardwareMap hardwareMap) {
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        shooter.setDirection(DcMotor.Direction.REVERSE);
    }

    public void deactivate() {
        shooterOn = false;
        shooter.setPower(0);
    }

    public void activate() {
        shooterOn = true;
    }


    public void forPose(Pose current, Pose target/*, boolean close*/) {
        ///TODO: check if logic is correct
        xDistance = current.x();//Math.abs(target.x()-current.x());
        if(current.y() >= 72){
            yDistance = Math.abs(current.y() - 141.5);
        }else{
            yDistance = current.y();
        }
        //yDistance = //Math.abs(target.y()-current.y());


        //if (close)

            setTarget(velocityInterpolation.interpolate(xDistance, yDistance));
        //else
        //    setTarget(1550);
    }



    public void setTarget(double velocity) {
        targetSpeed = velocity;
    }
    public void adjustTarget(double boost){adjustSpeed += boost;}

    public double getTarget() {
        return targetSpeed + adjustSpeed;
    }

    public boolean atTarget() {
        //tolerance may be tight at 10? not sure
        return getVelocity() > getTarget() - 10;
    }

    public double getVelocity() {
        return shooter.getVelocity();
    }

    public void periodic(){
        if (shooterOn){
            shooter.setPower((kV * getTarget()) + (kP * (getTarget() - getVelocity())) + kS);
        }
    }


}
