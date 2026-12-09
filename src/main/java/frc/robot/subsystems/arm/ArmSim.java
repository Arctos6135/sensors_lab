package frc.robot.subsystems.arm;

import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.Radians;
import static edu.wpi.first.units.Units.RadiansPerSecond;

import com.ctre.phoenix6.sim.TalonFXSimState;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.simulation.SingleJointedArmSim;
import edu.wpi.first.wpilibj.smartdashboard.Mechanism2d;
import edu.wpi.first.wpilibj.smartdashboard.MechanismLigament2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.constants.ArmConstants;

/**
 * Pretend physics for the arm, with gravity and momentum. You don't need to change this file.
 *
 * <p>Every loop it reads the voltage the Kraken is putting out, moves the simulated arm, and
 * tells the Kraken's simulated encoder how far the motor shaft turned. Like a real encoder, the
 * motor reads 0 rotations when the robot turns on, wherever the arm is.
 */
public class ArmSim {
  private final TalonFXSimState motorSim;
  private final SingleJointedArmSim physics;
  private final MechanismLigament2d ligament;

  public ArmSim(TalonFXSimState motorSim) {
    this.motorSim = motorSim;
    physics =
        new SingleJointedArmSim(
            DCMotor.getKrakenX60(1),
            ArmConstants.GEAR_RATIO,
            SingleJointedArmSim.estimateMOI(ArmConstants.ARM_LENGTH_METERS, ArmConstants.ARM_MASS_KG),
            ArmConstants.ARM_LENGTH_METERS,
            Units.degreesToRadians(ArmConstants.MIN_ANGLE),
            Units.degreesToRadians(ArmConstants.MAX_ANGLE),
            true, // gravity
            Units.degreesToRadians(ArmConstants.START_ANGLE));

    Mechanism2d mechanism = new Mechanism2d(2, 2);
    ligament =
        mechanism
            .getRoot("pivot", 1, 1)
            .append(new MechanismLigament2d("arm", 0.8, ArmConstants.START_ANGLE));
    SmartDashboard.putData("Arm/Picture", mechanism);
  }

  /** Runs every 20 ms in simulation. */
  public void update() {
    motorSim.setSupplyVoltage(RobotController.getBatteryVoltage());
    physics.setInputVoltage(motorSim.getMotorVoltage());
    physics.update(0.02);
    writeEncoder();

    ligament.setAngle(getTrueAngleDegrees());
    SmartDashboard.putNumber("Arm/TrueAngle", getTrueAngleDegrees());
  }

  private void writeEncoder() {
    // The motor turns GEAR_RATIO times for every turn of the arm, counted from where it started.
    double armTurnedRadians = physics.getAngleRads() - Units.degreesToRadians(ArmConstants.START_ANGLE);
    motorSim.setRawRotorPosition(Radians.of(armTurnedRadians * ArmConstants.GEAR_RATIO));
    motorSim.setRotorVelocity(
        RadiansPerSecond.of(physics.getVelocityRadPerSec() * ArmConstants.GEAR_RATIO));
  }

  /** Where the simulated arm really is, in degrees from horizontal. The tests use this. */
  public double getTrueAngleDegrees() {
    return Radians.of(physics.getAngleRads()).in(Degrees);
  }

  /** Moves the simulated arm straight to an angle. Only the tests use this. */
  public void teleport(double degrees) {
    physics.setState(Units.degreesToRadians(degrees), 0.0);
    writeEncoder();
  }
}
