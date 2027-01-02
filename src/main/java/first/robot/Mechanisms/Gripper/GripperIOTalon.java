package first.robot.Mechanisms.Gripper;
import static org.wpilib.units.Units.Degrees;
import static org.wpilib.units.Units.Rotations;

import com.ctre.phoenix6.hardware.TalonFX;

public class GripperIOTalon implements GripperIO{


    private TalonFX rollerMotor;
    private TalonFX angleMotor;

    public GripperIOTalon(){

        rollerMotor =new TalonFX(GripperConstants.ROLLER_MOTOR_ID, GripperConstants.BUS);
        {
            rollerMotor.getConfigurator().apply(GripperConstants.ROLLER_CONFIG);
        }

        angleMotor = new TalonFX(GripperConstants.ANGLE_MOTOR_ID, GripperConstants.BUS);
        {
            rollerMotor.getConfigurator().apply(GripperConstants.ANGLE_CONFIG);
        }

    }

    @Override
    public void stopRollerMotor() {
        rollerMotor.setControl(GripperConstants.NO_POWER);
    }

    @Override
    public void stopAngleMotor(){
        angleMotor.setControl(GripperConstants.NO_POWER);
    }

    @Override
    public void startRollerMotor() {
        rollerMotor.setControl(GripperConstants.VOLT_REQUEST.withOutput(GripperConstants.ROLLER_INTAKE_VOLTAGE));
    }

    @Override
    public void reverseRollerMotor(){
        rollerMotor.setControl(GripperConstants.VOLT_REQUEST.withOutput(GripperConstants.ROLLER_OUTAKE_VOLTAGE));
    }

    @Override
    public void setAngle(double angle) {
        double rotation = Rotations.convertFrom(angle,Degrees);
        angleMotor.setControl(GripperConstants.POSITION_VOLTAGE.withPosition(rotation));
    
    }
    @Override
    public void startResetAngle(){
        angleMotor.setControl(GripperConstants.VOLT_REQUEST.withOutput(GripperConstants.RESET_ANGLE_VOLTAGE));
    }

    @Override
    public void setPosAsZero(){
        angleMotor.setPosition(0);
    }

    @Override
    public double getAngle(){
        return Degrees.convertFrom(angleMotor.getPosition().getValueAsDouble(),Rotations);
    }

    @Override
    public boolean isRollerStalling(){
        return (rollerMotor.getStatorCurrent().getValueAsDouble() >= 40 && rollerMotor.getVelocity().getValueAsDouble() <= 1);
    }

    @Override
    public boolean isAngleStalling(){
        return (angleMotor.getStatorCurrent().getValueAsDouble() >= 40 && angleMotor.getVelocity().getValueAsDouble() <= 1);
    }

    @Override
    public void updateInputs(GripperInputs inputs){
        inputs.angle = getAngle();

        inputs.rollerPos = rollerMotor.getPosition().getValueAsDouble();
        inputs.rollerVel = rollerMotor.getVelocity().getValueAsDouble();

        inputs.anglePos = angleMotor.getPosition().getValueAsDouble();

        inputs.angleMotorCurrent = angleMotor.getStatorCurrent().getValueAsDouble();
        inputs.rollerMotorCurrnet = rollerMotor.getStatorCurrent().getValueAsDouble();
        
    }

    
    

}