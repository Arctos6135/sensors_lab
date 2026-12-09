package frc.robot.commands.arm;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.constants.ArmConstants;
import frc.robot.subsystems.arm.Arm;

/**
 * Last lesson's preset, unchanged: fixed speed toward the target, stop when close.
 * Watch what it does on an arm with weight and momentum. We fix it next lesson.
 */
public class ArmToAngle extends Command {
  private final Arm arm;
  private final double target;

  public ArmToAngle(Arm arm, double target) {
    this.arm = arm;
    this.target = target;
    addRequirements(arm);
  }

  @Override
  public void execute() {
    double error = target - arm.getAngleDegrees();
    arm.setSpeed(ArmConstants.PRESET_SPEED * Math.signum(error));
  }

  @Override
  public boolean isFinished() {
    return Math.abs(target - arm.getAngleDegrees()) < ArmConstants.ANGLE_TOLERANCE;
  }

  @Override
  public void end(boolean interrupted) {
    arm.setSpeed(0.0);
  }
}
