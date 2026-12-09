package frc.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.ctre.phoenix6.configs.FeedbackConfigs;
import frc.robot.constants.ArmConstants;
import org.junit.jupiter.api.Test;

class Part3MechanismRatioTest extends LabTestBase {
  @Test
  void theKrakenKnowsTheGearRatio() {
    FeedbackConfigs feedback = new FeedbackConfigs();
    container.arm.getMotor().getConfigurator().refresh(feedback, 1.0);
    assertEquals(ArmConstants.GEAR_RATIO, feedback.SensorToMechanismRatio, 1e-6,
        "Set config.Feedback.SensorToMechanismRatio to ArmConstants.GEAR_RATIO before apply(config)");
  }

  @Test
  void getPositionIsInArmRotations() {
    teleport(0.0);
    double before = container.arm.getMotor().getPosition().getValueAsDouble();

    teleport(90.0);
    double after = container.arm.getMotor().getPosition().getValueAsDouble();

    assertEquals(0.25, after - before, 0.005,
        "With SensorToMechanismRatio set, a 90 degree move is a quarter of an arm rotation");
  }

  @Test
  void angleIsStillRight() {
    teleport(20.0);
    double before = container.arm.getAngleDegrees();

    teleport(80.0);
    double after = container.arm.getAngleDegrees();

    assertEquals(60.0, after - before, 0.5,
        "getAngleDegrees() should still change by 60 when the arm moves 60 degrees. "
            + "Now Phoenix has already divided by the gear ratio: use getPosition() and .in(Degrees).");
  }
}
