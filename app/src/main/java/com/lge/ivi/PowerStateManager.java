package com.lge.ivi;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Binder;
import android.os.IBinder;
import android.os.IBinder.DeathRecipient;
import android.os.RemoteException;
import android.util.Log;
import com.lge.ivi.IPowerStateChangeListener.Stub;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class PowerStateManager extends ManagerBase {
    private static final String SERVICE_NAME = "com.lge.ivi.server.PowerState";
    public static final int DARK_SCREEN_WAKE_LOCK = 3;
    public static final int LCD_WAKE_LOCK = 1;
    public static final int POWER_KEY_LOCK = 4;
    public static final int REAR_GEAR_WAKE_LOCK = 2;
    private static final String TAG = "PowerStateManager";
    private static PowerStateManager sRef;
    private Context mContext;
    private ConcurrentHashMap<PowerStateListener, PowerStateListenerProxy> mPowerStateListenerHashMap = new ConcurrentHashMap<>();
    private IPowerStateService mService;
    ShutdownListenerProxy mShutdownListenerProxy;
    private CopyOnWriteArrayList<ShutdownListener> mShutdownListeners = new CopyOnWriteArrayList<>();

    public class LCDWakeLock {
        int mCount;
        int mFlags;
        boolean mHeld;
        Runnable mReleaser = new Runnable() {
            public void run() {
                LCDWakeLock.this.release();
            }
        };
        String mTag;
        IBinder mToken;

        LCDWakeLock(int flags, String tag) {
            switch (flags) {
                case 1:
                case 2:
                case 3:
                    this.mFlags = flags;
                    this.mTag = tag;
                    this.mToken = new Binder();
                    return;
                default:
                    throw new IllegalArgumentException();
            }
        }

        public void acquire() {
            synchronized (this.mToken) {
                acquireLocked();
            }
        }

        public void acquire(long timeout) {
            synchronized (this.mToken) {
                acquireLocked();
                PowerStateManager.this.mHandler.postDelayed(this.mReleaser, timeout);
            }
        }

        private void acquireLocked() {
            IPowerStateService service = PowerStateManager.this.getServiceInterface();
            if (service == null) {
                Log.e(PowerStateManager.TAG, "[acquireLocked] service is null.");
                return;
            }
            int i = this.mCount;
            this.mCount = i + 1;
            if (i == 0) {
                PowerStateManager.this.mHandler.removeCallbacks(this.mReleaser);
                try {
                    service.acquireLCDWakeLock(this.mFlags, this.mToken, this.mTag);
                } catch (RemoteException e) {
                }
                this.mHeld = true;
            }
        }

        public void release() {
            IPowerStateService service = PowerStateManager.this.getServiceInterface();
            if (service == null) {
                Log.e(PowerStateManager.TAG, "[release] service is null.");
                return;
            }
            synchronized (this.mToken) {
                int i = this.mCount - 1;
                this.mCount = i;
                if (i == 0) {
                    PowerStateManager.this.mHandler.removeCallbacks(this.mReleaser);
                    try {
                        service.releaseLCDWakeLock(this.mToken);
                    } catch (RemoteException e) {
                    }
                    this.mHeld = false;
                }
                if (this.mCount < 0) {
                    throw new RuntimeException("LCDWakeLock under-locked " + this.mTag);
                }
            }
        }

        public boolean isHeld() {
            boolean z;
            synchronized (this.mToken) {
                z = this.mHeld;
            }
            return z;
        }

        public String toString() {
            String str;
            synchronized (this.mToken) {
                str = "LCDWakeLock{" + Integer.toHexString(System.identityHashCode(this)) + " held=" + this.mHeld + ", refCount=" + this.mCount + "}";
            }
            return str;
        }

        /* access modifiers changed from: protected */
        public void finalize() throws Throwable {
            IPowerStateService service = PowerStateManager.this.getServiceInterface();
            if (service == null) {
                Log.e(PowerStateManager.TAG, "[finalize] service is null.");
                return;
            }
            synchronized (this.mToken) {
                if (this.mHeld) {
                    Log.w(PowerStateManager.TAG, "LCDWakeLock finalized while still held: " + this.mTag);
                    try {
                        service.releaseLCDWakeLock(this.mToken);
                    } catch (RemoteException e) {
                    }
                }
            }
        }
    }

    public static class POWER_AND_DISPLAY_STATE {
        public static final int DISPLAY_OFF = 11;
        public static final int DISPLAY_ON = 10;
    }

    public class PowerKeyLock {
        int mCount;
        int mFlags;
        boolean mHeld;
        Runnable mReleaser = new Runnable() {
            public void run() {
                PowerKeyLock.this.release();
            }
        };
        String mTag;
        IBinder mToken;

        PowerKeyLock(int flags, String tag) {
            switch (flags) {
                case 4:
                    this.mFlags = flags;
                    this.mTag = tag;
                    this.mToken = new Binder();
                    return;
                default:
                    throw new IllegalArgumentException();
            }
        }

        public void acquire() {
            synchronized (this.mToken) {
                acquireLocked();
            }
        }

        public void acquire(long timeout) {
            synchronized (this.mToken) {
                acquireLocked();
                PowerStateManager.this.mHandler.postDelayed(this.mReleaser, timeout);
            }
        }

        private void acquireLocked() {
            IPowerStateService service = PowerStateManager.this.getServiceInterface();
            if (service == null) {
                Log.e(PowerStateManager.TAG, "[acquireLocked] service is null.");
                return;
            }
            int i = this.mCount;
            this.mCount = i + 1;
            if (i == 0) {
                PowerStateManager.this.mHandler.removeCallbacks(this.mReleaser);
                try {
                    service.acquirePowerKeyLock(this.mFlags, this.mToken, this.mTag);
                } catch (RemoteException e) {
                }
                this.mHeld = true;
                Log.d(PowerStateManager.TAG, "[acquireLocked:PowerKey] mCount : " + this.mCount);
            }
        }

        public void release() {
            IPowerStateService service = PowerStateManager.this.getServiceInterface();
            if (service == null) {
                Log.e(PowerStateManager.TAG, "[release] service is null.");
                return;
            }
            synchronized (this.mToken) {
                int i = this.mCount - 1;
                this.mCount = i;
                if (i == 0) {
                    PowerStateManager.this.mHandler.removeCallbacks(this.mReleaser);
                    try {
                        service.releasePowerKeyLock(this.mToken);
                    } catch (RemoteException e) {
                    }
                    this.mHeld = false;
                }
                if (this.mCount < 0) {
                    throw new RuntimeException("PowerKeyLock under-locked " + this.mTag);
                }
                Log.d(PowerStateManager.TAG, "[release:PowerKey] mCount : " + this.mCount);
            }
        }

        public boolean isHeld() {
            boolean z;
            synchronized (this.mToken) {
                z = this.mHeld;
            }
            return z;
        }

        public String toString() {
            String str;
            synchronized (this.mToken) {
                str = "PowerKeyLock{" + Integer.toHexString(System.identityHashCode(this)) + " held=" + this.mHeld + ", refCount=" + this.mCount + "}";
            }
            return str;
        }

        /* access modifiers changed from: protected */
        public void finalize() throws Throwable {
            IPowerStateService service = PowerStateManager.this.getServiceInterface();
            if (service == null) {
                Log.e(PowerStateManager.TAG, "[finalize] service is null.");
                return;
            }
            synchronized (this.mToken) {
                if (this.mHeld) {
                    Log.w(PowerStateManager.TAG, "PowerKeyLock finalized while still held: " + this.mTag);
                    try {
                        service.releasePowerKeyLock(this.mToken);
                    } catch (RemoteException e) {
                    }
                }
            }
        }
    }

    public interface PowerStateListener {
        void onPowerStateChanged(int i, int i2);
    }

    private final class PowerStateListenerProxy extends Stub {
        /* access modifiers changed from: private */
        public final PowerStateListener mPowerStateListener;

        public PowerStateListenerProxy(PowerStateListener listener) {
            this.mPowerStateListener = listener;
        }

        public void onPowerStateChanged(final int oldState, final int newState) {
            if (PowerStateManager.this.mHandler == null) {
                Log.e(PowerStateManager.TAG, "[PowerStateListenerProxy] no handler.");
            } else {
                PowerStateManager.this.mHandler.post(new Runnable() {
                    public void run() {
                        PowerStateListenerProxy.this.mPowerStateListener.onPowerStateChanged(oldState, newState);
                    }
                });
            }
        }
    }

    private class PowerStateServiceDeathRecipient implements DeathRecipient {
        private final IPowerStateService fService;

        public PowerStateServiceDeathRecipient(IPowerStateService service) {
            this.fService = service;
        }

        public void binderDied() {
            Log.e(PowerStateManager.TAG, "binderDied, PowerStateService died? set null to mService. this=" + PowerStateManager.this);
            this.fService.asBinder().unlinkToDeath(this, 0);
            PowerStateManager.this.clearService();
        }
    }

    public enum STATE {
        NOT_READY,
        SYSTEM_READY,
        POWER_OFF,
        AV_OFF,
        NORMAL_ON,
        LOGIC_ON,
        UNKNOWN
    }

    public interface ShutdownListener {
        void onPrepareShutdown();
    }

    private final class ShutdownListenerProxy extends IShutdownListener.Stub {
        private ShutdownListenerProxy() {
        }

        public void onPrepareShutdown() {
            if (PowerStateManager.this.mHandler == null) {
                Log.e(PowerStateManager.TAG, "[onPrepareShutdown] has no handler.");
            } else {
                PowerStateManager.this.mHandler.post(new Runnable() {
                    public void run() {
                        PowerStateManager.this.notifyOnPrepareShutdown();
                    }
                });
            }
        }
    }

    public static class USER_ACTION {
        public static final int DEVICE_INSERT = 2;
        public static final int DEVICE_REMOVE = 3;
        public static final int HARD_KEY = 0;
        public static final int MESSAGE = 4;
        public static final int SOFT_KEY = 1;
    }

    public static PowerStateManager getInstance(Context context) {
        if (sRef == null) {
            if (context.getApplicationContext() != null) {
                sRef = new PowerStateManager(context.getApplicationContext());
            } else {
                sRef = new PowerStateManager(context);
            }
        }
        return sRef;
    }

    private PowerStateManager(Context context) {
        this.mContext = context;
    }

    /* access modifiers changed from: private */
    public void clearService() {
        Log.d(TAG, "clearService");
        synchronized (this) {
            this.mService = null;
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
    public synchronized IPowerStateService getServiceInterface() {
        IPowerStateService iPowerStateService = null;
        synchronized (this) {
            if (this.mService == null) {
                this.mService = IPowerStateService.Stub.asInterface(reflectBinder());
                if (this.mService == null) {
                    Log.e(TAG, "getServiceInterface, failed to obtain the IPowerStateService.");
                } else {
                    try {
                        this.mService.asBinder().linkToDeath(new PowerStateServiceDeathRecipient(this.mService), 0);
                    } catch (RemoteException e) {
                        Log.e(TAG, "getServiceInterface, failed to link to death.");
                    }
                    if (this.mShutdownListenerProxy != null) {
                        try {
                            this.mService.registerShutdownListener(this.mShutdownListenerProxy);
                        } catch (RemoteException e2) {
                            Log.e(TAG, "getServiceInterface, registerShutdownListener is Failed.", e2);
                            clearService();
                        }
                    }
                }
            }
            iPowerStateService = this.mService;
        }
        return iPowerStateService;
    }

    public STATE getPowerState() {
        IPowerStateService service = getServiceInterface();
        if (service == null) {
            throw new RuntimeException("getPowerState, failed to get IPowerStateService.");
        }
        try {
            int state = service.getPowerState();
            if (state >= 0 && state <= STATE.values().length) {
                return STATE.values()[state];
            }
            return STATE.UNKNOWN;
        } catch (RemoteException e) {
            Log.e(TAG, "getPowerState is failed.", e);
            clearService();
            throw new RuntimeException("getPowerState, failed to get power state.");
        }
    }

    public LCDWakeLock newLCDWakeLock(int flags, String tag) {
        if (tag != null) {
            return new LCDWakeLock(flags, tag);
        }
        throw new NullPointerException("tag is null in PowerManager.newLCDWakeLock");
    }

    public PowerKeyLock newPowerKeyLock(int flags, String tag) {
        if (tag != null) {
            return new PowerKeyLock(flags, tag);
        }
        throw new NullPointerException("tag is null in PowerManager.newPowerKeyLock");
    }

    public void turnOnDisplay() {
        Log.v(TAG, "requestDisplayOn " + this.mContext.getPackageName());
        IPowerStateService service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "Failed to requestDisplayOn. service is null");
            return;
        }
        try {
            service.requestDisplayOn();
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to requestDisplayOn", e);
            clearService();
        }
    }

    public void turnOffDisplay() {
        Log.v(TAG, "turnOffDisplay " + this.mContext.getPackageName());
        IPowerStateService service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "Failed to turnOffDisplay. service is null");
            return;
        }
        try {
            service.requestDisplayOff();
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to turnOffDisplay", e);
            clearService();
        }
    }

    public void setLCDEnabledInPowerOff(boolean enabled) {
        IPowerStateService service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "Failed to setLCDEnabledInPowerOff. service is null");
            return;
        }
        try {
            service.setLCDEnabledInPowerOff(enabled);
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to setLCDEnabledInPowerOff", e);
            clearService();
        }
    }

    public boolean getLCDEnabledInPowerOff() {
        boolean z = false;
        IPowerStateService service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "Failed to getLCDEnabledInPowerOff. service is null");
            return z;
        }
        try {
            return service.getLCDEnabledInPowerOff();
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to getLCDEnabledInPowerOff", e);
            clearService();
            return z;
        }
    }

    public boolean isDisplayOff() {
        boolean z = false;
        IPowerStateService service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "Failed to isDisplayOff. service is null");
            return z;
        }
        try {
            return service.isDisplayOff();
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to isDisplayOff", e);
            clearService();
            return z;
        }
    }

    public boolean getIdleScreenStatus() {
        boolean z = false;
        IPowerStateService service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "Failed to getIdleScreenStatus. service is null");
            return z;
        }
        try {
            return service.getIdleScreenStatus();
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to getIdleScreenStatus", e);
            clearService();
            return z;
        }
    }

    public void reboot() {
        IPowerStateService service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "Failed to reboot. service is null");
            return;
        }
        try {
            service.reboot();
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to reboot", e);
            clearService();
        }
    }

    public void requestNormalOn() {
        IPowerStateService service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "Failed to requestNormalOn. service is null");
            return;
        }
        try {
            service.requestNormalOn();
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to requestNormalOn", e);
            clearService();
        }
    }

    public void setUserAction(int type) {
        IPowerStateService service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "Failed to setUserAction. service is null");
            return;
        }
        try {
            service.setUserAction(type);
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to setUserAction", e);
            clearService();
        }
    }

    public void setACNCallTriggerState(boolean state) {
        IPowerStateService service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "Failed to setACNCallTriggerState. service is null");
            return;
        }
        try {
            service.setACNCallTriggerState(state);
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to setUserAction", e);
            clearService();
        }
    }

    /* access modifiers changed from: private */
    public void notifyOnPrepareShutdown() {
        synchronized (this) {
            Iterator i$ = this.mShutdownListeners.iterator();
            while (i$.hasNext()) {
                ShutdownListener l = (ShutdownListener) i$.next();
                Log.i(TAG, "[notifyOnPrepareShutdown] call noPrepareShutdonw :" + l);
                l.onPrepareShutdown();
            }
        }
    }

    public synchronized void registerShutdownListener(ShutdownListener listener) {
        Log.i(TAG, "[registerShutdownListener] From: " + this.mContext.getPackageName());
        IPowerStateService service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "Failed to registerShutdownListener. service is null");
        } else if (this.mShutdownListeners.contains(listener)) {
            throw new IllegalArgumentException("registerShutdownListener, already registered listener=" + listener);
        } else {
            this.mShutdownListeners.add(listener);
            if (this.mShutdownListenerProxy == null) {
                this.mShutdownListenerProxy = new ShutdownListenerProxy();
                try {
                    service.registerShutdownListener(this.mShutdownListenerProxy);
                } catch (RemoteException e) {
                    Log.e(TAG, "registerShutdownListener is failed.", e);
                    clearService();
                }
            }
        }
        return;
    }

    public synchronized void unregisterShutdownListener(ShutdownListener listener) {
        Log.i(TAG, "[unregisterShutdownListener] From: " + this.mContext.getPackageName());
        IPowerStateService service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "[unregisterShutdownListener]Failed to unregisterShutdownListener. service is null");
        } else if (this.mShutdownListenerProxy == null || !this.mShutdownListeners.contains(listener)) {
            throw new IllegalArgumentException("unregisterShutdownListener, No such listener.");
        } else {
            this.mShutdownListeners.remove(listener);
            if (this.mShutdownListeners.size() == 0) {
                try {
                    service.unregisterShutdownListener(this.mShutdownListenerProxy);
                } catch (RemoteException e) {
                    Log.e(TAG, "unregisterShutdownListener is Failed.", e);
                    clearService();
                }
            }
        }
        return;
    }

    public synchronized void registerPowerStateListener(PowerStateListener listener) {
        IPowerStateService service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "[registerPowerStateListener] service is null");
        } else if (this.mPowerStateListenerHashMap.get(listener) != null) {
            throw new IllegalArgumentException("[registerPowerStateListener] already registered listener=" + listener);
        } else {
            PowerStateListenerProxy proxy = new PowerStateListenerProxy(listener);
            try {
                this.mPowerStateListenerHashMap.put(listener, proxy);
                service.registerPowerStateListener(proxy);
                Log.i(TAG, "[registerPowerStateListener] from: " + this.mContext.getPackageName() + " listeners:" + this.mPowerStateListenerHashMap.size());
            } catch (RemoteException e) {
                Log.e(TAG, "[registerPowerStateListener] failed.", e);
                clearService();
            }
        }
    }

    public synchronized void unregisterPowerStateListener(PowerStateListener listener) {
        IPowerStateService service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "[unregisterPowerStateListener] service is null");
        } else {
            PowerStateListenerProxy proxy = (PowerStateListenerProxy) this.mPowerStateListenerHashMap.get(listener);
            if (proxy == null) {
                throw new IllegalArgumentException("unregisterPowerStateListener, No such listener.");
            }
            try {
                service.unregisterPowerStateListener(proxy);
                this.mPowerStateListenerHashMap.remove(listener);
                Log.i(TAG, "[unregisterPowerStateListener] from: " + this.mContext.getPackageName() + " listeners:" + this.mPowerStateListenerHashMap.size());
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterPowerStateListener is Failed.", e);
                clearService();
            }
        }
    }
}
