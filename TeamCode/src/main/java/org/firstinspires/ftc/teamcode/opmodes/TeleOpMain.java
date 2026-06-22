package org.firstinspires.ftc.teamcode.opmodes;

import static org.firstinspires.ftc.teamcode.config.RobotConstants.DEFENSE_INIT;
import static org.firstinspires.ftc.teamcode.config.RobotConstants.DEFENSE_OPEN;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.config.HardwareBot;
import org.firstinspires.ftc.teamcode.config.RobotConstants;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.Gate;
import org.firstinspires.ftc.teamcode.subsystems.VisionSystem; //Ton nouveau subsystem
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

@TeleOp(name="Main Manual")
public class TeleOpMain extends LinearOpMode {
    HardwareBot robot = new HardwareBot();
    Drivetrain drive;
    Intake intake;
    Outtake outtake;
    Gate gate;
    VisionSystem vision;
    Servo servoDefense;

    //Variables pour le calcul PD (Anti-Spike)
    //double lastError = 0;
    //double lastTime = 0;

    @Override
    public void runOpMode() {
        robot.init(hardwareMap);
        drive   = new Drivetrain(robot);
        intake  = new Intake(robot);
        outtake = new Outtake(robot);
        gate    = new Gate(robot);
        vision  = new VisionSystem(hardwareMap);
        servoDefense = robot.servoDefense;
        waitForStart();

        while (opModeIsActive()) {

            AprilTagDetection tag = vision.getTargetTag(RobotConstants.TARGET_TAG_ID);
            telemetry.addData("AprilTag Status", tag != null ? "✅ Detected" : "❌ Not Detected");
            telemetry.update();

            if (tag != null && gamepad1.right_trigger > 0.2) {
                // Tu récupères la distance ICI...
                double distanceRelative = tag.ftcPose.range;

                // ...et tu l'envoies DIRECTEMENT au subsystem via l'argument
                outtake.setVelocityFromDistance(distanceRelative);
                servoDefense.setPosition(DEFENSE_OPEN);

                telemetry.addData("Outtake velocity", (double) outtake.getVelocity());
                telemetry.update();
            }
            else if (gamepad1.right_trigger > 0.2) {
                outtake.setVelocityFromDistance(82);
                servoDefense.setPosition(DEFENSE_OPEN);

                telemetry.addData("Outtake velocity", (double) outtake.getVelocity());
                telemetry.update();
            }
            else {
                outtake.stop();
                servoDefense.setPosition(DEFENSE_INIT);

                telemetry.addData("Outtake velocity", (double) outtake.getVelocity());
                telemetry.update();
            }
            //Gamepad 2: drive + intake
            double forward = -gamepad2.right_stick_y;
            double strafe = -gamepad2.left_stick_x;
            double rotate = gamepad2.right_stick_x;

            drive.drive(forward, strafe, rotate);


            if (gamepad2.left_bumper)          intake.start();
            else if (gamepad2.left_trigger > 0.4) intake.reverse();
            else                               intake.stop();


            if (gamepad1.b) {
                intake.start();
                telemetry.addData("Intake velocity", (double) intake.getVelocity());
                telemetry.update();
                gate.open();
            }
            else {
                intake.stop();
                gate.close();
            }


        }
    }
}