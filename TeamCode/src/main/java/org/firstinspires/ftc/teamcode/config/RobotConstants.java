package org.firstinspires.ftc.teamcode.config;

public class RobotConstants {
    // Drivetrain Motor Names
    public static final String LF_NAME = "leftFront";
    public static final String RF_NAME = "rightFront";
    public static final String LB_NAME = "leftBack";
    public static final String RB_NAME = "rightBack";

    //April tag config
    public static double KP_ROTATE = 0.002;        // Force de rotation (P)
    public static double KD_ROTATE = 0.0001;       // Amortissement (D)
    public static double ANGLE_TOLERANCE = 0.2;    // Tolérance en degrés
    public static double MAX_AUTO_ROTATE = 0.4;    // Vitesse max auto (Clamping)
    public static int TARGET_TAG_ID = 20;          // L'ID de l'AprilTag à suivre


    // Subsystem Hardware Names
    public static final String INTAKE_MOTOR  = "intake";
    public static final String OUTTAKE_MOTOR = "outtake";
    public static final String SERVO_LEFT    = "servoLeft";
    public static final String SERVO_RIGHT   = "servoRight";
    public static final String SERVO_DEFENSE   = "servoDefense";

    // Drivetrain
    public static final double DRIVE_SPEED       = 0.85;
    public static final double STRAFE_MULTIPLIER = 1.1;

    // Intake
    public static final double INTAKE_POWER = 0.8;

    // Outtake motor velocity & PIDF
    //public static final double OUTTAKE_VELOCITY = 2260;
    public static final double OUTTAKE_VEL_P    = 0.5;
    public static final double OUTTAKE_VEL_I    = 0;
    public static final double OUTTAKE_VEL_D    = 0;
    public static final double OUTTAKE_VEL_F    = 10;
    public static final double OUTTAKE_POS_P    = 5.0;

    // Gate servo positions
    public static final double GATE_LEFT_INIT  = 0.5;
    public static final double GATE_RIGHT_INIT = 0.6;
    public static final double GATE_LEFT_OPEN  = 0.7;
    public static final double GATE_RIGHT_OPEN = 0.4;

    public static final double DEFENSE_INIT  = 0.6;

    public static final double DEFENSE_OPEN  = 0.9;

}