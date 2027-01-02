package first.robot;

import org.wpilib.framework.RobotBase;


public class RobotConstants {

    public enum RobotModes {
    REAL,
    SIM,
    REPLAY
    }
    public static final RobotModes simMode = RobotModes.SIM;

    public static final RobotModes ROBOT_MODE = RobotBase.isReal() ? RobotModes.REAL : simMode;

}
