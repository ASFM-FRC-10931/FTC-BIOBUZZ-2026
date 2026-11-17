package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@TeleOp
public class PIDF  extends OpMode {

    public DcMotorEx flywheelmotor;

    public double highvelocity = 1500;
    public double lowvelocity = 900;

    double curTargetVelocity = highvelocity;

    double F = 0;
    double P = 0;


    double[] stepSizes = {10.0, 1.0, 0.1, 0.001, 0.0001};

    int stepIndex = 0;

    @Override
    public void init(){

        flywheelmotor = hardwareMap.get(DcMotorEx.class, "motor");
        flywheelmotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheelmotor.setDirection(DcMotorSimple.Direction.REVERSE);

        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0,0, F);
        flywheelmotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        telemetry.addLine("Init complete");
    }

    @Override
    public void loop(){
        //get all of out gamepad commands
        // set target velocity
        //update telemetry


        if (gamepad1.yWasPressed()){
            if (curTargetVelocity == highvelocity){
                curTargetVelocity=lowvelocity;
            } else {curTargetVelocity = highvelocity;}
        }

        if (gamepad1.bWasPressed()){
            stepIndex = (stepIndex + 1) % stepSizes.length;
        }

        if (gamepad1.dpadLeftWasPressed()){
            F+=stepSizes[stepIndex];
        }

        if (gamepad1.dpadRightWasPressed()){
            F-=stepSizes[stepIndex];
        }

        if (gamepad1.dpadUpWasPressed()){
            P+= stepSizes[stepIndex];
        }

        if(gamepad1.dpadDownWasPressed()) {
            P -= stepSizes[stepIndex];
        }
        // Set new PIDF coeffiients
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        flywheelmotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,pidfCoefficients);
// Set velocity
        flywheelmotor.setVelocity(curTargetVelocity);

        double curVelocity  = flywheelmotor.getVelocity();
        double error = curTargetVelocity - curVelocity;

        telemetry.addData("Target Velocity", curTargetVelocity);
        telemetry.addData("Current Velocity", "%.2f", curTargetVelocity);
        telemetry.addData("Error", "%.2f", error);
        telemetry.addLine("-----------------------------");
        telemetry.addData("Tuning P", "%.4f (D-Pad U/D)", P);
        telemetry.addData("Tuning F", "%.4f (D-Pad L/R)", F);
        telemetry.addData("Step Size", "%.4f B Button)", stepSizes[stepIndex]);




    }}



// private DcMotor motor; // Linear Motor Left

// public void init(HardwareMap hwMap) {
//touch sensor code

//DC Motor

// motor=hwMap.get(DcMotor.class, "outakeP");
// motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

// public void setMotorSpeed(double speed){
//Accepts values from -1.0 = 1.0
//  motor.setPower(speed);
//    }



//}

