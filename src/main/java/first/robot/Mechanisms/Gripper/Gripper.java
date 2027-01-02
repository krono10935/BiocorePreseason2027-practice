package first.robot.Mechanisms.Gripper;

import static org.wpilib.units.Units.Seconds;

import org.littletonrobotics.junction.Logger;
import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.command3.Trigger;

public class Gripper implements Mechanism {
    private final GripperIO io;
    private final GripperInputsAutoLogged inputs = new GripperInputsAutoLogged();

    Trigger isPieceIn = new Trigger(this::isRollerStuttering).debounce(Seconds.of(0.2));
    Trigger isAtMaxOrMinAngle = new Trigger(this::isAngleStuttering).debounce(Seconds.of(0.2));

    public Gripper(){
        io = new GripperIOTalon();
    }

    public void stopRollerMotor(){
        io.stopRollerMotor();
    }

    public void startRollerMotor(){
        io.startRollerMotor();
    }

    public void reverseRollerMotor(){
        io.reverseRollerMotor();
    }

    public void setAngle(double angle){
        io.setAngle(angle);
    }

    public void setPosAsZero(){
        io.setPosAsZero();
    }

    public void stopAngleMotor(){
        io.stopAngleMotor();
    }

    public void startResetAngle(){
        io.startResetAngle();
    }

    public boolean isRollerStuttering(){
        return io.isRollerStalling();
    }

    public boolean isAngleStuttering(){
        return io.isRollerStalling();
    }

    public void updateInputs(){
        io.updateInputs(inputs);
        Logger.processInputs(getName(), inputs);

        String currCommand = getRunningCommands() == null ? "none" : getRunningCommands().toString();
        Logger.recordOutput("Gripper/Current commands",currCommand);
    }

    //Commands

    public Command collect() {
        return run(coroutine -> {
            startRollerMotor();
            while(!isPieceIn.getAsBoolean()){
                setAngle(GripperConstants.INTAKE_OUTAKE_ANGLE);
                coroutine.yield();
            }
            
        })
        .whenExited(()-> {stopRollerMotor(); setAngle(0);})
        .named("collect");
    }

    public Command eject(){
        return run(coroutine -> {
            reverseRollerMotor();
            setAngle(GripperConstants.INTAKE_OUTAKE_ANGLE);
            coroutine.wait(Seconds.of(1));

        })
        .whenExited(()-> {stopRollerMotor(); setAngle(0);})
        .named("eject");
    }

    public Command findAngleZeroPos(){
        return run(coroutine -> {
            startResetAngle();
            coroutine.waitUntil(isAtMaxOrMinAngle);
            setPosAsZero();
        })
        .whenExited(()-> stopAngleMotor())
        .named("findAngleZeroPos");
    }



}
