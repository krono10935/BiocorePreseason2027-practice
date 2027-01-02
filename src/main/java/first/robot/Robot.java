// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import java.io.File;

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
import first.robot.RobotConstants.RobotModes;

@Logged
public class Robot extends LoggedOpModeRobot {
  private Gripper gripper = new Gripper();
   
  public Robot() {

    switch(RobotConstants.ROBOT_MODE){
      case REAL:
        File usb = new File("/U");

        if(usb.exists()){
          Logger.addDataReceiver(new WPILOGWriter());
          Logger.addDataReceiver(new NT4Publisher());
        }
        else{
          Logger.addDataReceiver(new WPILOGWriter("/home/systemcore/logs/"));
          Logger.addDataReceiver(new NT4Publisher());
        }

        break;
      
      case SIM:
        Logger.addDataReceiver(new NT4Publisher());
        break;
      
      case REPLAY:
        replayMode();
        break;
        
    }
    

    Logger.start();

  }


  @Override
  public void robotPeriodic() {
    Scheduler.getDefault().run();
    Epilogue.update(this);

    gripper.updateInputs();
  }


   private void replayMode(){
      setUseTiming(false);
      String logPath = LogFileUtil.findReplayLog();
      System.out.println(logPath);
      Logger.setReplaySource(new WPILOGReader(logPath));
      Logger.addDataReceiver(new WPILOGWriter(LogFileUtil.addPathSuffix(logPath, "_sim")));
  }
}
