package first.robot.Mechanisms.ElevatorArm;

import org.wpilib.hardware.bus.CANPort;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.NeutralOut;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.signals.GravityTypeValue;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class ElevatorArmConstans {
    public static final int LEADER_ELEVATOR_MOTOR_ID= 1;
    public static final int FOLLOWER_ELEVATOR_ONE_ID = 3;
    

    public static final int LEADER_ARM_MOTOR_ID = 2;
    public static final int FOLLOWER_ARM_ONE_ID = 4;
    public static final int FOLLOWER_ARM_TWO_ID = 5;
    public static final int FOLLOWER_ARM_THREE_ID = 6;

    public static final CANBus BUS = new CANBus(CANPort.CAN_D1);

    public static final VoltageOut VOLT_REQUEST = new VoltageOut(0);
    public static final PositionVoltage POSITION_VOLTAGE = new PositionVoltage(0);
    public static final NeutralOut NO_POWER = new NeutralOut();

    public static final double ELEVATOR_EXTAND_VOLTAGE = 6.0;
    public static final double RESET_ARM_AND_HIGHT_VOLTAGE = -3.0;

    public static final double ARM_GEAR_RATIO = 25.0;
    public static final double ELEVATOR_GEAR_RATIO = 12.0;

    public static final double INTAKE_ARM_ANGLE = 0.0;
    public static final double OUTAKE_ARM_ANGLE = 125.0;

    public static final double ELEVATOR_WHEEL_DIAMETER = 50.0;
    public static final double ELEVATOR_METER_PER_TURN = 0.01309;

    public static final double MAX_ELEVATOR_HIGHT_METERS = 1.5;
    public static final double MIN_ELEVATOR_HIGHT_METERS =0.0;




    public static final TalonFXConfiguration ARM_CONFIG = new TalonFXConfiguration();
    {
        ARM_CONFIG.Feedback.SensorToMechanismRatio = ARM_GEAR_RATIO;

        ARM_CONFIG.CurrentLimits.StatorCurrentLimitEnable = true;
        ARM_CONFIG.CurrentLimits.StatorCurrentLimit = 40;

        ARM_CONFIG.CurrentLimits.SupplyCurrentLimitEnable = true;
        ARM_CONFIG.CurrentLimits.SupplyCurrentLimit = 20;

        ARM_CONFIG.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;

        ARM_CONFIG.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    }
    public static final Slot0Configs ARM_SLOT0_CONFIG = ARM_CONFIG.Slot0;
     {
        ARM_SLOT0_CONFIG.kG = 0.4;
        ARM_SLOT0_CONFIG.GravityType = GravityTypeValue.Arm_Cosine;
        ARM_SLOT0_CONFIG.kP = 0.24;
        ARM_SLOT0_CONFIG.kI = 0.0;
        ARM_SLOT0_CONFIG.kD = 0.1;
     }


    public static final TalonFXConfiguration ELEVATOR_CONFIG = new TalonFXConfiguration();
    {
        ELEVATOR_CONFIG.Feedback.SensorToMechanismRatio = ELEVATOR_GEAR_RATIO;

        ELEVATOR_CONFIG.CurrentLimits.StatorCurrentLimitEnable = true;
        ELEVATOR_CONFIG.CurrentLimits.StatorCurrentLimit = 40;

        ELEVATOR_CONFIG.CurrentLimits.SupplyCurrentLimitEnable = true;
        ELEVATOR_CONFIG.CurrentLimits.SupplyCurrentLimit = 20;
        
        ELEVATOR_CONFIG.SoftwareLimitSwitch.ForwardSoftLimitEnable = true;
        ELEVATOR_CONFIG.SoftwareLimitSwitch.ForwardSoftLimitThreshold = MAX_ELEVATOR_HIGHT_METERS / ELEVATOR_METER_PER_TURN;
        ELEVATOR_CONFIG.SoftwareLimitSwitch.ReverseSoftLimitEnable = true;
        ELEVATOR_CONFIG.SoftwareLimitSwitch.ReverseSoftLimitThreshold = MIN_ELEVATOR_HIGHT_METERS;

        ELEVATOR_CONFIG.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    }
    public static final Slot0Configs ELEVATOR_SLOT0_CONFIG = ELEVATOR_CONFIG.Slot0;
     {
        ELEVATOR_SLOT0_CONFIG.kV = 0.1;
        ELEVATOR_SLOT0_CONFIG.kS = 0.1;
        ELEVATOR_SLOT0_CONFIG.kP = 0.11;
        ELEVATOR_SLOT0_CONFIG.kI = 0.0;
        ELEVATOR_SLOT0_CONFIG.kV = 0.0;
     }
}
