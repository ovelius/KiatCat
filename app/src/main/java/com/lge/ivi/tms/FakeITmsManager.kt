package com.lge.ivi.tms

import android.os.IBinder
import android.os.IInterface
import android.os.Parcel
import com.lge.ivi.IVIMessage
import java.io.FileDescriptor

class FakeITmsManager : ITmsManager {
    override fun getMofCategoryValue(str: String?, str2: String?): String {
        TODO("Not yet implemented")
    }

    override fun getCarType(): String {
        TODO("Not yet implemented")
    }

    override fun getProvisionCategoryValue(str: String?, str2: String?): String {
        TODO("Not yet implemented")
    }

    override fun getTmuEventHSCanDataDATC1(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getGwEvP08(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun unRegisterTelematicsServiceListener(iTelematicsInfoListener: ITelematicsInfoListener?) {
        TODO("Not yet implemented")
    }

    override fun getTmuEventHSCanDataBMS22(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getTmuEventHSCanDataDatcHuPe02(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getTmuEventCCanDataTpms11(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getCfHcuHevRdy2Vcrm(): Int {
        TODO("Not yet implemented")
    }

    override fun getIGNAfter85s(): Int {
        TODO("Not yet implemented")
    }

    override fun getLocReport(): String {
        TODO("Not yet implemented")
    }

    override fun getTmuEventCCanDataHCU13(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getCanCluPe00(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getSetupDataCall(): Boolean {
        TODO("Not yet implemented")
    }

    override fun getCarIf(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getModemConnected(): Boolean {
        TODO("Not yet implemented")
    }

    override fun syncEVStatus() {
        TODO("Not yet implemented")
    }

    override fun getCanCluP00(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getGwEvP07(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getGpsHead(): Int {
        TODO("Not yet implemented")
    }

    override fun getTmuEventBCanDataBCMmsg17(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getTmuEventRemoteServiceTeleHeat_Str(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun registerTelematicsServiceListener(
        iArr: IntArray?,
        iTelematicsInfoListener: ITelematicsInfoListener?
    ) {
        TODO("Not yet implemented")
    }

    override fun getGwEvP03(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getPowerState(): Boolean {
        TODO("Not yet implemented")
    }

    override fun getCfCluSpeedUnit(): Int {
        TODO("Not yet implemented")
    }

    override fun getTmuEventHSCanDataBMS23(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getGwDatcP5(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getServiceCategoryValue(str: String?, str2: String?): Int {
        TODO("Not yet implemented")
    }

    override fun getTmuEventPCanDataCgwTpms11(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun syncMessageDATC() {
        TODO("Not yet implemented")
    }

    override fun getTmuEventCCanDataDATC1(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getTmuEventHSCanDataEVCP5(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getAskCarIf(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getDatcP2(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getGpsLon(): Double {
        TODO("Not yet implemented")
    }

    override fun getGpsType(): Int {
        TODO("Not yet implemented")
    }

    override fun getCanCluPe01(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getCfCluOdometer(): Int {
        TODO("Not yet implemented")
    }

    override fun getGwEvP04(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getTmuEventRemoteServiceTeleHeat_Def(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun syncVehicleStatus() {
        TODO("Not yet implemented")
    }

    override fun syncMessageRemoteService() {
        TODO("Not yet implemented")
    }

    override fun getTmuEventPCanDataCGWCP5(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getCfCluDisplaySpeed(): Int {
        TODO("Not yet implemented")
    }

    override fun getDisplayState(): Boolean {
        TODO("Not yet implemented")
    }

    override fun getTmuEventHSCanDataBMS24(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getTmuEventPCanDataCLU13(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getVehicleStatus(): String {
        TODO("Not yet implemented")
    }

    var canMessages = ArrayList<IVIMessage?>()

    override fun sendCANMessage(iVIMessage: IVIMessage?) {
        canMessages.add(iVIMessage)
    }

    override fun syncMessageCGWCP5() {
        TODO("Not yet implemented")
    }

    override fun getMoving(): Int {
        TODO("Not yet implemented")
    }

    override fun getGpsLat(): Double {
        TODO("Not yet implemented")
    }

    override fun getBootStatus(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getTmuEventCCanDataBMS9(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getTmuEventHSCanDataVCU1(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getCanCluPe02(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getGwEvP05(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getTmuEventCCanDataBMS5(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getCfCluVanz(): Int {
        TODO("Not yet implemented")
    }

    override fun getTmuEventPCanDataDATC13(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun asBinder(): IBinder {
       return object : IBinder {
           override fun getInterfaceDescriptor(): String? {
               TODO("Not yet implemented")
           }

           override fun isBinderAlive(): Boolean {
               TODO("Not yet implemented")
           }

           override fun linkToDeath(recipient: IBinder.DeathRecipient, flags: Int) {

           }

           override fun queryLocalInterface(descriptor: String): IInterface? {
               TODO("Not yet implemented")
           }

           override fun transact(code: Int, data: Parcel, reply: Parcel?, flags: Int): Boolean {
               TODO("Not yet implemented")
           }

           override fun dumpAsync(fd: FileDescriptor, args: Array<String>?) {
               TODO("Not yet implemented")
           }

           override fun dump(fd: FileDescriptor, args: Array<String>?) {
               TODO("Not yet implemented")
           }

           override fun unlinkToDeath(recipient: IBinder.DeathRecipient, flags: Int): Boolean {
               TODO("Not yet implemented")
           }

           override fun pingBinder(): Boolean {
               TODO("Not yet implemented")
           }
       };
    }

    override fun getCfHcuRdy(): Int {
        TODO("Not yet implemented")
    }

    override fun getServiceActivation(): Int {
        TODO("Not yet implemented")
    }

    override fun getTmuEventCCanDataHEV_CP5(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun syncMessageTPMS11() {
        TODO("Not yet implemented")
    }

    override fun getIGN(): Int {
        TODO("Not yet implemented")
    }

    override fun setVICancelPOPUP() {
        TODO("Not yet implemented")
    }

    override fun getACC(): Int {
        TODO("Not yet implemented")
    }

    override fun getKeyInfo(): Boolean {
        TODO("Not yet implemented")
    }

    override fun getTmuEventHSCanDataDatcHuPe01(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getEtcStatusChangeEvent(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getURobotConnect(): Boolean {
        TODO("Not yet implemented")
    }

    override fun getTmuEventCCanDataDATC3(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getDatcPe06(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getEVStatus(): String {
        TODO("Not yet implemented")
    }

    override fun getStationary(): Int {
        TODO("Not yet implemented")
    }

    override fun getGwEvP10(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getCanCluPe03(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getGwEvP06(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getTmuEventPCanDataDATC12(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getGwPhevP01(): IVIMessage {
        TODO("Not yet implemented")
    }

    override fun getTmuEventCCanDataHCU1(): IVIMessage {
        TODO("Not yet implemented")
    }
}