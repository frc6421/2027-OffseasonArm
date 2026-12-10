# FRC Java Development – 2026

## Project Overview

This repository serves as a starting point for developing FRC robot code using Java and WPILib's command-based framework.

The goal is to develop an understanding of robot software architecture, hardware abstraction, simulation, and closed-loop control.

The project emphasizes building functional systems, testing them, and improving their performance through iteration.


### File Responsibilities

| File | Responsibility |
|---|---|
| `Robot.java` | Main robot lifecycle and initialization |
| `RobotContainer.java` | Subsystem initialization, command bindings, and robot configuration |
| `Arm.java` | Arm subsystem and hardware abstraction |
| `ArmConstants.java` | Arm-specific configuration values |
| `RaiseArmTo.java` | Command responsible for moving the arm to a target position |
| `Constants.java` | Shared robot configuration values |

---

# Java Import Reference

The following imports are commonly used when developing FRC robot code.

Imports are organized by library and functionality. Not every import is required for every project.

## 1. WPILib – Command-Based Framework

### Subsystems
```java
import edu.wpi.first.wpilibj2.command.SubsystemBase;
```
### Commands
```java
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.ParallelRaceGroup;
import edu.wpi.first.wpilibj2.command.ConditionalCommand;
import edu.wpi.first.wpilibj2.command.WaitCommand;
```
### Controller Inputs
```java
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
```

## 2. WPILib – Hardware & Sensors

### General Hardware
```java
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.DutyCycleEncoder;
import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.Servo;
```

### Motor Controllers
```java
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj.motorcontrol.MotorControllerGroup;
```

## 3. WPILib – Math & Control

### PID Control
```java
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.controller.ProfiledPIDController;
```

### Feedforward
```java
import edu.wpi.first.math.controller.ArmFeedforward;
import edu.wpi.first.math.controller.SimpleMotorFeedforward;
```

### Motion Profiling
```java
import edu.wpi.first.math.trajectory.TrapezoidProfile;
```

### Geometry & Units
```java
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.units.Units;
```

## 4. WPILib – Simulation

### Mechanism Simulation
```java
import edu.wpi.first.wpilibj.simulation.SingleJointedArmSim;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;
import edu.wpi.first.wpilibj.simulation.RoboRioSim;
import edu.wpi.first.wpilibj.simulation.BatterySim;
```

### Simulation Visualization
```java
import edu.wpi.first.wpilibj.smartdashboard.Mechanism2d;
import edu.wpi.first.wpilibj.smartdashboard.MechanismLigament2d;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
```

## 5. CTRE Phoenix 6 – Kraken / Talon FX

For Kraken X60 motors and Talon FX motor controllers.

### Hardware
```java
import com.ctre.phoenix6.hardware.TalonFX;
```

### Motor Control Requests
```java
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
```

### Configuration
```java
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.NeutralModeValue;
```

## 6. WPILib – Dashboard & Telemetry

### SmartDashboard
```java
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
```

### Data Logging
```java
import edu.wpi.first.util.datalog.DataLogManager;
import edu.wpi.first.wpilibj.DataLogManager;
```

## 7. Java Standard Library

These classes are included with Java and do not require additional vendor dependencies.

```java
import java.util.function.DoubleSupplier;
import java.util.function.BooleanSupplier;
import java.util.Optional;
import java.util.List;
import java.util.ArrayList;
```

---

# API Documentation

Official documentation should be your first resource when learning how to use a class or library.

API Documentation

Official documentation should be your first resource when learning how to use a class or library.

Library	Documentation
WPILib Java API	https://github.wpilib.org/allwpilib/docs/release/java/
WPILib Guides	https://docs.wpilib.org/
REVLib Java API	https://codedocs.revrobotics.com/java/
CTRE Phoenix 6	https://v6.docs.ctr-electronics.com/en/docs-2026/
AdvantageKit	https://docs.advantagekit.org/

Navigating API Documentation

When looking for functionality in an API, pay attention to:

Constructors: How do you create an instance of a class?

Methods: What functionality does the class provide?

Parameters: What information must be passed into a method?

Return Types: What information does a method give back?

Inheritance: Does the class extend another class?

Interfaces: Does the class implement any interfaces?

Important Notes

    This project targets the 2026 WPILib release.

    Vendor-specific imports require their corresponding vendor libraries.

    Not every import listed here is available in every project.

    Always verify API compatibility with the installed library version.

    Avoid importing classes that are not being used.