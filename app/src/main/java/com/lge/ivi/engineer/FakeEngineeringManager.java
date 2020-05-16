package com.lge.ivi.engineer;

import android.os.IBinder;
import android.os.RemoteException;

public class FakeEngineeringManager implements IEngineerManager {
    @Override
    public void changeHvacDisp() throws RemoteException {

    }

    @Override
    public void dataFactoryReset() {

    }

    @Override
    public String getADBConnectType() throws RemoteException {
        return null;
    }

    @Override
    public boolean getANRCrashDialog() {
        return false;
    }

    @Override
    public int getAutoToolOnOff() throws RemoteException {
        return 0;
    }

    @Override
    public String getBTActiveProfInfo() {
        return null;
    }

    @Override
    public boolean getBTMode(int i) throws RemoteException {
        return false;
    }

    @Override
    public String[] getBTModuleInfo() {
        return new String[0];
    }

    @Override
    public String[] getBTSystemInfo() throws RemoteException {
        return new String[0];
    }

    @Override
    public int[] getBadCount() {
        return new int[0];
    }

    @Override
    public int getDevConnectivity(String str) throws RemoteException {
        return 0;
    }

    @Override
    public String getMKBDMONVersion() {
        return null;
    }

    @Override
    public boolean getPowerSleepMode() throws RemoteException {
        return false;
    }

    @Override
    public boolean getRoboOnOff() {
        return false;
    }

    @Override
    public int getUpgradeCheckCarType() throws RemoteException {
        return 0;
    }

    @Override
    public void readRawRssi() throws RemoteException {

    }

    @Override
    public void registerEngineerBTListener(IEngineerBTListener iEngineerBTListener) {

    }

    @Override
    public void registerEngineerListener(IEngineerListener iEngineerListener) {

    }

    @Override
    public void requestExternalAMPVersion() {

    }

    @Override
    public void sendMicomMsg(int i, byte[] bArr) throws RemoteException {

    }

    @Override
    public boolean setADBConnectType(String str) {
        return false;
    }

    @Override
    public void setANRCrashDialog(boolean z) throws RemoteException {

    }

    @Override
    public void setAutoToolOnOff(int i) {

    }

    @Override
    public void setBTMode(int i, boolean z) throws RemoteException {

    }

    @Override
    public void setDevConnectivity(String str, int i) {

    }

    @Override
    public void setMediaScannerCheckMode(String str) throws RemoteException {

    }

    @Override
    public void setResourcePath(String str) {

    }

    @Override
    public void setRoboOnOff(boolean z) throws RemoteException {

    }

    @Override
    public void setUpgradeCheckCarType(int i) {

    }

    @Override
    public void startDramTest() throws RemoteException {

    }

    @Override
    public void stopRawRssi() throws RemoteException {

    }

    @Override
    public void unregisterEngineerBTListener() {

    }

    @Override
    public void unregisterEngineerListener() {

    }

    @Override
    public IBinder asBinder() {
        return null;
    }
}
