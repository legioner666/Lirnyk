package app.lirnyk.core.model

import org.junit.Assert.assertEquals
import org.junit.Test

class RemoteButtonTest {
    /** The remote sends the same keys the steering wheel does, so every player understands them. */
    @Test fun remoteButtonsAreSteeringWheelMediaKeys() {
        assertEquals(SteeringKeys.Action.PREVIOUS, SteeringKeys.actionFor(RemoteButton.PREVIOUS.keyCode))
        assertEquals(SteeringKeys.Action.PLAY_PAUSE, SteeringKeys.actionFor(RemoteButton.PLAY_PAUSE.keyCode))
        assertEquals(SteeringKeys.Action.NEXT, SteeringKeys.actionFor(RemoteButton.NEXT.keyCode))
    }
}
