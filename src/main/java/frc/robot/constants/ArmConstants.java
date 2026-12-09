package frc.robot.constants;

public class ArmConstants {
  public static final int MOTOR_CAN_ID = 1;

  // Motor rotations per arm rotation. EXAMPLE VALUE: replace it with the real arm's gearing.
  public static final double GEAR_RATIO = 60.0;

  // Angles are in degrees. 0 is horizontal, and up is positive.
  // The arm rests on its bottom hard stop when the robot turns on.
  public static final double START_ANGLE = -30.0;
  public static final double MIN_ANGLE = -30.0;
  public static final double MAX_ANGLE = 120.0;

  public static final double STICK_DEADBAND = 0.1;
  public static final double MANUAL_MAX_SPEED = 0.3; // fraction of full output

  // Stretch: keep the arm this far inside its hard stops.
  public static final double SOFT_LIMIT_LOW = -25.0;
  public static final double SOFT_LIMIT_HIGH = 115.0;

  // Last lesson's preset, unchanged except for the target.
  public static final double PRESET_ANGLE = 45.0;
  public static final double PRESET_SPEED = 0.5;
  public static final double ANGLE_TOLERANCE = 1.0;

  // Used only by the simulator.
  public static final double ARM_LENGTH_METERS = 0.6;
  public static final double ARM_MASS_KG = 4.0;
}
