package com.lge.ivi.engineer;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.IVIMessageManager;
import com.lge.ivi.eIVIMessage;
import com.lge.ivi.engineer.IEngineerManager.Stub;
import com.lge.ivi.message.AudioChVolumeCtrl;
import com.lge.ivi.message.AudioMainChChange;
import com.lge.ivi.message.DiagnosticInfoRequest;
import com.lge.ivi.message.DspTestModeSelect;
import com.lge.ivi.message.EngWatchdogSet;
import com.lge.ivi.message.EtcFactorySetting;
import com.lge.ivi.message.MassProductionTestOnRequest;
import com.lge.ivi.message.RadioAntennaSet;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map.Entry;

public class EngineerManager {

    /* renamed from: AA */
    public static final String f393AA = "Android_Auto";
    public static final String ACTION_EXT_RES = "com.lge.ivi.engineer.ExtFileCopy";
    public static final String ACTION_GPS_LOG_RESET = "com.lge.ivi.action.gps_log_reset";
    public static final String CARPLAY = "CarPlay";
    public static final String RES_DATA_PATH = "/data/resource/";
    public static final String RES_USB_PATH = "/storage/usb0/res_eng_folder/";
    public static final String SERVICE_NAME = "com.lge.ivi.engineer.EngineerManager";
    public static final String TABLE = "Engineer";
    public static final String TABLE_DRAM_TEST = "dram_test";

    /* renamed from: c */
    private static EngineerManager f394c = null;

    /* renamed from: a */
    private IEngineerManager f395a;
    /* access modifiers changed from: private */

    /* renamed from: b */
    public BluetoothAdapter f396b;

    /* renamed from: d */
    private HashMap<IEngineerListener, Integer> f397d;

    /* renamed from: e */
    private HashMap<IEngineerBTListener, Integer> f398e;
    /* access modifiers changed from: private */

    /* renamed from: f */
    public Handler f399f;

    /* renamed from: g */
    private IVIMessageManager f400g;

    /* renamed from: i */
    private LocationManager f402i;

    /* renamed from: l */
    public Context f405l;

    /* renamed from: m */
    private Thread f406m;
    /* access modifiers changed from: private */

    /* renamed from: n */
    public Runnable f407n;

    private EngineerManager(Context context) {
        this.f395a = null;
        this.f396b = null;
        this.f397d = null;
        this.f398e = null;
        this.f407n = new C0117a(this);
        this.f399f = new Handler();
        this.f397d = new HashMap();
        this.f398e = new HashMap();
        this.f396b = BluetoothAdapter.getDefaultAdapter();
        this.f400g = IVIMessageManager.getInstance(context);
        this.f402i = (LocationManager) context.getSystemService(Context.LOCATION_SERVICE);
        this.f405l = context;
    }

    /* access modifiers changed from: private */
    /* renamed from: a */
    public void m197a() {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "setResourcePath null");
            return;
        }
        b.setResourcePath(RES_DATA_PATH);
    }

    /* access modifiers changed from: private */
    /* renamed from: a */
    public void m200a(IEngineerManager iEngineerManager) {
        if (iEngineerManager == null) {
            Log.e("EngineerManager", "reRegisterListener() : Service is null");
            return;
        }
        synchronized (this.f397d) {
            for (Entry key : this.f397d.entrySet()) {
                IEngineerListener iEngineerListener = (IEngineerListener) key.getKey();
                Log.i("EngineerManager", "IEngineerListener register : " + iEngineerListener);
                iEngineerManager.registerEngineerListener(iEngineerListener);
            }
        }
        synchronized (this.f398e) {
            for (Entry key2 : this.f398e.entrySet()) {
                IEngineerBTListener iEngineerBTListener = (IEngineerBTListener) key2.getKey();
                Log.i("EngineerManager", "IEngineerBTListener register : " + iEngineerBTListener);
                iEngineerManager.registerEngineerBTListener(iEngineerBTListener);
            }
        }
    }

    /* renamed from: a */
    private boolean m201a(String str) {
        if (str == null) {
            Log.e("EngineerManager", "vaildDevice null pointer Error");
            return false;
        } else if (CARPLAY.equals(str) || f393AA.equals(str)) {
            return true;
        } else {
            Log.e("EngineerManager", "vaildDevice not handle device -> " + str);
            return false;
        }
    }

    @SuppressLint("PrivateApi")
    private IBinder reflectBinder() {
        Method method = null;
        try {
            method = Class.forName("android.os.ServiceManager").getMethod("getService", String.class);
            IBinder binder = (IBinder) method.invoke(null, SERVICE_NAME);
            if(binder != null) {
                return binder;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


    /* access modifiers changed from: private */
    /* renamed from: b */
    public synchronized IEngineerManager m202b() {
        IEngineerManager iEngineerManager = null;
        synchronized (this) {
            if (this.f395a == null) {
                this.f395a = Stub.asInterface(reflectBinder() );
                if (this.f395a == null) {
                    Log.e("EngineerManager", "getServiceInterface, failed to obtain the IEngineerManager.");
                } else {
                    try {
                        this.f395a.asBinder().linkToDeath(new C0118b(this, this.f395a), 0);
                    } catch (RemoteException e) {
                        Log.e("EngineerManager", "getServiceInterface, failed to link to death.");
                        m205c();
                    }
                }
            }
            iEngineerManager = this.f395a;
        }
        return iEngineerManager;
    }

    /* access modifiers changed from: private */
    /* renamed from: c */
    public void m205c() {
        synchronized (this) {
            this.f395a = null;
            Log.e("EngineerManager", "clearService, try re-initializing after 500 ms.");
            this.f399f.postDelayed(this.f407n, 500);
        }
    }

    public static EngineerManager getInstance(Context context) {
        if (f394c == null) {
            f394c = new EngineerManager(context);
        }
        return f394c;
    }

    public void MpAutoTestSleepMode() {
        Log.d("EngineerManager", "MpAutoTestSleepMode");
        MassProductionTestOnRequest massProductionTestOnRequest = new MassProductionTestOnRequest();
        massProductionTestOnRequest.setOn(1);
        massProductionTestOnRequest.setSave(0);
        this.f400g.send((IVIMessage) massProductionTestOnRequest);
    }

    public void clearEngineerBTListener() throws RemoteException {
        IEngineerManager b = m202b();
        synchronized (this.f398e) {
            if (this.f398e.size() > 0) {
                this.f398e.clear();
            }
        }
        if (b == null) {
            Log.e("EngineerManager", "clearEngineerBTListener null");
            return;
        }
        Log.i("EngineerManager", "clearEngineerBTListener");
        b.unregisterEngineerBTListener();
    }

    public void clearEngineerListener() {
        IEngineerManager b = m202b();
        synchronized (this.f397d) {
            if (this.f397d.size() > 0) {
                this.f397d.clear();
            }
        }
        if (b == null) {
            Log.e("EngineerManager", "clearEngineerListener null");
            return;
        }
        Log.i("EngineerManager", "clearEngineerListener");
        b.unregisterEngineerListener();
    }



    @SuppressLint("PrivateApi")
    private void reflectServiceCommand(String cmd) {
        Method method = null;
        try {
            method = Class.forName("android.os.SystemService").getMethod("start", String.class);
            IBinder binder = (IBinder) method.invoke(null, cmd);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void disableChargerInfo() {
        reflectServiceCommand("dis_charger");
    }

    public void disableTouchTest() {
        reflectServiceCommand("dis_touchtest");
    }

    public void enableChargerInfo() {
        reflectServiceCommand("able_charger");
    }

    public void enableTouchTest() {
        reflectServiceCommand("able_touchtest");
    }

    public String getADBConnectType() throws RemoteException {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "getADBConnectType null");
        } else {
            Log.d("EngineerManager", "getADBConnectType");
            return b.getADBConnectType();
        }
        return null;
    }

    public boolean getANRCrashDialog() {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "getANRCrashDialog null");
        } else {
            return b.getANRCrashDialog();
        }
        return false;
    }

    public int getAutoToolOnOff() throws RemoteException {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "getAutoToolOnOff null");
        } else {
            return b.getAutoToolOnOff();
        }
        return 0;
    }

    public String getBTActiveProfInfo() {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "getBTActiveProfInfo null");
        } else {
            Log.d("EngineerManager", "getBTActiveProfInfo");
            return b.getBTActiveProfInfo();
        }
        return null;
    }

    public String[] getBTModuleInfo() {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "getBTModuleInfo null");
        } else {
            Log.d("EngineerManager", "getBTModuleInfo");
            return b.getBTModuleInfo();
        }
        return null;
    }

    public String[] getBTSystemInfo() throws RemoteException {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "getBTSystemInfo null");
        } else {
            Log.d("EngineerManager", "getBTSystemInfo");
            return b.getBTSystemInfo();
        }
        return null;
    }

    public int[] getBadCount() {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "getBadCount null");
        } else {
            Log.d("EngineerManager", "getBadCount");
            return b.getBadCount();
        }
        return null;
    }

    public boolean getDUTMode() throws RemoteException {
        boolean z = false;
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "getDUTMode null");
            return z;
        }
        Log.d("EngineerManager", "getDUTMode");
        return b.getBTMode(1);
    }

    public int getDevConnectivity(String str) throws RemoteException {
        int i = -1;
        if (!m201a(str)) {
            return i;
        }
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "getDevConnectivity null");
            return i;
        }
        return b.getDevConnectivity(str);
    }

    public boolean getLegacyPairingMode() throws RemoteException {
        boolean z = false;
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "getLegacyPairingMode null");
            return z;
        }
        Log.d("EngineerManager", "getLegacyPairingMode");
        return b.getBTMode(2);
    }

    public String getMKBDMONVersion() {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "getMKBDMONVersion null");
        } else {
            return b.getMKBDMONVersion();
        }
        return null;
    }

    public boolean getPowerSleepMode() throws RemoteException {
        boolean z = false;
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "getPowerSleepMode null");
            return z;
        }
        Log.d("EngineerManager", "getPowerSleepMode");
        return b.getPowerSleepMode();
    }

    public boolean getRoboOnOff() {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "getRoboOnOff null");
        } else {
            return b.getRoboOnOff();
        }
        return false;
    }

    public boolean getSSPDebugMode() throws RemoteException {
        boolean z = false;
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "getSSPDebugMode null");
            return z;
        }
        Log.d("EngineerManager", "getSSPDebugMode");
        return b.getBTMode(3);
    }

    public int getUpgradeCheckCarType() throws RemoteException {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "getUpgradeCheckCarType null");
        } else {
            return b.getUpgradeCheckCarType();
        }
        return -1;
    }

    public void performedBTOff() throws RemoteException {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "performedBTOff null");
            return;
        }
        Log.d("EngineerManager", "performedBTOff");
        b.setBTMode(4, false);
    }

    public void removeNaviLog() {
        if (this.f405l != null) {
            this.f405l.sendBroadcast(new Intent(ACTION_GPS_LOG_RESET));
        }
    }

    public void requestAMInfo(boolean z) {
        Log.d("EngineerManager", "requestAMInfo : " + z);
        DiagnosticInfoRequest diagnosticInfoRequest = new DiagnosticInfoRequest();
        diagnosticInfoRequest.setMode(0);
        if (z) {
            diagnosticInfoRequest.setEnalbe(1);
        } else {
            diagnosticInfoRequest.setEnalbe(0);
        }
        this.f400g.send((IVIMessage) diagnosticInfoRequest);
    }

    public void requestBTRssi() throws RemoteException {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "requestBTRssi null");
            return;
        }
        Log.d("EngineerManager", "requestBTRssi");
        b.readRawRssi();
    }

    public void requestBeepFreqInfo() throws RemoteException {
        Log.d("EngineerManager", "requestBeepFreqInfo");
        sendMicomMsg(563, null);
    }

    public void requestBeepVolInfo() throws RemoteException {
        Log.d("EngineerManager", "requestBeepVolInfo");
        sendMicomMsg(538, null);
    }

    public void requestCanDbVersion() throws RemoteException {
        Log.d("EngineerManager", "requestCanDbVersion");
        sendMicomMsg(564, null);
    }

    public void requestDSPVersion() throws RemoteException {
        Log.d("EngineerManager", "requestDSPVersion");
        sendMicomMsg(536, null);
    }

    public void requestDramTest() throws RemoteException {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "requestDramTest null");
            return;
        }
        Log.d("EngineerManager", "requestDramTest");
        b.startDramTest();
    }

    public void requestExternalAMPVersion() {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "requestExternalAMPVersion null");
            return;
        }
        b.requestExternalAMPVersion();
    }

    public void requestFMInfo(boolean z) {
        Log.d("EngineerManager", "requestFMInfo : " + z);
        DiagnosticInfoRequest diagnosticInfoRequest = new DiagnosticInfoRequest();
        diagnosticInfoRequest.setMode(1);
        if (z) {
            diagnosticInfoRequest.setEnalbe(1);
        } else {
            diagnosticInfoRequest.setEnalbe(0);
        }
        this.f400g.send((IVIMessage) diagnosticInfoRequest);
    }

    public void requestFactorySetting() {
        Log.d("EngineerManager", "requestFactorySetting");
        this.f400g.send((IVIMessage) new EtcFactorySetting());
    }

    public void requestGainInfo() throws RemoteException {
        Log.d("EngineerManager", "requestFactorySetting");
        sendMicomMsg(562, null);
    }

    public void requestMKBDMONVerInfo() throws RemoteException {
        Log.d("EngineerManager", "requestMKBDMONVerInfo");
        sendMicomMsg(1024, null);
    }

    public void requestNaviLogSize() {
        reflectServiceCommand("check_dir_size");
    }

    public void requestNoiseGeneration() {
        Log.d("EngineerManager", "requestNoiseGeneration");
        AudioMainChChange audioMainChChange = new AudioMainChChange();
        audioMainChChange.setSource(33);
        audioMainChChange.setBandOrType(0);
        this.f400g.send((IVIMessage) audioMainChChange);
    }

    public void requestWatchdogInfo() throws RemoteException {
        Log.d("EngineerManager", "requestWatchdogInfo");
        sendMicomMsg(551, null);
    }

    public void runDensitySet() {
        reflectServiceCommand("density_set");
    }

    public void runEthernetIpSet() {
        reflectServiceCommand("ethernet_set");
    }

    public void sendMicomMsg(int i, byte[] bArr) throws RemoteException {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "sendMicomMsg null");
            return;
        }
        Log.d("EngineerManager", "sendMicomMsg id : " + Integer.toHexString(i));
        b.sendMicomMsg(i, bArr);
    }

    public boolean setADBConnectType(String str) {
        IEngineerManager b = m202b();
        if (b == null) {
            Log.e("EngineerManager", "setADBConnectType null");
        } else {
            Log.d("EngineerManager", "setADBConnectType : " + str);
            return b.setADBConnectType(str);
        }
        return false;
    }

    public void setBeepFreqInfo(int i) throws RemoteException {
        Log.d("EngineerManager", "setBeepFreqInfo value : " + i);
        sendMicomMsg(eIVIMessage.SOUND_SOURCE_CTRL.getID(), new byte[]{(byte) ((i >> 8) & 255), (byte) (i & 255)});
    }

    public void setBeepVolInfo(int i) {
        Log.d("EngineerManager", "setBeepVolInfo" + i);
        AudioChVolumeCtrl audioChVolumeCtrl = new AudioChVolumeCtrl();
        audioChVolumeCtrl.setChannel(7);
        audioChVolumeCtrl.setStep(i);
        this.f400g.send((IVIMessage) audioChVolumeCtrl);
    }

    public void setDSPTestMode(int i) {
        Log.d("EngineerManager", "setDSPTestMode : " + i);
        if (i < 0 || i > 1) {
            Log.e("EngineerManager", "DSPTestMode setting value not within the range.");
            return;
        }
        DspTestModeSelect dspTestModeSelect = new DspTestModeSelect();
        dspTestModeSelect.mode = i;
        this.f400g.send((IVIMessage) dspTestModeSelect);
    }


    public void setDevConnectivity(String str, int i) {
        if (m201a(str)) {
            if (i < 0 || i > 1) {
                Log.e("EngineerManager", "setDevConnectivity invaild setting value");
                return;
            }
            IEngineerManager b = m202b();
            if (b == null) {
                Log.e("EngineerManager", "setDevConnectivity null");
                return;
            }
            b.setDevConnectivity(str, i);

        }
    }


    public void setEngineerBTListener(IEngineerBTListener iEngineerBTListener) {
        IEngineerManager b = m202b();
        synchronized (this.f398e) {
            if (this.f398e.containsKey(iEngineerBTListener)) {
                Log.d("EngineerManager", "IEngineerBTListener, already registered listener=" + iEngineerBTListener);
            } else {
                this.f398e.put(iEngineerBTListener, Integer.valueOf(1));
            }
        }
        if (b == null) {
            Log.e("EngineerManager", "setEngineerBTListener null");
            return;
        }
        Log.i("EngineerManager", "setEngineerBTListener");
        b.registerEngineerBTListener(iEngineerBTListener);
    }

    public void setEngineerListener(IEngineerListener iEngineerListener) {
        IEngineerManager b = m202b();
        synchronized (this.f397d) {
            if (this.f397d.containsKey(iEngineerListener)) {
                Log.d("EngineerManager", "IEngineerListener, already registered listener=" + iEngineerListener);
            } else {
                this.f397d.put(iEngineerListener, Integer.valueOf(1));
            }
        }
        if (b == null) {
            Log.e("EngineerManager", "setEngineerListener null");
            return;
        }
        Log.i("EngineerManager", "setEngineerListener");
        b.registerEngineerListener(iEngineerListener);
    }

    public void setPowerSleepMode(boolean z) {
        Log.d("EngineerManager", "setPowerSleepMode" + z);
        MassProductionTestOnRequest massProductionTestOnRequest = new MassProductionTestOnRequest();
        if (z) {
            massProductionTestOnRequest.setOn(1);
        } else {
            massProductionTestOnRequest.setOn(0);
        }
        massProductionTestOnRequest.setSave(1);
        this.f400g.send((IVIMessage) massProductionTestOnRequest);
    }

    public void setRadioAntenna(int i) {
        if (i == 0 || i == 1 || i == 2) {
            RadioAntennaSet radioAntennaSet = new RadioAntennaSet();
            radioAntennaSet.tuner = i;
            this.f400g.send((IVIMessage) radioAntennaSet);
            return;
        }
        Log.e("EngineerManager", "setRadioAntenna not handle value");
    }

    public void setWatchdogInfo(int i) {
        Log.d("EngineerManager", "setWatchdogInfo : " + i);
        if (i < 0 || i > 1) {
            Log.e("EngineerManager", "setWatchdogInfo setting value not within the range.");
            return;
        }
        EngWatchdogSet engWatchdogSet = new EngWatchdogSet();
        engWatchdogSet.mode = i;
        this.f400g.send((IVIMessage) engWatchdogSet);
    }


}
