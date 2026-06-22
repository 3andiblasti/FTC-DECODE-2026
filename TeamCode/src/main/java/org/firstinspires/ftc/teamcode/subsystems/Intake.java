package org.firstinspires.ftc.teamcode.subsystems;

import org.firstinspires.ftc.teamcode.config.HardwareBot;
import org.firstinspires.ftc.teamcode.config.RobotConstants;

public class Intake {
    private HardwareBot robot;

    public Intake(HardwareBot robot) {
        this.robot = robot;
    }

    public void start() { robot.intake.setVelocity(2000); }
    public void reverse() { robot.intake.setVelocity(-2000); }
    public void stop() { robot.intake.setVelocity(0); }
    public double getVelocity()   { return robot.intake.getVelocity(); }
}