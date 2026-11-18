package org.firstinspires.ftc.teamcode.mechanisms;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class movements_modified {

    private DcMotor leftFront;
    private DcMotor rightFront;
    private DcMotor rightBack;
    private DcMotor leftBack;

    public void init(HardwareMap hwMap) {

        //하드웨어 맵핑
        leftFront = hwMap.get(DcMotor.class, "leftFront");
        rightFront = hwMap.get(DcMotor.class, "rightFront");
        rightBack = hwMap.get(DcMotor.class, "rightBack");
        leftBack = hwMap.get(DcMotor.class, "leftBack");

        //set directions
        leftFront.setDirection(DcMotor.Direction.REVERSE);
        leftBack.setDirection(DcMotor.Direction.REVERSE);
        rightFront.setDirection(DcMotor.Direction.FORWARD);
        rightBack.setDirection(DcMotor.Direction.FORWARD);

        //set zero power behavior (aka. break)
        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        //status update
        telemetry.addLine("Driving setting ready to go");
        telemetry.update();
    }

    public void drive(double y, double x, double giro) {

        if (!(y == x && y == giro && y == 0))
        {
            double power;
            String mode;

            if (gamepad1.left_bumper) {
                power = 0.35;
                mode = "PRECISION";
            } else if (gamepad1.right_bumper) {
                power = 1.00;
                mode = "TURBO";
            } else {
                power = 0.85;
                mode = "NORMAL";
            }

            // Mecanum
            double leftFrontPower = y + x + giro;
            double leftBackPower = y - x + giro;
            double rightFrontPower = y - x - giro;
            double rightBackPower = y + x - giro;

            // Normalization
            double max = Math.max(1.0,
                    Math.max(
                            Math.max(Math.abs(leftFrontPower),
                                    Math.abs(leftBackPower)),
                            Math.max(Math.abs(rightFrontPower),
                                    Math.abs(rightBackPower))
                    )
            );

            leftFrontPower = (leftFrontPower / max) * power;
            leftBackPower = (leftBackPower / max) * power;
            rightFrontPower = (rightFrontPower / max) * power;
            rightBackPower = (rightBackPower / max) * power;

            // Motor power
            leftFront.setPower(leftFrontPower);
            rightFront.setPower(rightFrontPower);
            leftBack.setPower(leftBackPower);
            rightBack.setPower(rightBackPower);

            // Telemetry
            telemetry.addData("Mode", mode);
            telemetry.addData("Power", "%.0f%%", power * 100);
            telemetry.update();
        }
        else
        {
            leftFront.setPower(0);
            rightFront.setPower(0);
            rightBack.setPower(0);
            leftBack.setPower(0);
        }
    }
}
