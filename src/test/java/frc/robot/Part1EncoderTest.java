package frc.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import frc.robot.constants.ArmConstants;
import org.junit.jupiter.api.Test;

class Part1EncoderTest extends LabTestBase {
  @Test
  void motorRotationsFollowTheArm() {
    teleport(0.0);
    double before = container.arm.getMotorRotations();

    teleport(30.0);
    double after = container.arm.getMotorRotations();

    // 30 degrees of arm is 30/360 of an arm turn, and the motor turns GEAR_RATIO times as much.
    double expected = 30.0 / 360.0 * ArmConstants.GEAR_RATIO;
    assertEquals(expected, after - before, 0.05,
        "getMotorRotations() should return the motor's rotor position (motor.getRotorPosition())");
  }

  @Test
  void motorRotationsGoDownWhenTheArmGoesDown() {
    teleport(60.0);
    double before = container.arm.getMotorRotations();

    teleport(15.0);
    double after = container.arm.getMotorRotations();

    assertEquals(-45.0 / 360.0 * ArmConstants.GEAR_RATIO, after - before, 0.05,
        "Moving the arm down should make getMotorRotations() smaller");
  }
}
