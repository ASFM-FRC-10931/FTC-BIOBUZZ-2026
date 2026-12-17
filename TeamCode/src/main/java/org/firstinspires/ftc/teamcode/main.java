package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.intake;
import org.firstinspires.ftc.teamcode.mechanisms.movements_modified;
import org.firstinspires.ftc.teamcode.mechanisms.outtake;
import org.firstinspires.ftc.teamcode.mechanisms.shooter;
@TeleOp
public class main extends OpMode {
    intake intake = new intake();
    shooter shooter = new shooter();
    movements_modified movements = new movements_modified();
    outtake outtake = new outtake();

    double shooter_power = 0.0;
    boolean was_pressed = false;

    @Override
    public void init() {
        // Connect mechanisms to hardwareMap
        intake.init(hardwareMap);
        shooter.init(hardwareMap);
        movements.init(hardwareMap);
        outtake.init(hardwareMap);
        /*
        telemetry.addLine("test0");
        telemetry.update();
        */
    }

    @Override
    public void loop() {

        //testing code, to check what power will be good
        if (gamepad1.dpad_up && !was_pressed) {
            if (shooter_power < 1) {
                shooter_power += 0.1;
            }
        }

        if (gamepad1.dpad_down && !was_pressed) {
            if (shooter_power >= 0.1) {
                shooter_power -= 0.1;
            }
        }

        was_pressed = gamepad1.dpad_up || gamepad1.dpad_down;
        //moving the chassis
        movements.drive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x, gamepad1.left_bumper, gamepad1.right_bumper);

        //Intake and shooter on the whole time
        if (gamepad1.b) {
            //intake.setIntakemotorSpeed(0.7);
            shooter.setShootermotorSpeed(shooter_power);
        } else {
            //intake.setIntakemotorSpeed(0.0);
            shooter.setShootermotorSpeed(0.0);
        }
        //when a button pressed, turning the shooter on
        if (gamepad1.a) {
            outtake.setOuttakemotorSpeed(1.0);
        } else {
            outtake.setOuttakemotorSpeed(0.0);
        }

        //update the current shooter power we are testing
        telemetry.addData("Shooter power", "%.1f", shooter_power);
        telemetry.update();
    }

}
