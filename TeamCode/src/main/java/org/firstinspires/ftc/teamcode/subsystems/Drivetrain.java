package org.firstinspires.ftc.teamcode.subsystems;

import org.firstinspires.ftc.teamcode.config.HardwareBot;
import org.firstinspires.ftc.teamcode.config.RobotConstants;

public class Drivetrain {
    private HardwareBot robot;

    public Drivetrain(HardwareBot robot) {
        this.robot = robot;
    }

    public void drive(double y, double x, double rx) {
        double sx = x * RobotConstants.STRAFE_MULTIPLIER;

        double frontLeftPower  = y + x + rx;
        double backLeftPower   = y - x + rx;
        double frontRightPower = y - x - rx;
        double backRightPower  = y + x - rx;

        // Normalize values if any total exceeds 1.0 to preserve directional accuracy
        double maxPower = Math.max(1.0, Math.abs(frontLeftPower));
        maxPower = Math.max(maxPower, Math.abs(backLeftPower));
        maxPower = Math.max(maxPower, Math.abs(frontRightPower));
        maxPower = Math.max(maxPower, Math.abs(backRightPower));

        frontLeftPower  /= maxPower;
        backLeftPower   /= maxPower;
        frontRightPower /= maxPower;
        backRightPower  /= maxPower;


        robot.leftFront.setPower(frontLeftPower * RobotConstants.DRIVE_SPEED);
        robot.leftBack.setPower(backLeftPower * RobotConstants.DRIVE_SPEED);
        robot.rightFront.setPower(frontRightPower * RobotConstants.DRIVE_SPEED);
        robot.rightBack.setPower(backRightPower * RobotConstants.DRIVE_SPEED);
    }
}