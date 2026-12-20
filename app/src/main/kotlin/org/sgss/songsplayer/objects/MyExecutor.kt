package org.sgss.songsplayer.objects

import java.util.concurrent.Executors

object MyExecutor {
    val myExecutor = Executors.newSingleThreadExecutor()
}
