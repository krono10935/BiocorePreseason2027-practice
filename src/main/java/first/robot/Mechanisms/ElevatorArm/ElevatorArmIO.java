package first.robot.Mechanisms.ElevatorArm;

import org.littletonrobotics.junction.AutoLog;


public interface ElevatorArmIO {

    @AutoLog
    public class ElevatorArmInputs{
        double angle;
        double elevatorPos;
        double elevatorHeightInMeters;
        double elevatorVel;
        double armPos;
        double armMotorCurrent;
        double elevatorMotorCurrnet;
    }


    void stopElevatorMotor();

    void stopArmMotor();

    void reverseElevatorMotor();

    void setArmAngle(double armAngle);

    void setElevatorHight(Heights height);

    void setArmPosAsZero();

    void setHightAsZero();

    void startResetArmAngle();

    double getArmAngle();

    double getHeight();

    boolean isElevatorStalling();

    boolean isArmStalling();

    void updateInputs(ElevatorArmInputs inputs);
}
