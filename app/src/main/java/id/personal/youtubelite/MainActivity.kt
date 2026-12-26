package id.personal.youtubelite

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import androidx.media3.ui.PlayerView
import androidx.core.content.ContextCompat
import com.google.common.util.concurrent.ListenableFuture

@UnstableApi
class MainActivity : Activity() {

private lateinit var controllerFuture: ListenableFuture<MediaController>
private var player: MediaController? = null
private lateinit var playerView: PlayerView
private lateinit var status: TextView

companion object {
    private const val PICK_MEDIA = 100
}

override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    val root = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(16, 16, 16, 16)
        setBackgroundColor(0xFF151515.toInt())
    }

    val title = TextView(this).apply {
        text = "▶ YT PERSONAL 2.0"
        textSize = 23f
        setTextColor(-1)
        gravity = Gravity.CENTER
    }

    status = TextView(this).apply {
        text = "Pemutar media pribadi"
        setTextColor(-1)
        gravity = Gravity.CENTER
    }

    playerView = PlayerView(this).apply {
        layoutParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 230
        )
    }

    val choose = Button(this).apply {
        text = "PILIH MP3 / MP4 DARI HP"
        setOnClickListener {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "*/*"
                putExtra(
                    Intent.EXTRA_MIME_TYPES,
                    arrayOf("audio/*", "video/*")
                )
            }
            startActivityForResult(intent, PICK_MEDIA)
        }
    }

    val play = Button(this).apply {
        text = "PLAY / PAUSE"
        setOnClickListener {
            player?.let {
                if (it.isPlaying) it.pause() else it.play()
            }
        }
    }

    root.addView(title)
    root.addView(status)
    root.addView(playerView)
    root.addView(choose)
    root.addView(play)

    setContentView(root)

    val token = SessionToken(
        this,
        android.content.ComponentName(
            this,
            MediaPlaybackService::class.java
        )
    )

    controllerFuture =
        MediaController.Builder(this, token).buildAsync()

    controllerFuture.addListener({
        player = controllerFuture.get()
        playerView.player = player
    }, ContextCompat.getMainExecutor(this))
}

@Deprecated("Deprecated in Android")
override fun onActivityResult(
    requestCode: Int,
    resultCode: Int,
    data: Intent?
) {
    super.onActivityResult(requestCode, resultCode, data)

    if (requestCode == PICK_MEDIA && resultCode == RESULT_OK) {
        val uri: Uri = data?.data ?: return

        contentResolver.takePersistableUriPermission(
            uri,
            Intent.FLAG_GRANT_READ_URI_PERMISSION
        )

        player?.let {
            it.setMediaItem(MediaItem.fromUri(uri))
            it.prepare()
            it.play()
            status.text = "Sedang memutar media"
        }
    }
}

override fun onDestroy() {
    playerView.player = null
    MediaController.releaseFuture(controllerFuture)
    super.onDestroy()
}

}
