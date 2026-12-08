package frc.robot

import.com.ctre.phoenix6.configs.TalonFXConfiguration
import com.ctre.phoenix6.controls.DutyCycleOut
import com.ctre.phoenix6.hardware.TalonFX
import com.ctre.phoenix6.signals.InvertedValue
import com.ctre.phoenix6.signals.NeutralModeValue
import edu.wpi.first.wpilibj2.command.SubsystemBase

class IntakeRollerSubsystem : SubsystemBase() {
    private val motor = TalonFX(10)

    private val dutyCycleRequest = DutyCycleOut(0.0)

    init {
        val config = TalonFXConfiguration()

        config.CurrentLimits.StatorCurrentLimit = 40.0
        config.CurrentLimits.StatorCurrentLimitEnable = true

        config.MotorOutput.NeutralMode = NeutralModeValue.Brake
        config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive

        motor.configurator.apply(config)
    }

    fun setSpeed(speed: Double) {
        val safeSpeed = speed.coerceIn(-1.0, 1.0)
        motor.setControl(dutyCycleRequest.withOutput(safeSpeed))
    }

    fun stop() {
        motor.stopMotor()
    }
}