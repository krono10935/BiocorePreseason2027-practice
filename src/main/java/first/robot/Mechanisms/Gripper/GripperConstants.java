package first.robot.Mechanisms.Gripper;

import org.wpilib.hardware.bus.CANPort;


import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.NeutralOut;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.signals.GravityTypeValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class GripperConstants {


    public static final int ROLLER_MOTOR_ID= 1;

    public static final int ANGLE_MOTOR_ID = 2;

    public static final CANBus BUS = new CANBus(CANPort.CAN_D1);

    public static final VoltageOut VOLT_REQUEST = new VoltageOut(0);
    public static final PositionVoltage POSITION_VOLTAGE = new PositionVoltage(0);
    public static final NeutralOut NO_POWER = new NeutralOut();

    public static final double ROLLER_INTAKE_VOLTAGE = 6.0;
    public static final double ROLLER_OUTAKE_VOLTAGE = -4.0;
    public static final double RESET_ANGLE_VOLTAGE = -3.0;

    public static final double ANGLE_GEAR_RATIO = 25.0;
    public static final double ROLLER_GEAR_RATIO = 3.0;

    public static final double INTAKE_OUTAKE_ANGLE = 45.0;


    public static final TalonFXConfiguration ANGLE_CONFIG = new TalonFXConfiguration();
    {
        ANGLE_CONFIG.Feedback.SensorToMechanismRatio = ANGLE_GEAR_RATIO;

        ANGLE_CONFIG.CurrentLimits.StatorCurrentLimitEnable = true;
        ANGLE_CONFIG.CurrentLimits.StatorCurrentLimit = 40;

        ANGLE_CONFIG.CurrentLimits.SupplyCurrentLimitEnable = true;
        ANGLE_CONFIG.CurrentLimits.SupplyCurrentLimit = 20;

        ANGLE_CONFIG.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    }
    public static final Slot0Configs ANGLE_SLOT0_CONFIG = ANGLE_CONFIG.Slot0;
     {
        ANGLE_SLOT0_CONFIG.kG = 0.4;
        ANGLE_SLOT0_CONFIG.GravityType = GravityTypeValue.Arm_Cosine;
        ANGLE_SLOT0_CONFIG.kP = 0.24;
        ANGLE_SLOT0_CONFIG.kI = 0.0;
        ANGLE_SLOT0_CONFIG.kD = 0.1;
     }


    public static final TalonFXConfiguration ROLLER_CONFIG = new TalonFXConfiguration();
    {
        ROLLER_CONFIG.Feedback.SensorToMechanismRatio = ROLLER_GEAR_RATIO;

        ROLLER_CONFIG.CurrentLimits.StatorCurrentLimitEnable = true;
        ROLLER_CONFIG.CurrentLimits.StatorCurrentLimit = 40;

        ROLLER_CONFIG.CurrentLimits.SupplyCurrentLimitEnable = true;
        ROLLER_CONFIG.CurrentLimits.SupplyCurrentLimit = 20;

        ROLLER_CONFIG.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    }
    public static final Slot0Configs ROLLER_SLOT0_CONFIG = ROLLER_CONFIG.Slot0;
     {
        ROLLER_SLOT0_CONFIG.kV = 0.1;
        ROLLER_SLOT0_CONFIG.kS = 0.1;
        ROLLER_SLOT0_CONFIG.kP = 0.11;
        ROLLER_SLOT0_CONFIG.kI = 0.0;
        ROLLER_SLOT0_CONFIG.kV = 0.0;
     }
    
   
    

    
    

    

}
