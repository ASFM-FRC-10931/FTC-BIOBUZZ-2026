package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.intake;
import org.firstinspires.ftc.teamcode.mechanisms.movements_modified;
import org.firstinspires.ftc.teamcode.mechanisms.shooter;
@TeleOp
public class main extends OpMode{
    intake intake = new intake();
    shooter shooter = new shooter();
    movements_modified movements = new movements_modified();

    @Override
    public void init() {
        // Connect mechanisms to hardwareMap
        intake.init(hardwareMap);
        shooter.init(hardwareMap);
        movements.init(hardwareMap);
    }

    @Override
    public void loop() {

        //moving the chassis
        movements.drive(gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);

        //Intake on the whole time
        intake.setIntakemotorSpeed(1.0);

        //when a button pressed, turning the shooter on
        if (gamepad1.a) {
            shooter.setShootermotorSpeed(1.0);
        } else {
            shooter.setShootermotorSpeed(0.0);
        }
    }
}
