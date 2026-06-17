package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.config.HardwareBot;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.Gate;
import org.firstinspires.ftc.teamcode.subsystems.VisionSystem; // Ton nouveau subsystem
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
//import com.qualcomm.robotcore.util.Range;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name="Main Manual")
public class TeleOp extends LinearOpMode {
    HardwareBot robot = new HardwareBot();
    Drivetrain drive;
    Intake intake;
    Outtake outtake;
    Gate gate;
    VisionSystem vision;

    // Variables pour le calcul PD (Anti-Spike)
    double lastError = 0;
    double lastTime = 0;

    @Override
    public void runOpMode() {
        robot.init(hardwareMap);
        drive = new Drivetrain(robot);
        intake = new Intake(robot);
        outtake = new Outtake(robot);
        gate    = new Gate(robot);
        vision = new VisionSystem(hardwareMap);

        waitForStart();

        while (opModeIsActive()) {
            // 1. On récupère les valeurs manuelles par défaut
            double forward = -gamepad2.right_stick_y;
            double strafe = -gamepad2.left_stick_x;
            double rotate = gamepad2.right_stick_x;

            // 2. Logique d'Auto-Rotation avec AprilTag
            // On s'aligne si on appuie sur la gâchette droite (Gamepad 2)
            if (gamepad2.right_trigger > 0.3) {
                AprilTagDetection tag = vision.getTargetTag(20); // ID 20 par exemple [2]
                telemetry.addData("AprilTag Status", tag != null ? "✅ Detected" : "❌ Not Detected");
                telemetry.update();

                if (tag != null) {
                    double error = -tag.ftcPose.bearing; // L'angle vers le tag [1, 2]

                    //Si on est déjà bien aligné, on ne tourne plus [3, 4]
                    if (Math.abs(error) < 0.2) {
                        rotate = 0;
                    } else {
                        // Calcul du temps écoulé pour le terme D
                        double currentTime = getRuntime();
                        double deltaTime = currentTime - lastTime;

                        // Calcul PD [5, 6]
                        double pTerm = error * 0.002;
                        double dTerm = ((error - lastError) / deltaTime) * 0.0001;

                        // On remplace le 'rotate' manuel par le calcul auto (limité à 40% de puissance) [5, 6]
                        rotate = Range.clip(pTerm + dTerm, -0.4, 0.4);

                        // Sauvegarde pour la prochaine boucle
                        lastError = error;
                        lastTime = currentTime;
                    }
                } else {
                    // "Block 3" : Si on perd le tag, on reset pour éviter les secousses brusques (spikes) [7, 8]
                    lastError = 0;
                    lastTime = getRuntime();
                }
            } else {
                // Si on relâche la gâchette, on reset aussi les variables de calcul [7, 8]
                lastError = 0;
                lastTime = getRuntime();
            }

            // 3. On envoie les commandes finales au Drivetrain
            drive.drive(forward, strafe, rotate);

            // Reste de ton code (Intake, etc.)
            if (gamepad2.left_bumper) intake.start();
            else if (gamepad2.left_trigger > 0.4) intake.reverse();
            else intake.stop();


        // Gamepad 1: outtake motor + gate servos
            if (gamepad1.right_trigger > 0.2)
                outtake.setVelocityFromDistance(0);
            else
                outtake.stop();

        if (gamepad1.b)      gate.open();
        else if (gamepad1.y) gate.close();


        Telemetry.Item outtakeVelocity = telemetry.addData("Outtake velocity", outtake.getVelocity());
        telemetry.update();//
        }
    }
}