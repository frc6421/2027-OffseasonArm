package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

public class DriveTrainSubsystem extends SubsystemBase {

    private TalonFX right_front = new TalonFX(DriveTrainConstant.right_front_ID);
    private TalonFX right_back = new TalonFX(DriveTrainConstant.right_back_ID);
    private TalonFX left_front = new TalonFX(DriveTrainConstant.left_front_ID);
    private TalonFX left_back = new TalonFX(DriveTrainConstant.left_back_ID);

  /** Creates a new ArmSubsystem. */
  public DriveTrainSubsystem() {
    
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
    
}
