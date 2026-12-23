package com.dimadesu.lifestreamer.overlay

import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log

object ChatOverlayHelper {
    private const val TAG = "ChatOverlayHelper"
    const val OVERLAY_PACKAGE = "com.kongjjj.overlay"
    const val OVERLAY_SERVICE = "com.kongjjj.overlay.FloatingViewService"

    const val ACTION_SHOW = "com.kongjjj.overlay.ACTION_SHOW"
    const val ACTION_HIDE = "com.kongjjj.overlay.ACTION_HIDE"
    const val ACTION_TOGGLE = "com.kongjjj.overlay.ACTION_TOGGLE"

    /**
     * Toggles the FloatingViewService in com.kongjjj.overlay.
     * Opens the floating chat overlay if not active, or hides it if active.
     */
    fun toggleChatOverlay(context: Context) {
        try {
            val intent = Intent(ACTION_TOGGLE).apply {
                setClassName(OVERLAY_PACKAGE, OVERLAY_SERVICE)
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to toggle FloatingViewService", e)
        }
    }

    /**
     * Stops the FloatingViewService completely when LifeStreamer exits.
     */
    fun stopChatOverlay(context: Context) {
        try {
            val intent = Intent().apply {
                setClassName(OVERLAY_PACKAGE, OVERLAY_SERVICE)
            }
            context.stopService(intent)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to stop FloatingViewService", e)
        }
    }
}
