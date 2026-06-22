package org.firstinspires.ftc.teamcode.config;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class HardwareBot {
    public DcMotor leftFront, rightFront, leftBack, rightBack;
    public DcMotorEx intake;
    public DcMotorEx outtake;
    public Servo servoLeft, servoRight;

    public Servo servoDefense;

    public void init(HardwareMap hwMap) {
        leftFront  = hwMap.get(DcMotor.class, RobotConstants.LF_NAME);
        rightFront = hwMap.get(DcMotor.class, RobotConstants.RF_NAME);
        leftBack   = hwMap.get(DcMotor.class, RobotConstants.LB_NAME);
        rightBack  = hwMap.get(DcMotor.class, RobotConstants.RB_NAME);

        intake       = hwMap.get(DcMotorEx.class,   RobotConstants.INTAKE_MOTOR);
        outtake = hwMap.get(DcMotorEx.class, RobotConstants.OUTTAKE_MOTOR);
        servoLeft    = hwMap.get(Servo.class,      RobotConstants.SERVO_LEFT);
        servoRight   = hwMap.get(Servo.class,      RobotConstants.SERVO_RIGHT);
        servoDefense   = hwMap.get(Servo.class,      RobotConstants.SERVO_DEFENSE);

        //leftFront.setDirection(DcMotor.Direction.REVERSE);
        leftBack.setDirection(DcMotor.Direction.REVERSE);
        //rightFront.setDirection(DcMotor.Direction.REVERSE);
        rightBack.setDirection(DcMotor.Direction.REVERSE);

        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        //intake.setDirection(DcMotor.Direction.REVERSE);
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        outtake.setDirection(DcMotorEx.Direction.REVERSE);
        outtake.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        outtake.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        outtake.setVelocityPIDFCoefficients(
            RobotConstants.OUTTAKE_VEL_P,
            RobotConstants.OUTTAKE_VEL_I,
            RobotConstants.OUTTAKE_VEL_D,
            RobotConstants.OUTTAKE_VEL_F
        );
        outtake.setPositionPIDFCoefficients(RobotConstants.OUTTAKE_POS_P);

        servoLeft.setPosition(RobotConstants.GATE_LEFT_INIT);
        servoRight.setPosition(RobotConstants.GATE_RIGHT_INIT);
        servoDefense.setPosition(RobotConstants.DEFENSE_INIT);
    }
}