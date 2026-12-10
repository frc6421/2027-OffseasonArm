package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;

import frc.robot.subsystems.ArmSubsystem;


public class RaiseArmTo extends CommandBase {
  private final ArmSubsystem armSubsystem;
  private final double targetPosition;

  public RaiseArmTo(ArmSubsystem armSubsystem, double targetPosition) {
    this.armSubsystem = armSubsystem;
    this.targetPosition = targetPosition;
    addRequirements(armSubsystem);
  }

  @Override
  public void initialize() {
    // Initialization code if needed
  }

  @Override
  public void execute() {
    // Code to raise the arm to the target position
    armSubsystem.raiseArmTo(targetPosition);
  }

  @Override
  public void end(boolean interrupted) {
    // Code to stop the arm movement if needed
    armSubsystem.stopArm();
  }

  @Override
  public boolean isFinished() {
    // Check if the arm has reached the target position
    return armSubsystem.isAtPosition(targetPosition);
  }
    
}
