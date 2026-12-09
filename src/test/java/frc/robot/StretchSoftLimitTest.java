package frc.robot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.ctre.phoenix6.configs.SoftwareLimitSwitchConfigs;
import frc.robot.constants.ArmConstants;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Stretch goal. This one doesn't have to pass for your pull request check to go green. */
@Tag("stretch")
class StretchSoftLimitTest extends LabTestBase {
  @Test
  void softLimitsAreSet() {
    SoftwareLimitSwitchConfigs limits = new SoftwareLimitSwitchConfigs();
    container.arm.getMotor().getConfigurator().refresh(limits, 1.0);

    assertTrue(limits.ForwardSoftLimitEnable, "Turn on ForwardSoftLimitEnable");
    assertTrue(limits.ReverseSoftLimitEnable, "Turn on ReverseSoftLimitEnable");
    assertEquals(ArmConstants.SOFT_LIMIT_HIGH / 360.0, limits.ForwardSoftLimitThreshold, 1e-4,
        "ForwardSoftLimitThreshold is in arm rotations: Degrees.of(SOFT_LIMIT_HIGH).in(Rotations)");
    assertEquals(ArmConstants.SOFT_LIMIT_LOW / 360.0, limits.ReverseSoftLimitThreshold, 1e-4,
        "ReverseSoftLimitThreshold is in arm rotations: Degrees.of(SOFT_LIMIT_LOW).in(Rotations)");
  }
}
