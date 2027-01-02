package first.robot.Mechanisms.ElevatorArm;


import static org.wpilib.units.Units.Degrees;
import static org.wpilib.units.Units.Rotations;

import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

public class ElevatorArmIOTalon implements ElevatorArmIO {

    private TalonFX leaderElevatorMotor;
    private TalonFX folowerElevatorMotor;

    private TalonFX leaderArmMotor;
    private TalonFX followerArmMotorOne;
    private TalonFX followerArmMotorTwo;
    private TalonFX followerArmMotorThree;

    public ElevatorArmIOTalon(){
        leaderElevatorMotor = new TalonFX(ElevatorArmConstans.LEADER_ELEVATOR_MOTOR_ID,ElevatorArmConstans.BUS);
        {
            leaderElevatorMotor.getConfigurator().apply(ElevatorArmConstans.ELEVATOR_CONFIG);
        }
        folowerElevatorMotor = new TalonFX(ElevatorArmConstans.FOLLOWER_ELEVATOR_ONE_ID,ElevatorArmConstans.BUS);
        {
            folowerElevatorMotor.getConfigurator().apply(ElevatorArmConstans.ELEVATOR_CONFIG);
        }
        folowerElevatorMotor.setControl(new Follower(leaderElevatorMotor.getDeviceID(), MotorAlignmentValue.Aligned));

        leaderArmMotor = new TalonFX(ElevatorArmConstans.LEADER_ARM_MOTOR_ID,ElevatorArmConstans.BUS);
        {
            leaderArmMotor.getConfigurator().apply(ElevatorArmConstans.ARM_CONFIG);
        }
        followerArmMotorOne = new TalonFX(ElevatorArmConstans.FOLLOWER_ARM_ONE_ID,ElevatorArmConstans.BUS);
        {
            followerArmMotorOne.getConfigurator().apply(ElevatorArmConstans.ARM_CONFIG);
        }
        followerArmMotorTwo = new TalonFX(ElevatorArmConstans.FOLLOWER_ARM_TWO_ID,ElevatorArmConstans.BUS);
        {
            followerArmMotorTwo.getConfigurator().apply(ElevatorArmConstans.ARM_CONFIG);
        }
        followerArmMotorThree = new TalonFX(ElevatorArmConstans.FOLLOWER_ARM_THREE_ID,ElevatorArmConstans.BUS);
        {
            followerArmMotorThree.getConfigurator().apply(ElevatorArmConstans.ARM_CONFIG);
        }
        followerArmMotorOne.setControl(new Follower(leaderArmMotor.getDeviceID(), MotorAlignmentValue.Aligned));
        followerArmMotorTwo.setControl(new Follower(leaderArmMotor.getDeviceID(), MotorAlignmentValue.Aligned));
        followerArmMotorThree.setControl(new Follower(leaderArmMotor.getDeviceID(), MotorAlignmentValue.Aligned));
    }


    @Override
    public void stopElevatorMotor() {
        leaderElevatorMotor.setControl(ElevatorArmConstans.NO_POWER);
    }

    @Override
    public void stopArmMotor() {
        leaderArmMotor.setControl(ElevatorArmConstans.NO_POWER);
    }

    @Override
    public void reverseElevatorMotor() {
        leaderElevatorMotor.setControl(ElevatorArmConstans.VOLT_REQUEST.withOutput(ElevatorArmConstans.RESET_ARM_AND_HIGHT_VOLTAGE));
    }

    @Override
    public void setArmAngle(double armAngle) {
        double rotations = Rotations.convertFrom(armAngle,Degrees);
        leaderArmMotor.setControl(ElevatorArmConstans.POSITION_VOLTAGE.withPosition(rotations));
    }

    @Override
    public void setElevatorHight(Heights height) {
        double rotations = height.getHeight() / ElevatorArmConstans.ELEVATOR_METER_PER_TURN;
        leaderElevatorMotor.setControl(ElevatorArmConstans.POSITION_VOLTAGE.withPosition(rotations));
    }

    @Override
    public void setArmPosAsZero() {
        leaderArmMotor.setPosition(0);
    }

    @Override
    public void setHightAsZero() {
        leaderElevatorMotor.setPosition(0);
    }

    @Override
    public void startResetArmAngle() {
        leaderArmMotor.setControl(ElevatorArmConstans.VOLT_REQUEST.withOutput(ElevatorArmConstans.RESET_ARM_AND_HIGHT_VOLTAGE));
    }

    @Override
    public double getArmAngle() {
        return Degrees.convertFrom(leaderArmMotor.getPosition().getValueAsDouble(),Rotations);
    }

    @Override
    public double getHeight(){
        return leaderElevatorMotor.getPosition().getValueAsDouble() / ElevatorArmConstans.ELEVATOR_METER_PER_TURN;
    }

    @Override
    public boolean isElevatorStalling() {
        return (leaderElevatorMotor.getStatorCurrent().getValueAsDouble() >= 40 && leaderElevatorMotor.getVelocity().getValueAsDouble() <= 1);
    }

    @Override
    public boolean isArmStalling() {
        return (leaderArmMotor.getStatorCurrent().getValueAsDouble() >= 40 && leaderArmMotor.getVelocity().getValueAsDouble() <= 1);
    }

    @Override
    public void updateInputs(ElevatorArmInputs inputs) {
        inputs.angle = getArmAngle();
        inputs.elevatorHeightInMeters = getHeight();

        inputs.elevatorPos = leaderElevatorMotor.getPosition().getValueAsDouble();
        inputs.elevatorVel = leaderElevatorMotor.getVelocity().getValueAsDouble();

        inputs.armPos = leaderArmMotor.getPosition().getValueAsDouble();

        inputs.armMotorCurrent = leaderArmMotor.getStatorCurrent().getValueAsDouble();
        inputs.elevatorMotorCurrnet = leaderElevatorMotor.getStatorCurrent().getValueAsDouble();


        
        
    }
    
}
