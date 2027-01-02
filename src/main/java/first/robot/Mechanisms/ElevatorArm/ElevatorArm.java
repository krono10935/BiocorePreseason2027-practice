package first.robot.Mechanisms.ElevatorArm;

import static org.wpilib.units.Units.Seconds;

import org.littletonrobotics.junction.Logger;
import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.command3.Trigger;

public class ElevatorArm implements Mechanism {
    private final ElevatorArmIO io;
    private final ElevatorArmInputsAutoLogged inputs = new ElevatorArmInputsAutoLogged();

    Trigger isAtMaxOrMinHeight = new Trigger(this::isElevatorStalling).debounce(Seconds.of(0.2));
    Trigger isAtMaxOrMinAngle = new Trigger(this::isArmStalling).debounce(Seconds.of(0.2));

    private Heights convertToHeight(double height){
        if(height >= 1.4){
            return Heights.HIGH;
        }
        else if(height < 1.4 || height >= 0.65){
            return Heights.MID;
        }
        return Heights.LOW;
    }

    public ElevatorArm(){
        io = new ElevatorArmIOTalon();
    }

    public void stopElevatorMotor(){
        io.stopElevatorMotor();
    }

    public void stopArmMotor(){
        io.stopArmMotor();
    }

    public void reverseElevatorMotor(){
        io.reverseElevatorMotor();
    }

    public void setArmAngle(double angle){
        io.setArmAngle(angle);
    }

    public void setElevatorHight(Heights height){
        io.setElevatorHight(height);
    }

    public void setArmPosAsZero(){
        io.setArmPosAsZero();
    }

    public void setHightAsZero(){
        io.setHightAsZero();
    }

    public void startResetArmAngle(){
        io.startResetArmAngle();
    }

    public boolean isArmStalling(){
        return io.isArmStalling();
    }

    public boolean isElevatorStalling(){
        return io.isElevatorStalling();
    }

     public void updateInputs(){
        io.updateInputs(inputs);
        Logger.processInputs(getName(), inputs);

        String currCommand = getRunningCommands() == null ? "none" : getRunningCommands().toString();
        Logger.recordOutput("ElevatorArm/Current commands",currCommand);
    }


    //commands

    public Command KeepElevatorHeight(){
        return run(coroutine -> {
            double height_in_meters = inputs.elevatorHeightInMeters;
            Heights height = convertToHeight(height_in_meters);
            setElevatorHight(height);
        }).named("keep Elevator Height");
    }

}
