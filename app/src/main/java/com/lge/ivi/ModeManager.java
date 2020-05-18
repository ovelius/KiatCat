package com.lge.ivi;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.view.KeyEvent;
import com.lge.ivi.IModeService.Stub;
import com.lge.ivi.app.SystemPopup;

import java.lang.reflect.Method;
import java.util.HashMap;

public class ModeManager extends ManagerBase {
    public static final String ACTION_ANDROID_AUTO_VR_STATE_CHANGED = "com.lge.ivi.action.ANDROID_AUTO_VR_STATE_CHANGED";
    public static final String ACTION_AUTOMATION_TESTING = "com.lge.ivi.action.ACTION_AUTOMATION_TESTING";
    public static final String ACTION_AVAILABLE_DEVICES_CHANGED = "com.lge.ivi.action.ACTION_AVAILABLE_DEVICES_CHANGED";
    public static final String ACTION_BT_CALL_STATE_CHANGED = "com.lge.ivi.action.BT_CALL_STATE_CHANGED";
    public static final String ACTION_BT_PHONE_LAUNCH_TYPE = "com.lge.ivi.action.PHONE_LAUNCH_TYPE";
    public static final String ACTION_CONNTECTED_DEVICES_CHANGED = "com.lge.ivi.action.ACTION_CONNTECTED_DEVICES_CHANGED";
    public static final String ACTION_DAB_INFO_STATE_CHANGED = "com.lge.ivi.action.DAB_INFO_STATE_CHANGED";
    public static final String ACTION_ECALL_STATE_CHANGED = "com.lge.ivi.action.ECALL_STATE_CHANGED";
    public static final String ACTION_MEDIA_CONNECTED = "com.lge.ivi.action.MEDIA_CONNECTED";
    public static final String ACTION_MEDIA_DETECTION_IPOD = "com.lge.ivi.action.MEDIA_DETECTION_IPOD";
    public static final String ACTION_MEDIA_DETECTION_USB = "com.lge.ivi.action.MEDIA_DETECTION_USB";
    public static final String ACTION_MEDIA_MODE_READY_IPOD = "com.lge.ivi.action.MEDIA_MODE_READY_IPOD";
    public static final String ACTION_MEDIA_MODE_READY_USB = "com.lge.ivi.action.MEDIA_MODE_READY_USB";
    public static final String ACTION_MODE_AM = "com.lge.ivi.action.MODE_AM";
    public static final String ACTION_MODE_ANDROID_AUTO_MEDIA = "com.lge.ivi.action.MODE_ANDROID_AUTO_MEDIA";
    public static final String ACTION_MODE_AUX = "com.lge.ivi.action.MODE_AUX";
    public static final String ACTION_MODE_BT_STREAM = "com.lge.ivi.action.MODE_BT_STREAM";
    public static final String ACTION_MODE_CARPLAY_MUSIC = "com.lge.ivi.action.MODE_CARPLAY_MUSIC";
    public static final String ACTION_MODE_CD = "com.lge.ivi.action.MODE_CD";
    public static final String ACTION_MODE_DAB = "com.lge.ivi.action.MODE_DAB";
    public static final String ACTION_MODE_DMB = "com.lge.ivi.action.MODE_DMB";
    public static final String ACTION_MODE_FM1 = "com.lge.ivi.action.MODE_FM1";
    public static final String ACTION_MODE_FM2 = "com.lge.ivi.action.MODE_FM2";
    public static final String ACTION_MODE_IPOD = "com.lge.ivi.action.MODE_IPOD";
    public static final String ACTION_MODE_USB = "com.lge.ivi.action.MODE_USB";
    public static final String ACTION_MUSIC_APPLICATION = "com.lge.ivi.action.ACTION_MUSIC_APPLICATION";
    public static final String ACTION_RDS_STATE_CHANGED = "com.lge.ivi.action.RDS_STATE_CHANGED";
    public static final String EXTRA_ANDROID_AUTO_VR_STATE = "callState";
    public static final String EXTRA_ANDROID_AUTO_VR_STATE_ACTIVATE = "activate";
    public static final String EXTRA_ANDROID_AUTO_VR_STATE_INACTIVATE = "inactivate";
    public static final String EXTRA_APP_DATA = "appData";
    public static final String EXTRA_AVAILABLE_DEVICES = "availableDevices";
    public static final String EXTRA_AV_MODE = "avMode";
    public static final String EXTRA_BT_CALL_STATE = "callState";
    public static final String EXTRA_BT_CALL_STATE_DIALING = "dialing";
    public static final String EXTRA_BT_CALL_STATE_HANDSFREE = "handsfree";
    public static final String EXTRA_BT_CALL_STATE_IDLE = "idle";
    public static final String EXTRA_BT_CALL_STATE_PRIVATE = "private";
    public static final String EXTRA_BT_CALL_STATE_RINGING = "ringing";
    public static final String EXTRA_BT_CALL_STATE_RINGING_INBAND = "ringing_inband";
    public static final String EXTRA_COMPONENT_NAME = "componentName";
    public static final String EXTRA_CONNTECTED_DEVICES = "conntectedDevices";
    public static final String EXTRA_DAB_INFO_STATE = "dabInfoState";
    public static final String EXTRA_DAB_INFO_STATE_OFF = "dab_info_off";
    public static final String EXTRA_DAB_INFO_STATE_ON = "dab_info_on";
    public static final String EXTRA_DATA = "data";
    public static final String EXTRA_ECALL_ECALL = "ecall_ecall";
    public static final String EXTRA_ECALL_ECALLTEST = "ecall_ecalltest";
    public static final String EXTRA_ECALL_NORMAL = "ecall_normal";
    public static final String EXTRA_ECALL_STATE = "ecallState";
    @Deprecated
    public static final String EXTRA_IPOD_NAME = "ipod_name";
    public static final String EXTRA_IS_ACTIVITY = "isActivity";
    public static final String EXTRA_LAUNCH_APP = "launchApp";
    public static final String EXTRA_MEDIA_CONNECTED_MODE = "mode";
    public static final String EXTRA_MEDIA_CONNECTED_MODE_ANDROID_AUTO = "android_auto";
    public static final String EXTRA_MEDIA_CONNECTED_MODE_AUX = "aux";
    public static final String EXTRA_MEDIA_CONNECTED_MODE_BT = "bt";
    public static final String EXTRA_MEDIA_CONNECTED_MODE_CARPLAY = "carplay";
    public static final String EXTRA_MEDIA_CONNECTED_MODE_IPOD = "ipod";
    public static final String EXTRA_MEDIA_CONNECTED_STATE = "state";
    public static final String EXTRA_MEDIA_MODE_READY = "ready";
    public static final String EXTRA_RDS_STATE = "rdsState";
    public static final String EXTRA_RDS_STATE_OFF = "rds_off";
    public static final String EXTRA_RDS_STATE_ON = "rds_on";
    public static final String EXTRA_RESULT = "result";
    public static final String EXTRA_RESULT_MUSIC = "music";
    public static final String EXTRA_RESULT_MUSIC_AND_PHOTO = "music_and_photo";
    public static final String EXTRA_RESULT_NOMEDIA = "nomedia";
    public static final String EXTRA_RESULT_PHOTO = "photo";
    @Deprecated
    public static final String EXTRA_RESULT_PHOTO_ONLY = "photo_only";
    public static final String EXTRA_TOP_APP_TYPE = "topAppType";
    public static final String IPOD_DEVNAME_PROPERTY = "sys.conn.devname";

    /* renamed from: a */
    private static final boolean f103a = true; //ConfigInfo.isEUR();

    /* renamed from: b */
    private static final boolean f104b = false; // ConfigInfo.isAUS();

    /* renamed from: c */
    private static Object f105c = new Object();

    /* renamed from: d */
    private static ModeManager f106d;

    /* renamed from: e */
    private Context f107e;

    /* renamed from: f */
    private IModeService f108f;

    /* renamed from: g */
    private HashMap<Object, C0052az> f109g;

    /* renamed from: h */
    private HashMap<Object, C0050ax> f110h;

    /* renamed from: i */
    private HashMap<Object, C0034at> f111i;

    /* renamed from: j */
    private HashMap<Object, C0059bf> f112j;

    /* renamed from: k */
    private HashMap<Object, C0048av> f113k;
    /* access modifiers changed from: private */

    /* renamed from: l */
    public Runnable f114l = new C0033as(this);

    public class AV_MODE extends MEDIA_MODE {
        public static final int ANDROID_AUTO_VR = 4;
        public static final int CALL = 2;
        public static final int CARPLAY_SIRI = 3;
        public static final int ECALL = 12;
        public static final int OFF = 1;
        public static final int POWER_OFF = 0;
        public static final int UNKNOWN = -1;
    }

    public interface AppTypeChangeListener {
        void onTopAppTypeChanged(String str, String str2);
    }

    public interface AppVisibilityChangeListener {
        void onAppVisibilityChanged(String str, int i);
    }

    public class CALL_TYPE {

        /* renamed from: BT */
        public static final int f115BT = 0;
        public static final int CARPLAY = 1;
        public static final int UNKNOWN = -1;
    }

    public class Devices {
        public static final int ANDROID_AUTO = 32;
        public static final int AUX = 4;

        /* renamed from: BT */
        public static final int f116BT = 8;
        public static final int CARPLAY = 16;
        public static final int IPOD = 2;
        public static final int USB = 1;
        public static final int USB_PHOTO = 64;
    }

    public interface KeyEventListener {
        void onKeyEvent(KeyEvent keyEvent);
    }

    public class LAUNCH_REASON {
        public static final int CARPLAY_NAVI = 0;
        public static final int NONE = -1;
    }

    public class MEDIA_MODE {

        /* renamed from: AM */
        public static final int f117AM = 102;
        public static final int ANDROID_AUTO_MEDIA = 110;
        public static final int AUX = 107;
        public static final int BT_STREAM = 108;
        public static final int CARPLAY_MUSIC = 109;

        /* renamed from: CD */
        public static final int f118CD = 106;
        public static final int DAB = 111;
        public static final int DAB_INFO = 113;
        public static final int DMB = 103;
        public static final int FM1 = 100;
        public static final int FM2 = 101;
        public static final int IPOD = 105;
        public static final int RDS = 112;
        public static final int USB = 104;
    }

    public interface ModeChangeListener {
        void onModeChanged(int i, int i2);
    }

    public class RETURN_CODE {
        public static final int CALLING = 1;
        public static final int SUCCESS = 0;
        public static final int UNKNOWN = -1;
    }

    public interface ResponseCallback {
        void onReject(int i, int i2);

        void onSuccess(int i);
    }

    public class VISIBILITY_STATE {
        public static final int INVISIBLE = 0;
        public static final int UNKNOWN = -1;
        public static final int VISIBLE = 2;
        public static final int VISIBLE_DIMMED = 1;
    }

    private ModeManager(Context context) {
        this.f107e = context;
        this.f109g = new HashMap<>();
        this.f110h = new HashMap<>();
        this.f111i = new HashMap<>();
        this.f112j = new HashMap<>();
        this.f113k = new HashMap<>();
    }

    /* access modifiers changed from: private */
    /* renamed from: a */
    public void m49a() {
        synchronized (this) {
            this.f108f = null;
        }
        if (this.mHandler == null) {
            Log.e("ModeManager", "clearService, has no handlers.");
            return;
        }
        Log.i("ModeManager", "clearService, try re-initializing after 300 ms.");
        this.mHandler.removeCallbacks(this.f114l);
        this.mHandler.postDelayed(this.f114l, 300);
    }

    @SuppressLint("PrivateApi")
    private IBinder reflectBinder() {
        Method method = null;
        try {
            method = Class.forName("android.os.ServiceManager").getMethod("getService", String.class);
            IBinder binder = (IBinder) method.invoke(null, Services.MODE);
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
    public synchronized IModeService m50b() {
        IModeService iModeService;
        if (this.f108f == null) {
            this.f108f = Stub.asInterface(reflectBinder());
            if (this.f108f == null) {
                Log.e("ModeManager", "getServiceInterface, failed to obtain the IModeService.", new RuntimeException());
                iModeService = null;
            } else {
                try {
                    this.f108f.asBinder().linkToDeath(new C0055bb(this, this.f108f), 0);
                    if (this.mHandler != null) {
                        this.mHandler.removeCallbacks(this.f114l);
                    }
                    for (C0034at registerAppTypeChangeListener : this.f111i.values()) {
                        try {
                            this.f108f.registerAppTypeChangeListener(registerAppTypeChangeListener);
                        } catch (RemoteException e) {
                            Log.e("ModeManager", "getServiceInterface, registerAppTypeChangeListener is Failed.", e);
                            m49a();
                            iModeService = null;
                        }
                    }
                    for (C0052az registerModeChangeListener : this.f109g.values()) {
                        try {
                            this.f108f.registerModeChangeListener(registerModeChangeListener);
                        } catch (RemoteException e2) {
                            Log.e("ModeManager", "getServiceInterface, registerModeChangeListener is Failed.", e2);
                            m49a();
                            iModeService = null;
                        }
                    }
                    for (C0050ax axVar : this.f110h.values()) {
                        try {
                            this.f108f.registerKeyEventListener(axVar.mo549a(), axVar);
                        } catch (RemoteException e3) {
                            Log.e("ModeManager", "getServiceInterface, registerKeyEventListener is Failed.", e3);
                            m49a();
                            iModeService = null;
                        }
                    }
                    for (C0059bf bfVar : this.f112j.values()) {
                        try {
                            this.f108f.registerSystemPopup(bfVar, bfVar.mo556a(), bfVar.mo557b(), bfVar.mo558c());
                        } catch (RemoteException e4) {
                            Log.e("ModeManager", "getServiceInterface, registerSystemPopup is Failed.", e4);
                            m49a();
                            iModeService = null;
                        }
                    }
                    for (C0048av avVar : this.f113k.values()) {
                        try {
                            this.f108f.registerAppVisibilityChangeListener(avVar.mo547a(), avVar);
                        } catch (RemoteException e5) {
                            Log.e("ModeManager", "getServiceInterface, registerAppVisibilityChangeListener is Failed.", e5);
                            m49a();
                            iModeService = null;
                        }
                    }
                } catch (RemoteException e6) {
                    Log.e("ModeManager", "getServiceInterface, failed to link to death.", e6);
                    m49a();
                    iModeService = null;
                }
            }
        }
        iModeService = this.f108f;
        return iModeService;
    }

    public static ModeManager getInstance(Context context) {
        ModeManager modeManager;
        synchronized (f105c) {
            if (f106d == null) {
                f106d = new ModeManager(context.getApplicationContext());
            }
            modeManager = f106d;
        }
        return modeManager;
    }

    public static boolean isMediaMode(int i) {
        return (f103a || f104b) ? i >= 100 && i <= 113 : i >= 100 && i <= 110;
    }

    public void closeSystemPopupOnActivitySwitching(SystemPopup systemPopup, ComponentName componentName) {
        C0059bf bfVar;
        synchronized (this) {
            bfVar = (C0059bf) this.f112j.get(systemPopup);
            if (bfVar == null) {
                throw new IllegalArgumentException("closeSystemPopupOnActivitySwitching, No such systemPopup.");
            }
        }
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "closeSystemPopupOnActivitySwitching, service is null.");
            systemPopup.dismiss();
            return;
        }
        try {
            b.closeSystemPopupOnActivitySwitching(bfVar, componentName);
        } catch (RemoteException e) {
            Log.e("ModeManager", "closeSystemPopupOnActivitySwitchinge is Failed.", e);
            systemPopup.dismiss();
            m49a();
        }
    }

    public boolean dispatchFallbackKey(KeyEvent keyEvent) {
        boolean z = false;
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "Failed to dispatchFallbackKey. service is null");
            return z;
        }
        try {
            return b.dispatchFallbackKey(keyEvent);
        } catch (RemoteException e) {
            Log.e("ModeManager", "Failed to dispatchFallbackKey ModeChangeListener", e);
            m49a();
            return z;
        }
    }

    public int getAppVisibility(String str) {
        int i = 0;
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "getAppVisibility, service is null.");
            return i;
        }
        try {
            return b.getAppVisibility(str);
        } catch (RemoteException e) {
            Log.e("ModeManager", "getAppVisibility is failed.", e);
            m49a();
            return i;
        }
    }

    public int getAvMode() {
        int i = -1;
        IModeService b = m50b();
        if (b == null) {
            Log.i("ModeManager", "getAvMode, failed to get IModeService");
            return i;
        }
        try {
            return b.getAvMode();
        } catch (RemoteException e) {
            Log.e("ModeManager", "getAvMode is failed.", e);
            m49a();
            return i;
        }
    }

    public int getAvailableDevices() {
        int i = 0;
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "getAvailableDevices, service is null.");
            return i;
        }
        try {
            return b.getAvailableDevices();
        } catch (RemoteException e) {
            Log.e("ModeManager", "getAvailableDevices is failed.", e);
            m49a();
            return i;
        }
    }

    public int getCallType() {
        int i = -1;
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "getCallType, service is null.");
            return i;
        }
        try {
            return b.getCallType();
        } catch (RemoteException e) {
            Log.e("ModeManager", "getCallType is failed.", e);
            m49a();
            return i;
        }
    }

    public int getConnectedDevices() {
        int i = 0;
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "getConnectedDevices, service is null.");
            return i;
        }
        try {
            return b.getConnectedDevices();
        } catch (RemoteException e) {
            Log.e("ModeManager", "getConnectedDevices is failed.", e);
            m49a();
            return i;
        }
    }

    public String getTopAppType() {
        String str = null;
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "getTopAppType, service is null.");
            return str;
        }
        try {
            return b.getTopAppType();
        } catch (RemoteException e) {
            Log.e("ModeManager", "getTopAppType is failed.", e);
            m49a();
            return str;
        }
    }

    public int getVolume(int i) {
        int i2 = 0;
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "getVolume, service is null.");
            return i2;
        }
        try {
            return b.getVolume(i);
        } catch (RemoteException e) {
            Log.e("ModeManager", "getVolume is failed.", e);
            m49a();
            return i2;
        }
    }

    public boolean isCalling() {
        boolean z = false;
        Log.i("ModeManager", "isCalling");
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "isCalling, service is null.");
            return z;
        }
        try {
            return b.isCalling();
        } catch (RemoteException e) {
            Log.e("ModeManager", "isCalling is failed.", e);
            m49a();
            return z;
        }
    }

    public int launchApplication(Intent intent) {
        int i = -1;
        Log.i("ModeManager", "launchApplication intent=" + intent);
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "launchApplication, service is null.");
            return i;
        }
        try {
            return b.launchApplication(intent);
        } catch (RemoteException e) {
            Log.e("ModeManager", "launchApplication is failed.", e);
            m49a();
            return i;
        }
    }

    public void launchUtility(ComponentName componentName, Bundle bundle) {
        launchUtility(componentName, bundle, -1);
    }

    public void launchUtility(ComponentName componentName, Bundle bundle, int i) {
        Log.i("ModeManager", "launchUtility, targetComponent=" + componentName + ", extraData=" + bundle + ", reason=" + i);
        if (componentName == null) {
            throw new IllegalArgumentException("launchUtility, targetComponent is null.");
        }
        Intent intent = new Intent();
        intent.setComponent(componentName);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        try {
            IModeService b = m50b();
            if (b == null) {
                Log.e("ModeManager", "launchUtility, service is null.");
            } else {
                b.launchUtility(intent, i);
            }
        } catch (RemoteException e) {
            Log.e("ModeManager", "launchUtility, failed to reqeust AV mode.", e);
            m49a();
        }
    }

    public void registerAppTypeChangeListener(AppTypeChangeListener appTypeChangeListener) {
        C0034at atVar;
        IModeService b = m50b();
        synchronized (this) {
            if (this.f111i.containsKey(appTypeChangeListener)) {
                throw new IllegalArgumentException("registerAppTypeChangeListener, already registered listener=" + appTypeChangeListener);
            }
            atVar = new C0034at(this, appTypeChangeListener, null);
            this.f111i.put(appTypeChangeListener, atVar);
        }
        if (b == null) {
            Log.e("ModeManager", "registerAppTypeChangeListener, service is null.");
            return;
        }
        try {
            b.registerAppTypeChangeListener(atVar);
        } catch (RemoteException e) {
            Log.e("ModeManager", "registerAppTypeChangeListener is failed.", e);
            m49a();
        }
    }

    public void registerAppVisibilityChangeListener(String str, AppVisibilityChangeListener appVisibilityChangeListener) {
        C0048av avVar;
        IModeService b = m50b();
        synchronized (this) {
            if (this.f113k.containsKey(appVisibilityChangeListener)) {
                throw new IllegalArgumentException("registerAppVisibilityChanged, Already registered listener=" + appVisibilityChangeListener);
            }
            avVar = new C0048av(this, str, appVisibilityChangeListener, null);
            this.f113k.put(appVisibilityChangeListener, avVar);
        }
        if (b == null) {
            Log.e("ModeManager", "registerAppVisibilityChanged, service is null.");
            return;
        }
        try {
            b.registerAppVisibilityChangeListener(str, avVar);
        } catch (RemoteException e) {
            Log.e("ModeManager", "registerAppTypeChangeListener is failed.", e);
            m49a();
        }
    }

    public void registerKeyEventListener(int[] iArr, KeyEventListener keyEventListener) {
        C0050ax axVar;
        IModeService b = m50b();
        synchronized (this) {
            if (this.f110h.containsKey(keyEventListener)) {
                throw new IllegalArgumentException("registerKeyEventListener, Already registered listener=" + keyEventListener);
            }
            axVar = new C0050ax(this, iArr, keyEventListener, null);
            this.f110h.put(keyEventListener, axVar);
        }
        if (b == null) {
            Log.e("ModeManager", "registerKeyEventListener, service is null.");
            return;
        }
        try {
            b.registerKeyEventListener(iArr, axVar);
        } catch (RemoteException e) {
            Log.e("ModeManager", "registerKeyEventListener is failed.", e);
            m49a();
        }
    }

    public void registerModeChangeListener(ModeChangeListener modeChangeListener) {
        C0052az azVar;
        IModeService b = m50b();
        synchronized (this) {
            if (this.f109g.containsKey(modeChangeListener)) {
                throw new IllegalArgumentException("registerModeChangeListener, already registered listener=" + modeChangeListener);
            }
            azVar = new C0052az(this, modeChangeListener, null);
            this.f109g.put(modeChangeListener, azVar);
        }
        if (b == null) {
            Log.e("ModeManager", "registerModeChangeListener, service is null.");
            return;
        }
        try {
            b.registerModeChangeListener(azVar);
        } catch (RemoteException e) {
            Log.e("ModeManager", "registerModeChangeListener is failed.", e);
            m49a();
        }
    }

    public void registerSystemPopup(SystemPopup systemPopup, int i, int i2, long j) {
        C0059bf bfVar;
        IModeService b = m50b();
        synchronized (this) {
            if (this.f112j.containsKey(systemPopup)) {
                throw new IllegalArgumentException("registerSystemPopup, already registered systemPopup=" + systemPopup);
            }
            bfVar = new C0059bf(this, systemPopup, i, i2, j);
            this.f112j.put(systemPopup, bfVar);
        }
        if (b == null) {
            Log.e("ModeManager", "registerSystemPopup, service is null.");
            systemPopup.dismiss();
            return;
        }
        try {
            b.registerSystemPopup(bfVar, i, i2, j);
        } catch (RemoteException e) {
            Log.e("ModeManager", "registerSystemPopup is failed.", e);
            systemPopup.dismiss();
            m49a();
        }
    }

    @Deprecated
    public void requestAvMode(int i, ResponseCallback responseCallback) {
        requestMediaMode(i, null, responseCallback);
    }

    public void requestMediaMode(int i, ComponentName componentName, Bundle bundle, Bundle bundle2, ResponseCallback responseCallback) {
        Intent intent = null;
        Log.i("ModeManager", "requestMediaMode, mediaMode=" + i + ", targetComponent=" + componentName + ", extraData=" + bundle + ", replyData=" + bundle2 + ", callback=" + responseCallback);
        if (!isMediaMode(i)) {
            throw new IllegalArgumentException("requestMediaMode, mediaMode could not set as mediaMode=" + i);
        }
        if (componentName != null) {
            intent = new Intent();
            intent.setComponent(componentName);
            if (bundle != null) {
                intent.putExtras(bundle);
            }
        }
        try {
            IModeService b = m50b();
            if (b == null) {
                Log.e("ModeManager", "requestMediaMode, service is null.");
            } else {
                b.requestMediaMode(i, intent, bundle2, new C0056bc(this, responseCallback, null));
            }
        } catch (RemoteException e) {
            Log.e("ModeManager", "requestMediaMode, failed to reqeust AV mode.", e);
            m49a();
        }
    }

    public void requestMediaMode(int i, ComponentName componentName, Bundle bundle, ResponseCallback responseCallback) {
        requestMediaMode(i, componentName, bundle, null, responseCallback);
    }

    public void requestMediaMode(int i, ComponentName componentName, ResponseCallback responseCallback) {
        requestMediaMode(i, componentName, null, null, responseCallback);
    }

    public void requestPrevMediaMode() {
        Log.i("ModeManager", "requestPrevMediaMode");
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "requestPrevMediaMode, service is null.");
            return;
        }
        try {
            b.requestPrevMediaMode();
        } catch (RemoteException e) {
            Log.e("ModeManager", "requestPrevMediaMode is failed.", e);
            m49a();
        }
    }

    public void setKeepAlive(boolean z) {
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "setKeepAlive, service is null.");
            return;
        }
        try {
            b.setKeepAlive(this.f107e.getPackageName(), z);
        } catch (RemoteException e) {
            Log.e("ModeManager", "setKeepAlive is failed.", e);
            m49a();
        }
    }

    public void setMicMute(boolean z) {
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "setMicMute, service is null.");
            return;
        }
        try {
            b.setMicMute(z);
        } catch (RemoteException e) {
            Log.e("ModeManager", "setMicMute is failed.", e);
            m49a();
        }
    }

    public void setMute(boolean z) {
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "setMute, service is null.");
            return;
        }
        try {
            b.setMute(z);
        } catch (RemoteException e) {
            Log.e("ModeManager", "setMute is failed.", e);
            m49a();
        }
    }

    public void unmute() {
        setMute(false);
    }

    public void unregisterAppTypeChangeListener(AppTypeChangeListener appTypeChangeListener) {
        C0034at atVar;
        synchronized (this) {
            atVar = (C0034at) this.f111i.remove(appTypeChangeListener);
            if (atVar == null) {
                throw new IllegalArgumentException("unregisterAppTypeChangeListener, No such listener.");
            }
        }
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "unregisterAppTypeChangeListener, service is null.");
            return;
        }
        try {
            b.unregisterAppTypeChangeListener(atVar);
        } catch (RemoteException e) {
            Log.e("ModeManager", "unregisterAppTypeChangeListener is Failed.", e);
            m49a();
        }
    }

    public void unregisterAppVisibilityChangeListener(AppVisibilityChangeListener appVisibilityChangeListener) {
        C0048av avVar;
        synchronized (this) {
            avVar = (C0048av) this.f113k.remove(appVisibilityChangeListener);
            if (avVar == null) {
                throw new IllegalArgumentException("unregisterAppTypeChangeListener, No such listener.");
            }
        }
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "unregisterAppTypeChangeListener, service is null.");
            return;
        }
        try {
            b.unregisterAppVisibilityChangeListener(avVar);
        } catch (RemoteException e) {
            Log.e("ModeManager", "unregisterAppTypeChangeListener is Failed.", e);
            m49a();
        }
    }

    public void unregisterKeyEventListener(KeyEventListener keyEventListener) {
        C0050ax axVar;
        synchronized (this) {
            axVar = (C0050ax) this.f110h.remove(keyEventListener);
            if (axVar == null) {
                throw new IllegalArgumentException("unregisterKeyEventListener, No such listener.");
            }
        }
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "unregisterKeyEventListener, service is null.");
            return;
        }
        try {
            b.unregisterKeyEventListener(axVar);
        } catch (RemoteException e) {
            Log.e("ModeManager", "unregisterKeyEventListener is Failed.", e);
            m49a();
        }
    }

    public void unregisterModeChangeListener(ModeChangeListener modeChangeListener) {
        C0052az azVar;
        synchronized (this) {
            azVar = (C0052az) this.f109g.remove(modeChangeListener);
            if (azVar == null) {
                throw new IllegalArgumentException("unregisterModeChangeListener, No such listener.");
            }
        }
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "unregisterModeChangeListener, service is null.");
            return;
        }
        try {
            b.unregisterModeChangeListener(azVar);
        } catch (RemoteException e) {
            Log.e("ModeManager", "unregisterModeChangeListener is Failed.", e);
            m49a();
        }
    }

    public void unregisterSystemPopup(SystemPopup systemPopup) {
        C0059bf bfVar;
        synchronized (this) {
            bfVar = (C0059bf) this.f112j.remove(systemPopup);
            if (bfVar == null) {
                throw new IllegalArgumentException("unregisterSystemPopup, No such systemPopup.");
            }
        }
        IModeService b = m50b();
        if (b == null) {
            Log.e("ModeManager", "unregisterSystemPopup, service is null.");
            return;
        }
        try {
            b.unregisterSystemPopup(bfVar);
        } catch (RemoteException e) {
            Log.e("ModeManager", "unregisterSystemPopup is Failed.", e);
            m49a();
        }
    }
}
