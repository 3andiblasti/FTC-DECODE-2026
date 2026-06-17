package org.firstinspires.ftc.teamcode.subsystems;

import org.firstinspires.ftc.teamcode.config.HardwareBot;
import org.firstinspires.ftc.teamcode.config.RobotConstants;

public class Gate {
    private HardwareBot robot;

    public Gate(HardwareBot robot) {
        this.robot = robot;
    }

    public void open() {
        robot.servoLeft.setPosition(RobotConstants.GATE_LEFT_OPEN);
        robot.servoRight.setPosition(RobotConstants.GATE_RIGHT_OPEN);
    }

    public void close() {
        robot.servoLeft.setPosition(RobotConstants.GATE_LEFT_INIT);
        robot.servoRight.setPosition(RobotConstants.GATE_RIGHT_INIT);
    }
}
