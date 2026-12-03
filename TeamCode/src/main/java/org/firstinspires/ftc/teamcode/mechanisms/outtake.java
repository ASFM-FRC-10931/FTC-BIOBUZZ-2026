package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class outtake {
    private DcMotor outtakemotor;
    private DcMotor outtakemotor2;

    public void init(HardwareMap hwMap)
    {
        outtakemotor = hwMap.get(DcMotor.class, "outtakemotor");
        outtakemotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        outtakemotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void setOuttakemotorSpeed(double speed){
        outtakemotor.setPower(speed);
    }
}
