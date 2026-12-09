package frc.robot;

import com.ctre.phoenix6.unmanaged.Unmanaged;
import edu.wpi.first.hal.HAL;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.simulation.DriverStationSim;
import edu.wpi.first.wpilibj.simulation.XboxControllerSim;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import frc.robot.subsystems.arm.ArmSim;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

/**
 * Shared setup for the lab tests. You don't need to change anything in src/test.
 *
 * <p>Each test gets a fresh RobotContainer, an enabled robot, and a pretend Xbox controller on
 * port 0. {@link #step(int)} runs the robot loop like the real robot does every 20 ms.
 */
public abstract class LabTestBase {
  protected RobotContainer container;
  protected XboxControllerSim xbox;

  @BeforeEach
  void setUpRobot() {
    HAL.initialize(500, 0);
    resetScheduler();

    DriverStationSim.resetData();
    DriverStationSim.setDsAttached(true);
    DriverStationSim.setAutonomous(false);
    DriverStationSim.setEnabled(true);

    xbox = new XboxControllerSim(0);
    xbox.setButtonCount(10);
    xbox.setAxisCount(6);
    DriverStationSim.notifyNewData();
    DriverStation.refreshData();

    container = new RobotContainer();
    settle();
  }

  @AfterEach
  void tearDownRobot() {
    resetScheduler();
    container.arm.close();
  }

  private static void resetScheduler() {
    CommandScheduler scheduler = CommandScheduler.getInstance();
    scheduler.cancelAll();
    scheduler.unregisterAllSubsystems();
    scheduler.getActiveButtonLoop().clear();
    scheduler.clearComposedCommands();
  }

  protected ArmSim sim() {
    return container.arm.getSim();
  }

  /** Runs the robot loop {@code loops} times, 20 ms each. */
  protected void step(int loops) {
    for (int i = 0; i < loops; i++) {
      Unmanaged.feedEnable(100);
      DriverStationSim.notifyNewData();
      DriverStation.refreshData();
      CommandScheduler.getInstance().run();
      waitForMotor();
    }
  }

  /** Lets the simulated Kraken catch up, without moving the arm. */
  protected void settle() {
    waitForMotor();
    waitForMotor();
  }

  /** Moves the simulated arm straight to an angle and lets the encoder catch up. */
  protected void teleport(double degrees) {
    sim().teleport(degrees);
    settle();
  }

  private static void waitForMotor() {
    // The simulated Kraken runs on its own clock, so give it a moment to update its readings.
    try {
      Thread.sleep(25);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
