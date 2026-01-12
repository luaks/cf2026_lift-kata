import org.junit.jupiter.api.Test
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

    @Test
    fun `Moves to floor when called`() {
        val aFloor = Floor()
        val anotherFloor = Floor()
        val policy = LiftCallingPolicy(listOf(LiftArrivedAtFloor(aFloor)))
        assertEquals(
            listOf(GoToFloorCommand(anotherFloor)),
            policy.evaluate(LiftCalledToGoUp(anotherFloor))
        )
    }

    @Test
    fun `when a lift arrives at the floor the door opens`() {
        val aFloor = Floor()
        val policy = ArrivedAtFloorPolicy()
        assertEquals(
            listOf(OpenDoorsCommand),
            policy.evaluate(LiftArrivedAtFloor(aFloor))
        )
    }

    @Test
    fun `ArrivedAtFloorPolicy does nothing when given the ding event`() {
        val aFloor = Floor()
        val policy = ArrivedAtFloorPolicy()
        assertEquals(emptyList(), policy.evaluate(Dinged()))
    }

    @Test
    fun `doors are closed when floor was requested`() {
        val floor = Floor()
        val policy = FloorRequestedPolicy()
        assertEquals(listOf(CloseDoorCommand), policy.evaluate(FloorRequestedEvent(floor)))
    }

    @Test
    fun `Floor requested policy ding test`() {
        val policy = FloorRequestedPolicy()
        assertEquals(emptyList(), policy.evaluate(Dinged()))
    }

    @Test
    fun `if the doors close, go to the floor`() {
        val floor = Floor()
        val policy = FloorRequestedPolicy(listOf(FloorRequestedEvent(floor)))
        assertEquals(listOf(GoToFloorCommand(floor)), policy.evaluate(DoorsClosedEvent))
    }
}

data object CloseDoorCommand : LiftCommand()

data object DoorsClosedEvent : LiftEvent()

class FloorRequestedPolicy(val history: List<LiftEvent> = emptyList()) {
    private val requestedFloor: Floor?
        get() = history.lastOrNull { it is FloorRequestedEvent }?.let { (it as FloorRequestedEvent).floor }

    fun evaluate(event: LiftEvent): List<LiftCommand> {
        if (event is DoorsClosedEvent && requestedFloor != null) {
            return listOf(GoToFloorCommand(requestedFloor!!))
        }
        if (event is FloorRequestedEvent) {
            return listOf(CloseDoorCommand)
        }
        return emptyList()
    }

}

class FloorRequestedEvent(val floor: Floor) : LiftEvent()

class ArrivedAtFloorPolicy {
    fun evaluate(event: LiftEvent): List<LiftCommand> {
        if (event is LiftArrivedAtFloor) {
            return listOf(OpenDoorsCommand)
        }
        return emptyList()
    }

}

data class GoToFloorCommand(val floor: Floor) : LiftCommand()

class Dinged : LiftEvent()

class LiftCallingPolicy(val history: List<LiftEvent>) {
    fun evaluate(event: LiftEvent): List<LiftCommand> {
        if (event is LiftCalledToGoUp && currentFloor != event.floor) {
            return listOf(GoToFloorCommand(event.floor))
        }
        if (event is LiftCalledToGoUp) {
            return listOf(OpenDoorsCommand)
        }
        return emptyList();
    }

    private val currentFloor: Floor?
        get() = (history.lastOrNull() as? LiftArrivedAtFloor)?.floor
}

data object OpenDoorsCommand : LiftCommand()

data class LiftCalledToGoUp(val floor: Floor) : LiftEvent()

data class LiftArrivedAtFloor(val floor: Floor) : LiftEvent()

sealed class LiftCommand

class Floor

sealed class LiftEvent
