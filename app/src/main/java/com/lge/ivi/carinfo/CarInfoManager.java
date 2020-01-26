package com.lge.ivi.carinfo;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.IBinder;
import android.os.IBinder.DeathRecipient;
import android.os.RemoteException;
import android.util.Log;
import com.lge.ivi.carinfo.ICarInfoManager.Stub;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map.Entry;

public class CarInfoManager {
    public static final int ACC = 1;
    public static final int ALT = 2;
    public static final int AMP = 22;
    public static final int AUTOLIGHT = 9;
    public static final int AUTOLIGHT_DET = 17;
    public static final int AUX = 6;
    public static final int AVH_LAMP = 27;
    public static final int AVM = 19;
    public static final int BV_DETECT = 10;
    public static final int CAM_POWER = 7;
    public static final int CD_INSERT = 8;
    public static final int CLU = 18;
    public static final int DATC = 21;
    public static final int DOOR = 15;
    public static final int IGN = 16;
    public static final int IGN3 = 12;
    public static final int ILL = 3;
    public static final int ILL_PWM = 24;
    public static final int LAMP_WARNING = 26;
    public static final int LOW_FUEL = 14;
    public static final int M_PARKING = 4;
    public static final int NO_MODE = -1;
    public static final int N_GEAR = 25;
    public static final int PGS = 20;
    public static final int P_POSITION = 11;
    public static final int REAR_CAM = 13;
    public static final int REAR_GEAR = 5;
    private static final int REINIT_DELAY = 500;
    private static final String SERVICE_NAME = "com.lge.ivi.server.carinfo";
    public static final int SPEED = 23;
    private static final String TAG = "CarInfoManager";
    private static CarInfoManager mInstance = null;
    private HashMap<ICarIFBootListener, Integer> mCarIFBootListenerHashMap;
    private HashMap<ICarIFListener, Integer> mCarIFListenerHashMap;
    /* access modifiers changed from: private */
    public Handler mHandler;
    /* access modifiers changed from: private */
    public Runnable mReInitRunnable;
    private HashMap<ICarInfoListener, Integer> mRegulationListenerHashMap;
    private ICarInfoManager mService;

    private class CarInfoServiceDeathRecipient implements DeathRecipient {
        private final ICarInfoManager fService;

        public CarInfoServiceDeathRecipient(ICarInfoManager service) {
            this.fService = service;
        }

        public void binderDied() {
            Log.e(CarInfoManager.TAG, "binderDied, CarInfoService died? set null to mService. this=" + CarInfoManager.this);
            this.fService.asBinder().unlinkToDeath(this, 0);
            CarInfoManager.this.clearService();
        }
    }

    public static CarInfoManager getInstance() {
        if (mInstance == null) {
            mInstance = new CarInfoManager();
        }
        return mInstance;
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

    private CarInfoManager() {
        this.mService = null;
        this.mRegulationListenerHashMap = null;
        this.mCarIFListenerHashMap = null;
        this.mCarIFBootListenerHashMap = null;
        this.mReInitRunnable = new Runnable() {
            public void run() {
                ICarInfoManager service = CarInfoManager.this.getServiceInterface();
                if (service == null) {
                    Log.e(CarInfoManager.TAG, "Failed to re-initialize. retry it after 500 ms.");
                    CarInfoManager.this.mHandler.postDelayed(CarInfoManager.this.mReInitRunnable, 500);
                    return;
                }
                CarInfoManager.this.reRegisterListener(service);
            }
        };
        this.mHandler = new Handler();
        this.mRegulationListenerHashMap = new HashMap<>();
        this.mCarIFListenerHashMap = new HashMap<>();
        this.mCarIFBootListenerHashMap = new HashMap<>();
    }

    public boolean getDrivingLockOut() {
        ICarInfoManager service = getServiceInterface();
        boolean value = false;
        if (service == null) {
            Log.e(TAG, "getDrivingLockOut null");
            return value;
        }
        try {
            return service.getDrivingLockOut();
        } catch (RemoteException e) {
            Log.e(TAG, "getDrivingLockOut Error");
            return value;
        }
    }

    public int getEngineerNoticeDrivingLockOut() {
        ICarInfoManager service = getServiceInterface();
        int value = 0;
        if (service == null) {
            Log.e(TAG, "getEngineerNoticeDrivingLockOut null");
            return value;
        }
        try {
            return service.getEngineerNoticeDrivingLockOut();
        } catch (RemoteException e) {
            Log.e(TAG, "getEngineerNoticeDrivingLockOut Error");
            return value;
        }
    }

    public void setEngineerNoticeDrivingLockOut(int value) {
        ICarInfoManager service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "setEngineerNoticeDrivingLockOut null");
            return;
        }
        try {
            service.setEngineerNoticeDrivingLockOut(value);
        } catch (RemoteException e) {
            Log.e(TAG, "setEngineerNoticeDrivingLockOut Error");
        }
    }

    public void notifyHeadLampCondition() {
        ICarInfoManager service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "notifyHeadLampCondition null");
            return;
        }
        try {
            service.notifyHeadLampCondition();
        } catch (RemoteException e) {
            Log.e(TAG, "notifyHeadLampCondition Error");
        }
    }

    /**
     * Normal start:     110001010110001100
     * Engine off start: 010001010110000107
     */
    public String getCarIF() {
        ICarInfoManager service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "getCarIF null");
        } else {
            try {
                return service.getCarIF();
            } catch (RemoteException e) {
                Log.e(TAG, "getCarIF Error");
            }
        }
        return null;
    }

    public int getACCInfo() {
        ICarInfoManager service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "getACCInfo null");
        } else {
            try {
                return service.getACCInfo();
            } catch (RemoteException e) {
                Log.e(TAG, "getACCInfo Error");
            }
        }
        return -1;
    }

    public String getCANIF() {
        ICarInfoManager service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "getCANIF null");
        } else {
            try {
                return service.getCANIF();
            } catch (RemoteException e) {
                Log.e(TAG, "getCANIF Error");
            }
        }
        return null;
    }

    public int getCarSpeed() {
        ICarInfoManager service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "getCarSpeed null");
        } else {
            try {
                return service.getCarSpeed();
            } catch (RemoteException e) {
                Log.e(TAG, "getCarSpeed Error");
            }
        }
        return -1;
    }

    public int getILLPWM() {
        ICarInfoManager service = getServiceInterface();
        if (service == null) {
            Log.e(TAG, "getILLPWM null");
        } else {
            try {
                return service.getILLPWM();
            } catch (RemoteException e) {
                Log.e(TAG, "getILLPWM Error");
            }
        }
        return -1;
    }

    public void registerCarInfoListener(ICarInfoListener listener) {
        ICarInfoManager service = getServiceInterface();
        synchronized (this.mRegulationListenerHashMap) {
            if (this.mRegulationListenerHashMap.containsKey(listener)) {
                Log.d(TAG, "ICarInfoListener, already registered listener=" + listener);
            } else {
                this.mRegulationListenerHashMap.put(listener, Integer.valueOf(1));
            }
        }
        if (service == null) {
            Log.e(TAG, "registerCarInfoListener null");
            return;
        }
        try {
            service.registerCarInfoListener(listener);
        } catch (RemoteException e) {
            Log.e(TAG, "registerCarInfoListener Error");
        }
    }

    public void unRegisterCarInfoListener(ICarInfoListener listener) {
        ICarInfoManager service = getServiceInterface();
        synchronized (this.mRegulationListenerHashMap) {
            if (this.mRegulationListenerHashMap.containsKey(listener)) {
                Log.i(TAG, "remove mRegulationListenerHashMap: " + this.mRegulationListenerHashMap.get(listener));
                this.mRegulationListenerHashMap.remove(listener);
            }
        }
        if (service == null) {
            Log.e(TAG, "unRegisterCarInfoListener null");
            return;
        }
        try {
            service.unRegisterCarInfoListener(listener);
        } catch (RemoteException e) {
            Log.e(TAG, "unRegisterCarInfoListener Error");
        }
    }

    public void registerCarIFListener(ICarIFListener listener) {
        ICarInfoManager service = getServiceInterface();
        synchronized (this.mCarIFListenerHashMap) {
            if (this.mCarIFListenerHashMap.containsKey(listener)) {
                Log.d(TAG, "ICarIFListener, already registered listener=" + listener);
            } else {
                this.mCarIFListenerHashMap.put(listener, Integer.valueOf(1));
            }
        }
        if (service == null) {
            Log.e(TAG, "registerCarIFListener null");
            return;
        }
        try {
            service.registerCarIFListener(listener);
        } catch (RemoteException e) {
            Log.e(TAG, "registerCarIFListener Error");
        }
    }

    public void unRegisterCarIFListener(ICarIFListener listener) {
        ICarInfoManager service = getServiceInterface();
        synchronized (this.mCarIFListenerHashMap) {
            if (this.mCarIFListenerHashMap.containsKey(listener)) {
                Log.i(TAG, "remove mCarIFListenerHashMap: " + this.mCarIFListenerHashMap.get(listener));
                this.mCarIFListenerHashMap.remove(listener);
            }
        }
        if (service == null) {
            Log.e(TAG, "unRegisterCarIFListener null");
            return;
        }
        try {
            service.unRegisterCarIFListener(listener);
        } catch (RemoteException e) {
            Log.e(TAG, "unRegisterCarIFListener Error");
        }
    }

    public void registerCarIFBootListener(ICarIFBootListener listener) {
        ICarInfoManager service = getServiceInterface();
        synchronized (this.mCarIFBootListenerHashMap) {
            if (this.mCarIFBootListenerHashMap.containsKey(listener)) {
                Log.d(TAG, "ICarIFBootListener, already registered listener=" + listener);
            } else {
                this.mCarIFBootListenerHashMap.put(listener, Integer.valueOf(1));
            }
        }
        if (service == null) {
            Log.e(TAG, "registerCarIFBootListener null");
            return;
        }
        try {
            service.registerCarIFBootListener(listener);
        } catch (RemoteException e) {
            Log.e(TAG, "registerCarIFBootListener Error");
        }
    }

    public void unRegisterCarIFBootListener(ICarIFBootListener listener) {
        ICarInfoManager service = getServiceInterface();
        synchronized (this.mCarIFBootListenerHashMap) {
            if (this.mCarIFBootListenerHashMap.containsKey(listener)) {
                Log.i(TAG, "remove mCarIFBootListenerHashMap: " + this.mCarIFBootListenerHashMap.get(listener));
                this.mCarIFBootListenerHashMap.remove(listener);
            }
        }
        if (service == null) {
            Log.e(TAG, "unRegisterCarIFBootListener null");
            return;
        }
        try {
            service.unRegisterCarIFBootListener(listener);
        } catch (RemoteException e) {
            Log.e(TAG, "unRegisterCarIFBootListener Error");
        }
    }

    /* access modifiers changed from: private */
    public synchronized ICarInfoManager getServiceInterface() {
        ICarInfoManager iCarInfoManager = null;
        synchronized (this) {
            if (this.mService == null) {
                this.mService = Stub.asInterface(reflectBinder());
                if (this.mService == null) {
                    Log.e(TAG, "getServiceInterface, failed to obtain the ICarInfoManager.");
                } else {
                    try {
                        this.mService.asBinder().linkToDeath(new CarInfoServiceDeathRecipient(this.mService), 0);
                    } catch (RemoteException e) {
                        Log.e(TAG, "getServiceInterface, failed to link to death.");
                        clearService();
                    }
                }
            }
            iCarInfoManager = this.mService;
        }
        return iCarInfoManager;
    }

    /* access modifiers changed from: private */
    public void clearService() {
        synchronized (this) {
            this.mService = null;
            Log.e(TAG, "clearService, try re-initializing after 500 ms.");
            this.mHandler.postDelayed(this.mReInitRunnable, 500);
        }
    }

    /* access modifiers changed from: private */
    public void reRegisterListener(ICarInfoManager service) {
        if (service == null) {
            Log.e(TAG, "reRegisterListener() : Service is null");
            return;
        }
        synchronized (this.mRegulationListenerHashMap) {
            for (Entry<ICarInfoListener, Integer> entry : this.mRegulationListenerHashMap.entrySet()) {
                ICarInfoListener listen = (ICarInfoListener) entry.getKey();
                Log.i(TAG, "ICarInfoListener register : " + listen);
                try {
                    service.registerCarInfoListener(listen);
                } catch (RemoteException e) {
                    Log.e(TAG, "getServiceInterface, registerCarInfoListener is Failed.");
                    return;
                }
            }
        }
        synchronized (this.mCarIFListenerHashMap) {
            for (Entry<ICarIFListener, Integer> entry2 : this.mCarIFListenerHashMap.entrySet()) {
                ICarIFListener listen2 = (ICarIFListener) entry2.getKey();
                Log.i(TAG, "ICarIFListener register : " + listen2);
                try {
                    service.registerCarIFListener(listen2);
                } catch (RemoteException e2) {
                    Log.e(TAG, "getServiceInterface, registerCarIFListener is Failed.");
                    return;
                }
            }
        }
        synchronized (this.mCarIFBootListenerHashMap) {
            for (Entry<ICarIFBootListener, Integer> entry3 : this.mCarIFBootListenerHashMap.entrySet()) {
                ICarIFBootListener listen3 = (ICarIFBootListener) entry3.getKey();
                Log.i(TAG, "ICarIFBootListener register : " + listen3);
                try {
                    service.registerCarIFBootListener(listen3);
                } catch (RemoteException e3) {
                    Log.e(TAG, "getServiceInterface, registerCarIFBootListener is Failed.");
                    return;
                }
            }
        }
    }
}
