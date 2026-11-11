package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.intake;

@TeleOp
public class main extends OpMode {
    intake bench = new intake();

    public void init(){
        bench.init(hardwareMap);
    }

    public void loop(){
        bench.setIntakemotorSpeed(1.0);
    }

}
