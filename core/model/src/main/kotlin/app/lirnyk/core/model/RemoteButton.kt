package app.lirnyk.core.model

/**
 * Buttons of the "other player" remote. They are sent as ordinary media keys, exactly like the steering wheel, so Android
 * routes them to the player that is playing or played last. No permission is needed, and no track name is visible.
 */
enum class RemoteButton(val keyCode: Int) {
    PREVIOUS(88),     // KEYCODE_MEDIA_PREVIOUS
    PLAY_PAUSE(85),   // KEYCODE_MEDIA_PLAY_PAUSE
    NEXT(87),         // KEYCODE_MEDIA_NEXT
}
