package frc.robot

import edu.wpi.first.wpilibj2.command.Command

class RunIntakeCommand(
    private val intakeSubsystem: IntakeRollerSubsystem,
    private val speed : Double
) : Command() {

    init {
        addRequirements(intakeSubsystem)
    }

    override fun execute() {
        intakeSubsystem.setSpeed(speed)
    }

    override fun end(interrupted: Boolean) {
        intakeSubsystem.stop()
    }

    override fun isFinished(): Boolean {
        return false
    }
}