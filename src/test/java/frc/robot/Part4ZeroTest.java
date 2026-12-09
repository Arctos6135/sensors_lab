package frc.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import frc.robot.constants.ArmConstants;
import org.junit.jupiter.api.Test;

class Part4ZeroTest extends LabTestBase {
  @Test
  void angleIsRightWhenTheRobotTurnsOn() {
    assertEquals(ArmConstants.START_ANGLE, container.arm.getAngleDegrees(), 0.5,
        "The arm starts on its hard stop at START_ANGLE. "
            + "Call motor.setPosition(Degrees.of(ArmConstants.START_ANGLE)) in the Arm constructor.");
  }

  @Test
  void horizontalReadsZero() {
    teleport(-15.0);
    assertEquals(-15.0, container.arm.getAngleDegrees(), 0.5,
        "Below horizontal should read negative");

    teleport(0.0);
    assertEquals(0.0, container.arm.getAngleDegrees(), 0.5,
        "A horizontal arm should read 0 degrees");
  }

  @Test
  void straightUpReadsNinety() {
    teleport(90.0);
    assertEquals(90.0, container.arm.getAngleDegrees(), 0.5,
        "An arm pointing straight up should read 90 degrees");
  }
}
