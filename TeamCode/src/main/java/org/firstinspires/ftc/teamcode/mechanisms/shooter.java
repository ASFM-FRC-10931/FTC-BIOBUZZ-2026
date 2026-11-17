package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class shooter {
    private DcMotor shooter;

    public void init(HardwareMap hwMap)
    {
        shooter = hwMap.get(DcMotor.class, "shooter");
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void setShootermotorSpeed(double speed){
        shooter.setPower(speed);
    }
}