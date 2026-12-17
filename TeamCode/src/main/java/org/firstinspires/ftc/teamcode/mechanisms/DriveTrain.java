//not being used, used as a reference
package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "BioBuzz STEAMex")
public class DriveTrain extends LinearOpMode {

    private DcMotor leftFront;
    private DcMotor rightFront;
    private DcMotor rightBack;
    private DcMotor leftBack;

    @Override
    public void runOpMode() {

        // Hardware Map
        // Puerto 0 = Left Front
        // Puerto 1 = Right Front
        // Puerto 2 = Right Back
        // Puerto 3 = Left Back

        leftFront = hardwareMap.get(DcMotor.class, "leftFront");
        rightFront = hardwareMap.get(DcMotor.class, "rightFront");
        rightBack = hardwareMap.get(DcMotor.class, "rightBack");
        leftBack = hardwareMap.get(DcMotor.class, "leftBack");

        // Direccion de motores
        leftFront.setDirection(DcMotor.Direction.FORWARD);
        leftBack.setDirection(DcMotor.Direction.FORWARD);
        rightFront.setDirection(DcMotor.Direction.REVERSE);
        rightBack.setDirection(DcMotor.Direction.REVERSE);

        // Frenado
        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        telemetry.addLine("BioBuzz STEAMex listo");
        telemetry.update();

        waitForStart();

        if (isStopRequested()) return;

        while (opModeIsActive()) {

            // Gamepad 1
            double y = -gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x;
            double giro = gamepad1.right_stick_x;

            // Modos de velocidad
            double potencia;
            String modo;

            if (gamepad1.left_bumper) {
                potencia = 0.35;
                modo = "PRECISION";
            } else if (gamepad1.right_bumper) {
                potencia = 1.00;
                modo = "TURBO";
            } else {
                potencia = 0.85;
                modo = "NORMAL";
            }

            // Movimiento mecanum
            double leftFrontPower = y + x + giro;
            double leftBackPower = y - x + giro;
            double rightFrontPower = y - x - giro;
            double rightBackPower = y + x - giro;

            // Normalizacion
            double max = Math.max(1.0,
                    Math.max(
                            Math.max(Math.abs(leftFrontPower),
                                    Math.abs(leftBackPower)),
                            Math.max(Math.abs(rightFrontPower),
                                    Math.abs(rightBackPower))
                    )
            );

            leftFrontPower = (leftFrontPower / max) * potencia;
            leftBackPower = (leftBackPower / max) * potencia;
            rightFrontPower = (rightFrontPower / max) * potencia;
            rightBackPower = (rightBackPower / max) * potencia;

            // Potencia a motores
            leftFront.setPower(leftFrontPower);
            rightFront.setPower(rightFrontPower);
            leftBack.setPower(leftBackPower);
            rightBack.setPower(rightBackPower);

            // Telemetria basica
            telemetry.addData("Modo", modo);
            telemetry.addData("Potencia", "%.0f%%", potencia * 100);
            telemetry.update();
        }

        // Detener motores
        leftFront.setPower(0);
        rightFront.setPower(0);
        rightBack.setPower(0);
        leftBack.setPower(0);
    }
}

