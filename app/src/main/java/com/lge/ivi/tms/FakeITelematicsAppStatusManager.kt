package com.lge.ivi.tms

import android.os.IBinder

class FakeITelematicsAppStatusManager : ITelematicsAppStatusManager {
    override fun isLeagalMode(): Boolean {
        TODO("Not yet implemented")
    }

    override fun isRouteSearchStatus(): Boolean {
        TODO("Not yet implemented")
    }

    override fun getFrontCamType(): Boolean {
        TODO("Not yet implemented")
    }

    override fun unregisterOnTopChangeListener(iTelematicsStatusChangeListener: ITelematicsStatusChangeListener?) {
        TODO("Not yet implemented")
    }

    override fun setACNFlag(i: Int) {
        TODO("Not yet implemented")
    }

    override fun getRearCamType(): Boolean {
        TODO("Not yet implemented")
    }

    override fun isRearCameraMode(): Boolean {
        TODO("Not yet implemented")
    }

    override fun getACNFlag(): Int {
        TODO("Not yet implemented")
    }

    override fun setSOSFlag(i: Int) {
        TODO("Not yet implemented")
    }

    override fun registerOnTopChangeListener(iTelematicsStatusChangeListener: ITelematicsStatusChangeListener?) {
        TODO("Not yet implemented")
    }

    override fun getSOSFlag(): Int {
        TODO("Not yet implemented")
    }

    override fun getCurrentRemoteStatus(): Int {
        TODO("Not yet implemented")
    }

    override fun getVIStatus() {
        TODO("Not yet implemented")
    }

    override fun setCurrentRemoteStatus(i: Int) {
        TODO("Not yet implemented")
    }

    override fun getTMSCallState(): Int {
        TODO("Not yet implemented")
    }

    override fun asBinder(): IBinder {
        TODO("Not yet implemented")
    }

    override fun getCurrentAppType(): Int {
        TODO("Not yet implemented")
    }

    override fun isVI(): Boolean {
        TODO("Not yet implemented")
    }

    override fun setVIStatus() {
        TODO("Not yet implemented")
    }

    override fun updateAppStatus(i: Int, i2: Int) {
        TODO("Not yet implemented")
    }
}