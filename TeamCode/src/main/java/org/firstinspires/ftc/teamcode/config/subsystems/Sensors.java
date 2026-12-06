package org.firstinspires.ftc.teamcode.config.subsystems;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;

import java.util.List;

public class Sensors {

    Limelight3A limelight;
    public enum AprilTag {
        RED_FIELD,
        RED_AUDIENCE,
        BLUE_FIELD,
        BLUE_AUDIENCE,
        NONE
    }

    public Sensors(HardwareMap hardwareMap){
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        limelight.setPollRateHz(100); // This sets how often we ask Limelight for data (100 times per second)
        limelight.pipelineSwitch(1); // pipleline 1 is our AprilTags pipeline
    }

    public void llOn(){
        limelight.start();
    }

    public void llOff(){
        limelight.stop();
    }

    public AprilTag getAprilTag(){
        LLResult result = limelight.getLatestResult();
        if(result != null){
            List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults(); // fiducials are special markers (like AprilTags)
            for (LLResultTypes.FiducialResult fiducial : fiducials) {
                int id = fiducial.getFiducialId();
                // The ID number of the fiducial
                if(id==30 || id==31 || id==32||id==33) {
                    return AprilTag.RED_FIELD;
                } else if (id == 34 || id == 35 || id == 36 || id == 37) {
                    return AprilTag.RED_AUDIENCE;
                } else if (id == 38 || id == 39 || id == 40 || id == 41) {
                    return AprilTag.BLUE_AUDIENCE;
                } else if (id == 42 || id == 43 || id == 44 || id == 45) {
                    return AprilTag.BLUE_FIELD;
                } else {
                    //failsafe
                    return AprilTag.NONE;
                }
            }

        }else{
            return AprilTag.NONE;
        }

        //should never reach here?
        return null;
    }


}
