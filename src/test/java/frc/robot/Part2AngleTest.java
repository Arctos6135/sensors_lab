package frc.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Part2AngleTest extends LabTestBase {
  @Test
  void angleChangesAsMuchAsTheArmMoves() {
    teleport(0.0);
    double before = container.arm.getAngleDegrees();

    teleport(45.0);
    double after = container.arm.getAngleDegrees();

    assertEquals(45.0, after - before, 0.5,
        "When the arm moves 45 degrees, getAngleDegrees() should change by 45. "
            + "Divide the motor rotations by GEAR_RATIO, then multiply by 360.");
  }

  @Test
  void angleGoesDownWhenTheArmGoesDown() {
    teleport(100.0);
    double before = container.arm.getAngleDegrees();

    teleport(10.0);
    double after = container.arm.getAngleDegrees();

    assertEquals(-90.0, after - before, 0.5,
        "When the arm moves down 90 degrees, getAngleDegrees() should drop by 90");
  }
}
