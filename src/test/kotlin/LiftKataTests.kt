import org.junit.jupiter.api.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals

class LiftKataTests {
    @Test
    fun `Opens the door when called on the same floor`() {
        val aFloor = Floor()
        val policy = LiftCallingPolicy(listOf(LiftArrivedAtFloor(aFloor)))
        assertEquals(listOf(OpenDoorsCommand), policy.evaluate(LiftCalledToGoUp(aFloor)))
    }

    @Test
    fun `Policy does nothing when given the ding event`() {
        val aFloor = Floor()
        val policy = LiftCallingPolicy(listOf(LiftArrivedAtFloor(aFloor)))
        assertEquals(emptyList(), policy.evaluate(Dinged()))
    }
}

class Dinged: LiftEvent()

class LiftCallingPolicy(history: List<LiftEvent>) {
    fun evaluate(event: LiftEvent): List<LiftCommand> {
        if (event is LiftCalledToGoUp) {
            return listOf(OpenDoorsCommand)
        }
        return emptyList();
    }
}

data object OpenDoorsCommand : LiftCommand()

data class LiftCalledToGoUp(val floor: Floor) : LiftEvent()

data class LiftArrivedAtFloor(val floor: Floor) : LiftEvent()

sealed class LiftCommand

class Floor

sealed class LiftEvent
