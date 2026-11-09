package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Practice: Hello", group = "Practice")
public class Test extends LinearOpMode {
    @Override
    public void runOpMode() {
        telemetry.addLine("Hello from Github!");
        telemetry.update();
        waitForStart();
        while (opModeIsActive()) {
            telemetry.addData("Runtime (s)", getRuntime());
            telemetry.update();
        }
    }
}
