import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class LiftKataTests {
    @Test
    fun `Opens the door when called on the same floor`() {
        val aFloor = Floor()
        val policy = LiftCallingPolicy(listOf(LiftArrivedAtFloor(aFloor)))
        assertEquals(OpenDoorsCommand, policy.evaluate(LiftCalledToGoUp(aFloor)))
    }
}

class LiftCallingPolicy(history: List<LiftEvent>) {
    fun evaluate(event: LiftEvent): LiftCommand {
        return OpenDoorsCommand
    }
}

data object OpenDoorsCommand : LiftCommand()

data class LiftCalledToGoUp(val floor: Floor) : LiftEvent()

data class LiftArrivedAtFloor(val floor: Floor) : LiftEvent()

sealed class LiftCommand

class Floor

sealed class LiftEvent
