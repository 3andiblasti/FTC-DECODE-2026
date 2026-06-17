package org.firstinspires.ftc.teamcode.subsystems;//package org.firstinspires.ftc.teamcode.subsystems;

import org.firstinspires.ftc.teamcode.config.HardwareBot;
import org.firstinspires.ftc.teamcode.config.RobotConstants;

public class Outtake {
    public HardwareBot robot;

    public Outtake(HardwareBot robot) {
        this.robot = robot;
    }

    public void setVelocityFromDistance(double distance) {
        // Le calcul se fait ici, à l'abri dans le subsystem
        double velocity = (7.75 * distance + 1375);
        robot.outtake.setVelocity(velocity);
    }
    public void stop()            { robot.outtake.setVelocity(0); }
    public double getVelocity()   { return robot.outtake.getVelocity(); }
}
