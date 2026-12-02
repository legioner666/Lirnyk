package app.lirnyk.feature.player

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import app.lirnyk.core.media.ExternalMediaKeys
import app.lirnyk.core.media.PlayerConnection
import app.lirnyk.core.model.RemoteButton
import app.lirnyk.core.ui.BaseActivity
import app.lirnyk.core.ui.R as UiR

/**
 * "Інший плеєр": previous, play/pause and next for whatever player Android routes media keys to (the one playing or
 * played last), sent through AudioManager.dispatchMediaKeyEvent like the steering wheel. No permission, no track names:
 * Lirnyk cannot see other players' sessions without notification access, and it does not ask for it (Play Protect P0).
 */
class RemoteActivity : BaseActivity() {
    private lateinit var connection: PlayerConnection
    private lateinit var note: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.remote)
        findViewById<TextView>(UiR.id.lk_header_title).setText(UiR.string.remote_title)
        bindBack()
        note = findViewById(R.id.remote_note)
        findViewById<View>(R.id.remote_prev).setOnClickListener { send(RemoteButton.PREVIOUS) }
        findViewById<View>(R.id.remote_play_pause).setOnClickListener { send(RemoteButton.PLAY_PAUSE) }
        findViewById<View>(R.id.remote_next).setOnClickListener { send(RemoteButton.NEXT) }
    }

    override fun onStart() {
        super.onStart()
        // While Lirnyk itself plays, Android gives media keys to Lirnyk: say so instead of pretending to control another app.
        connection = PlayerConnection(applicationContext, uiScope)
        connection.connect()
        connection.state.collectWhileVisible { s ->
            note.visibility = if (s.connected && s.playWhenReady) View.VISIBLE else View.GONE
            note.setText(UiR.string.remote_lirnyk_playing)
        }
    }

    override fun onStop() {
        connection.release()
        super.onStop()
    }

    private fun send(button: RemoteButton) {
        if (!ExternalMediaKeys.send(this, button)) Toast.makeText(this, UiR.string.remote_failed, Toast.LENGTH_SHORT).show()
    }
}
