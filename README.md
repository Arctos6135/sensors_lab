# Lab: Sensors and Units

Written for **WPILib 2026** and **Phoenix 6**. Last lesson's arm made up its own angle. Today it gets a real Kraken X60 with a real (simulated) encoder, and you teach the code to turn motor rotations into an arm angle in degrees. No robot needed: the simulator adds gravity and momentum.

**Angles in this project:** degrees, **0 = horizontal**, up is positive. The arm rests on its bottom hard stop at **-30°** when the robot turns on.

## What's in this project

| File | What's there | Do you edit it? |
|---|---|---|
| `subsystems/arm/Arm.java` | The arm and its Kraken | **Parts 1–4** |
| `subsystems/arm/ArmSim.java` | Pretend physics: gravity, momentum, and the Kraken's encoder | No |
| `constants/ArmConstants.java` | Gear ratio, angles, speeds | No (use them!) |
| `commands/arm/ManualArm.java` | Drives the arm from the stick (default command) | No |
| `commands/arm/ArmToAngle.java` | Last lesson's preset, unchanged | No, just run it in Part 5 |
| `src/test/java/frc/robot/` | Tests that check each part. The failure messages give hints. | No |

## Part 1: Get the code and read the encoder (7 min)

1. Fork the lab repo on GitHub, then **Git: Clone** your fork in VS Code.
2. Run **WPILib: Simulate Robot Code** with **Sim GUI**. Drag **Keyboard 0** onto **Joystick 0** and click **Teleoperated**. Hold **W** and **S** to move the arm.
3. Open **AdvantageScope** (it came with WPILib), choose **File → Connect to Simulator**, and drag `SmartDashboard/Arm/MotorRotations` and `SmartDashboard/Arm/TrueAngle` onto a line graph.
4. In `Arm.getMotorRotations()`, return `motor.getRotorPosition().getValueAsDouble()`.
- ✅ **Check:** restart the sim. Move the arm and watch `MotorRotations` change much more than the arm does. `Part1EncoderTest` passes.
- 🤔 **Think:** the arm moved about 90°. How many times did the motor turn? Why?
- **Commit:** "Part 1: read the encoder"

## Part 2: Gear ratio by hand (5 min)

- In `getAngleDegrees()`, turn motor rotations into arm degrees using `ArmConstants.GEAR_RATIO`. One arm rotation is how many motor rotations? One arm rotation is how many degrees?
- ✅ **Check:** graph `Arm/Angle` next to `Arm/TrueAngle`. They move together but don't match yet (that's Part 4). `Part2AngleTest` passes.
- **Commit:** "Part 2: gear ratio by hand"

## Part 3: Let Phoenix do it (5 min)

- In the `Arm` constructor, set `config.Feedback.SensorToMechanismRatio = ArmConstants.GEAR_RATIO;` (before `apply(config)`).
- Now `motor.getPosition()` counts **arm** rotations. Replace your Part 2 math with `motor.getPosition().getValue().in(Degrees)`.
- ✅ **Check:** `Arm/Angle` behaves exactly as before. `Part3MechanismRatioTest` passes.
- 🤔 **Think:** why is it better to put the gear ratio in the motor's config than in your own math?
- **Commit:** "Part 3: SensorToMechanismRatio"

## Part 4: Where is zero? (4 min)

- When the robot turns on, the encoder reads 0, but the arm is really at -30°. In the constructor, after `apply(config)`, call `motor.setPosition(Degrees.of(ArmConstants.START_ANGLE));`
- ✅ **Check:** restart the sim. `Arm/Angle` now matches `Arm/TrueAngle`: -30 at the start, 0 when horizontal. `Part4ZeroTest` passes.
- **Commit:** "Part 4: zero at horizontal"

## Part 5: Last lesson's preset on a real arm (2 min)

- In the sim, tap **Y** (the **V** key). This runs last lesson's `ArmToAngle` toward 45°. Watch the graph.
- 🤔 **Think:** describe what the arm does, and why. (Answer in your pull request. We fix it next lesson.)

## Part 6: Hand it in (2 min)

1. Run **WPILib: Test Robot Code** once more.
2. Push your commits (**Sync Changes**).
3. On GitHub, open your fork and click **Contribute → Open pull request**. Title it **Lab 3 – Your Name**, and answer the questions in the description.
4. Wait for the check. Green means every required test passed. If it's red, click **Details**, then **Summary**, to see which test failed.

## Stretch goal

**Soft limits:** make the Kraken refuse to drive past `SOFT_LIMIT_LOW` and `SOFT_LIMIT_HIGH`. Look in `config.SoftwareLimitSwitch`. The thresholds are in arm rotations, so use `Degrees.of(...).in(Rotations)`. Try to drive the arm into the top with W. `StretchSoftLimitTest` checks it.
