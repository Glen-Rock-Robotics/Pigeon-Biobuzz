package org.firstinspires.ftc.teamcode.opmodes;


import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


import java.util.List;

@TeleOp(name= "limelight", group="Linear Opmode")

public class lltest extends LinearOpMode {

    Limelight3A limelight;
    String hive = "";


    @Override
    public void runOpMode() {
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        limelight.setPollRateHz(100); // This sets how often we ask Limelight for data (100 times per second)
        //limelight.start(); // This tells Limelight to start looking!

        limelight.pipelineSwitch(1); // pipleline 1 is our AprilTags pipeline

//        LLResult result = limelight.getLatestResult();
//
//        List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults(); // fiducials are special markers (like AprilTags)
//        for (LLResultTypes.FiducialResult fiducial : fiducials) {
//            int id = fiducial.getFiducialId(); // The ID number of the fiducial
//            if(id == 21){
//                randomizationMotif = Globals.RandomizationMotif.GREEN_LEFT;
//            }else if(id == 22){
//                randomizationMotif = Globals.RandomizationMotif.GREEN_MIDDLE;
//            }else if(id == 23){
//                randomizationMotif = Globals.RandomizationMotif.GREEN_RIGHT;
//            }else{
//                //failsafe
//                randomizationMotif = Globals.RandomizationMotif.GREEN_LEFT;
//            }
//        }

//        telemetry.addData("randomization:", randomizationMotif.toString());
//        telemetry.update();


        // Wait for the game to start (driver presses PLAY)
        waitForStart();
        limelight.start();

        if (opModeIsActive()) {
            while (opModeIsActive()) {
                LLResult result = limelight.getLatestResult();
                if(result != null){

                        List<LLResultTypes.FiducialResult> fiducials = result.getFiducialResults(); // fiducials are special markers (like AprilTags)
                        for (LLResultTypes.FiducialResult fiducial : fiducials) {
                            int id = fiducial.getFiducialId();
                            // The ID number of the fiducial
                                if(id==30 || id==31 || id==32||id==33) {
                                    hive = "red not audience";
                                    telemetry.addData("randomization :", hive);
                                    telemetry.update();
                                } else if (id == 34 || id == 35 || id == 36 || id == 37) {
                                    hive = "red audience";
                                    //initial hive up durin auto
                                    telemetry.addData("randomization :", hive);
                                    telemetry.update();
                                } else if (id == 38 || id == 39 || id == 40 || id == 41) {
                                    hive = "blue audience";
                                    telemetry.addData("randomization :", hive);
                                    telemetry.update();
                                } else if (id == 42 || id == 43 || id == 44 || id == 45) {
                                    hive = "blue not audience";
                                    //initial hive up durin auto
                                    telemetry.addData("randomization :", hive);
                                    telemetry.update();
                                } else {
                                    //failsafe
                                    telemetry.addData("FAILSAFE! :", hive);
                                    telemetry.update();
                                }
                            }

                    }else{
                    telemetry.addData("none! :", hive);
                }

                telemetry.addData("what! :", "asd");
                telemetry.update();
                }



            }
        }



}