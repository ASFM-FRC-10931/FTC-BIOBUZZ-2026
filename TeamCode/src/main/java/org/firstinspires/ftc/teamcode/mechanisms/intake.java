package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class intake {
    private DcMotor intakemotor;

    public void init(HardwareMap hwMap)
    {
        intakemotor = hwMap.get(DcMotor.class, "intakemotor");
        intakemotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intakemotor.setDirection(DcMotor.Direction.REVERSE);
    }

    public void setIntakemotorSpeed(double speed){
        intakemotor.setPower(speed);
    }
}