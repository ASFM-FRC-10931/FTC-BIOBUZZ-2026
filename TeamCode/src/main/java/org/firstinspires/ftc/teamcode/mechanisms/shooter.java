package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class shooter {
    private DcMotor shooter;
    private DcMotor shooter2;

    public void init(HardwareMap hwMap)
    {
        shooter = hwMap.get(DcMotor.class, "shooter");
        shooter2 = hwMap.get(DcMotor.class, "shooter2");
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        shooter2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void setShootermotorSpeed(double speed){
        shooter.setPower(speed);
        shooter2.setPower(speed);
    }
}