import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class LiftKataTests {
    @Test
    fun FailingTest() {
        val floor0 = Floor()
        val policy = LiftCallingPolicy(listOf(LiftArrivedAtFloor(floor0)))
        assertEquals(OpenDoorsCommand, policy.evaluate(LiftCalledToGoUp(floor0)))
    }
}

class LiftCallingPolicy(listOf: List<LiftEvent>) {
    fun evaluate(liftCalledToGoUp: LiftEvent): LiftCommand {
        return OpenDoorsCommand
    }
}

data object OpenDoorsCommand: LiftCommand()

data class LiftCalledToGoUp(val floor: Floor): LiftEvent()

data class LiftArrivedAtFloor(val floor: Floor): LiftEvent()

sealed class LiftCommand

class Floor

sealed class LiftEvent {

}
