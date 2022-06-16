package com.javan.ramzi.tile

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import com.javan.ramzi.core.notifications.SmsServiceManager
import com.javan.ramzi.services.SmsService
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class SmsQsTile : TileService() {
    @Inject lateinit var smsServiceManager: SmsServiceManager

    override fun onStartListening() {
        super.onStartListening()
        updateTile()
    }

    override fun onClick() {
        super.onClick()
        val active = qsTile?.state == Tile.STATE_ACTIVE
        if (active) smsServiceManager.stopService() else smsServiceManager.startService()
        qsTile?.state = if (active) Tile.STATE_INACTIVE else Tile.STATE_ACTIVE
        qsTile?.updateTile()
    }

    private fun updateTile() {
        qsTile?.state = if (SmsService.isRunning) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        qsTile?.label = "رمزیاب"
        qsTile?.updateTile()
    }
}
