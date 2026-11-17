package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.intake;
import org.firstinspires.ftc.teamcode.mechanisms.shooter;
@TeleOp
public class main extends OpMode{
    intake intake = new intake();
    shooter shooter = new shooter();
    DriveTrain driverTrain = new DriveTrain();

    @Override
    public void init() {

    }

    @Override
    public void loop() {

        intake.setIntakemotorSpeed(1.0);

        if (gamepad1.a)
        {
            shooter.setShootermotorSpeed(1.0);
        }

        driverTrain.runOpMode();
    }
}
