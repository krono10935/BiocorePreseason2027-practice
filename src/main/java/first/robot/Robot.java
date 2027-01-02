// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.littletonrobotics.junction.LogFileUtil;
import org.littletonrobotics.junction.LoggedOpModeRobot;
import org.littletonrobotics.junction.Logger;
import org.littletonrobotics.junction.networktables.NT4Publisher;
import org.littletonrobotics.junction.wpilog.WPILOGReader;
import org.littletonrobotics.junction.wpilog.WPILOGWriter;
import org.wpilib.command3.Scheduler;
import org.wpilib.epilogue.Epilogue;
import org.wpilib.epilogue.Logged;
import org.wpilib.framework.OpModeRobot;

import first.robot.Mechanisms.Gripper.Gripper;

@Logged
public class Robot extends LoggedOpModeRobot {
  private Gripper gripper = new Gripper();
  public Robot() {
    if(isReal()){
      Logger.addDataReceiver(new WPILOGWriter());
      Logger.addDataReceiver(new NT4Publisher());
      Logger.setVendorLogDirectory("home/systemcore/logs/");
    }
    else {
      setUseTiming(false);
      String lopPath = LogFileUtil.findReplayLog();
      Logger.setReplaySource(new WPILOGReader(lopPath));
      Logger.addDataReceiver(new WPILOGWriter(LogFileUtil.addPathSuffix(lopPath, "_sim")).withNoCompression());
    }

    Logger.start();
  }

  @Override
  public void robotPeriodic() {
    Scheduler.getDefault().run();
    Epilogue.update(this);

    gripper.updateInputs();
  }
}
