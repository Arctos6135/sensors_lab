package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.commands.arm.ArmToAngle;
import frc.robot.commands.arm.ManualArm;
import frc.robot.constants.ArmConstants;
import frc.robot.constants.ControllerConstants;
import frc.robot.subsystems.arm.Arm;

/** Where the robot's parts, the controller and the button bindings live. */
public class RobotContainer {
  private final CommandXboxController driver =
      new CommandXboxController(ControllerConstants.DRIVER_CONTROLLER);

  public final Arm arm = new Arm();

  public RobotContainer() {
    arm.setDefaultCommand(new ManualArm(arm, () -> -driver.getLeftY()));
    configureBindings();
  }

  private void configureBindings() {
    // Part 5: last lesson's preset, now on an arm with gravity. Tap Y (V on the keyboard).
    driver.y().onTrue(new ArmToAngle(arm, ArmConstants.PRESET_ANGLE));
  }

  public Command getAutonomousCommand() {
    return Commands.none();
  }
}
