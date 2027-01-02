package first.robot.Mechanisms.Gripper;

import org.littletonrobotics.junction.AutoLog;

public interface GripperIO {

    @AutoLog
    public class GripperInputs{
        double angle;
        double rollerPos;
        double rollerVel;
        double anglePos;
        double angleMotorCurrent;
        double rollerMotorCurrnet;
    }

    void stopRollerMotor();

    void stopAngleMotor();

    void startRollerMotor();

    void reverseRollerMotor();

    void setAngle(double angle);

    void setPosAsZero();

    void startResetAngle();

    double getAngle();

    boolean isRollerStalling();

    boolean isAngleStalling();

    void updateInputs(GripperInputs inputs);





    
}
