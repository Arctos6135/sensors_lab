package frc.robot.subsystems.arm;

import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.Rotations;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.constants.ArmConstants;

/** The arm, driven by one Kraken X60. */
public class Arm extends SubsystemBase {
  private final TalonFX motor = new TalonFX(ArmConstants.MOTOR_CAN_ID);
  private final ArmSim sim;

  public Arm() {
    TalonFXConfiguration config = new TalonFXConfiguration();
    config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;

    // TODO Part 3: tell Phoenix the gear ratio, so getPosition() counts ARM rotations:
    //   config.Feedback.SensorToMechanismRatio = ...;

    // TODO Stretch: soft limits at ArmConstants.SOFT_LIMIT_LOW and SOFT_LIMIT_HIGH.
    //   Look in config.SoftwareLimitSwitch. The thresholds are in arm rotations.

    motor.getConfigurator().apply(config);

    // TODO Part 4: the arm starts resting on its hard stop at ArmConstants.START_ANGLE,
    //   but the encoder reads 0 when the robot turns on. Tell it where the arm really is:
    //   motor.setPosition(Degrees.of(...));

    sim = RobotBase.isSimulation() ? new ArmSim(motor.getSimState()) : null;
  }

  /** Sets the motor output, from -1 (full down) to 1 (full up). */
  public void setSpeed(double percent) {
    motor.set(MathUtil.clamp(percent, -1.0, 1.0));
  }

  /** Part 1: how many times the motor shaft has turned. */
  public double getMotorRotations() {
    // TODO Part 1: return motor.getRotorPosition().getValueAsDouble();
    return 0.0;
  }

  /** Parts 2–4: the arm's angle in degrees. 0 is horizontal, up is positive. */
  public double getAngleDegrees() {
    // TODO Part 2: work it out by hand from getMotorRotations() and ArmConstants.GEAR_RATIO.
    //   How many motor rotations is one arm rotation? How many degrees is one arm rotation?
    // TODO Part 3: once SensorToMechanismRatio is set, replace your Part 2 math with
    //   motor.getPosition().getValue().in(Degrees)
    return 0.0;
  }

  /** The Kraken itself. Only the tests use this, to check its settings. */
  public TalonFX getMotor() {
    return motor;
  }

  /** Frees the motor's CAN ID. Only the tests use this. */
  public void close() {
    motor.close();
  }

  /** The simulated arm, or null on a real robot. */
  public ArmSim getSim() {
    return sim;
  }

  @Override
  public void periodic() {
    SmartDashboard.putNumber("Arm/MotorRotations", getMotorRotations());
    SmartDashboard.putNumber("Arm/Angle", getAngleDegrees());
    Command current = getCurrentCommand();
    SmartDashboard.putString("Arm/Command", current == null ? "none" : current.getName());
  }

  @Override
  public void simulationPeriodic() {
    sim.update();
  }
}
