package com.lge.ivi.greencar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.IBinder.DeathRecipient;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.greencar.IGreenCar.Stub;
import com.lge.ivi.message.AskBootingType;
import com.lge.ivi.message.CanCluP05.CluOdometer;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map.Entry;

public class GreenCarManager {
    private static boolean DBG = false;
    public static final String SERVICE_NAME = "com.lge.ivi.greencar.GreenCarManager";
    private static final String TAG = "KiaCatGreenCarManager";
    private static GreenCarManager sInstance = null;
    private HashMap<IBatteryChargeListener, Integer> mBatteryChargeListener = new HashMap<>();
    private HashMap<IBatteryLevelListener, Integer> mBatteryLevelListener = new HashMap<>();
    private HashMap<IChargeReadyListener, Integer> mChargeReadyListener = new HashMap<>();
    private HashMap<IChargeReservationListener, Integer> mChargeReservationListener = new HashMap<>();
    private HashMap<IEVEcoInterfaceListener, Integer> mEVEcoInterfaceListener = new HashMap<>();
    private HashMap<IEVEcoVCUInvalidStatusListener, Integer> mEVEcoVCUInvalidStatusListener = new HashMap<>();
    private HashMap<IEVPowerDisplayListener, Integer> mEVPowerDisplayListener = new HashMap<>();
    private HashMap<IEVScanDisplayListener, Integer> mEVScanDisplayListener = new HashMap<>();
    private HashMap<IEcoLevelListener, Integer> mEcoLevelListener = new HashMap<>();
    private HashMap<IEnergyFlowListener, Integer> mEnergyFlowListener = new HashMap<>();
    private HashMap<IFuelEconomyListener, Integer> mFuelEconomyListener = new HashMap<>();
    private HashMap<IGreenCarCanCluP02Listener, Integer> mGreenCarCanCluP02Listener = new HashMap<>();
    private HashMap<IGreenCarCanCluPe00Listener, Integer> mGreenCarCanCluPe00Listener = new HashMap<>();
    private HashMap<IGreenCarGwEvP02Listener, Integer> mGreenCarGwEvP02Listener = new HashMap<>();
    private HashMap<IGreenCarGwEvP06ExtraListener, Integer> mGreenCarGwEvP06ExtraListener = new HashMap<>();
    private HashMap<IGreenCarGwEvP06Listener, Integer> mGreenCarGwEvP06Listener = new HashMap<>();
    private HashMap<IGreenCarGwEvP07Listener, Integer> mGreenCarGwEvP07Listener = new HashMap<>();
    private HashMap<IGreenCarGwEvP08Listener, Integer> mGreenCarGwEvP08Listener = new HashMap<>();
    private HashMap<IGreenCarGwEvP09Listener, Integer> mGreenCarGwEvP09Listener = new HashMap<>();
    private HashMap<IGreenCarGwEvP10Listener, Integer> mGreenCarGwEvP10Listener = new HashMap<>();
    private HashMap<IGreenCarGwEvP11Listener, Integer> mGreenCarGwEvP11Listener = new HashMap<>();
    private HashMap<IGreenCarIVIMessageListener, Integer> mGreenCarIVIMessageListener = new HashMap<>();
    /* access modifiers changed from: private */
    public Handler mHandler;
    private HashMap<IOdometryListener, Integer> mOdometryListener = new HashMap<>();
    /* access modifiers changed from: private */
    public Runnable mReInitRunnable = new Runnable() {
        public void run() {
            IGreenCar service = GreenCarManager.this.getServiceInterface();
            if (service == null) {
                Log.e(GreenCarManager.TAG, "Failed to re-initialize. retry it after 500 ms.");
                GreenCarManager.this.mHandler.postDelayed(GreenCarManager.this.mReInitRunnable, 500);
                return;
            }
            Log.i(GreenCarManager.TAG, "mReInitRunnable got service, call reRegisterListener()");
            GreenCarManager.this.reRegisterListener(service);
        }
    };
    private IGreenCar mService;

    private class GreenServiceDeathRecipient implements DeathRecipient {
        private final IGreenCar iGreenCarService;

        public GreenServiceDeathRecipient(IGreenCar service) {
            this.iGreenCarService = service;
        }

        public void binderDied() {
            Log.e(GreenCarManager.TAG, "binderDied...  will be reStarted..");
            this.iGreenCarService.asBinder().unlinkToDeath(this, 0);
            GreenCarManager.this.reStartService();
        }
    }

    public GreenCarManager() {
        Looper looper = Looper.myLooper();
        if (looper == null) {
            looper = Looper.getMainLooper();
        }
        if (looper != null) {
            this.mHandler = new Handler(looper);
        }
        getServiceInterface();
    }

    public static GreenCarManager getInstance(Context ctx) {
        if (sInstance == null) {
            sInstance = new GreenCarManager();
        }
        return sInstance;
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
    public synchronized IGreenCar getServiceInterface() {
        IGreenCar iGreenCar = null;
        synchronized (this) {
            if (this.mService == null) {
                this.mService = Stub.asInterface(reflectBinder());
                if (this.mService == null) {
                    Log.e(TAG, "getServiceInterface, failed to obtain the IGreenCarService.");
                } else {
                    try {
                        this.mService.asBinder().linkToDeath(new GreenServiceDeathRecipient(this.mService), 0);
                        if (this.mHandler != null) {
                            this.mHandler.removeCallbacks(this.mReInitRunnable);
                        }
                    } catch (RemoteException e) {
                        Log.e(TAG, "getServiceInterface, failed to link to death.", e);
                        reStartService();
                    }
                }
            }
            iGreenCar = this.mService;
        }
        return iGreenCar;
    }

    /* access modifiers changed from: private */
    public void reStartService() {
        synchronized (this) {
            this.mService = null;
        }
        if (this.mHandler == null) {
            Log.e(TAG, "clearService, has no handlers.");
            return;
        }
        Log.i(TAG, "clearService, try re-initializing after 500 ms.");
        this.mHandler.removeCallbacks(this.mReInitRunnable);
        this.mHandler.postDelayed(this.mReInitRunnable, 500);
    }

    /* access modifiers changed from: private */
    public void reRegisterListener(IGreenCar service) {
        if (service == null) {
            Log.e(TAG, "reRegisterListener() : Service is null !!!!");
            return;
        }
        synchronized (this.mEcoLevelListener) {
            for (Entry<IEcoLevelListener, Integer> entry : this.mEcoLevelListener.entrySet()) {
                IEcoLevelListener l = (IEcoLevelListener) entry.getKey();
                Log.i(TAG, "IEcoLevelListener register : " + l);
                try {
                    service.registerEcoLevelListener(l);
                } catch (RemoteException e) {
                    Log.e(TAG, "getServiceInterface, registerEcoLevelListener is Failed.", e);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mBatteryLevelListener) {
            for (Entry<IBatteryLevelListener, Integer> entry2 : this.mBatteryLevelListener.entrySet()) {
                IBatteryLevelListener l2 = (IBatteryLevelListener) entry2.getKey();
                Log.i(TAG, "IBatteryLevelListener register : " + l2);
                try {
                    service.registerBatteryLevelListener(l2);
                } catch (RemoteException e2) {
                    Log.e(TAG, "getServiceInterface, registerBatteryLevelListener is Failed.", e2);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mEnergyFlowListener) {
            for (Entry<IEnergyFlowListener, Integer> entry3 : this.mEnergyFlowListener.entrySet()) {
                IEnergyFlowListener l3 = (IEnergyFlowListener) entry3.getKey();
                Log.i(TAG, "IEnergyFlowListener register : " + l3);
                try {
                    service.registerEnergyFlowListener(l3);
                } catch (RemoteException e3) {
                    Log.e(TAG, "getServiceInterface, registerEnergyFlowListener is Failed.", e3);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mFuelEconomyListener) {
            for (Entry<IFuelEconomyListener, Integer> entry4 : this.mFuelEconomyListener.entrySet()) {
                IFuelEconomyListener l4 = (IFuelEconomyListener) entry4.getKey();
                Log.i(TAG, "IFuelEconomyListener register : " + l4);
                try {
                    service.registerFuelEconomyListener(l4);
                } catch (RemoteException e4) {
                    Log.e(TAG, "getServiceInterface, registerFuelEconomyListener is Failed.", e4);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mChargeReservationListener) {
            for (Entry<IChargeReservationListener, Integer> entry5 : this.mChargeReservationListener.entrySet()) {
                IChargeReservationListener l5 = (IChargeReservationListener) entry5.getKey();
                Log.i(TAG, "IChargeReservationListener register : " + l5);
                try {
                    service.registerChargeReservationListener(l5);
                } catch (RemoteException e5) {
                    Log.e(TAG, "getServiceInterface, registerChargeReservationListener is Failed.", e5);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mChargeReadyListener) {
            for (Entry<IChargeReadyListener, Integer> entry6 : this.mChargeReadyListener.entrySet()) {
                IChargeReadyListener l6 = (IChargeReadyListener) entry6.getKey();
                Log.i(TAG, "IChargeReadyListener register : " + l6);
                try {
                    service.registerChargeReadyListener(l6);
                } catch (RemoteException e6) {
                    Log.e(TAG, "getServiceInterface, registerChargeReadyListener is Failed.", e6);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mOdometryListener) {
            for (Entry<IOdometryListener, Integer> entry7 : this.mOdometryListener.entrySet()) {
                IOdometryListener l7 = (IOdometryListener) entry7.getKey();
                Log.i(TAG, "IOdometryListener register : " + l7);
                try {
                    service.registerOdometryListener(l7);
                } catch (RemoteException e7) {
                    Log.e(TAG, "getServiceInterface, registerOdometryListener is Failed.", e7);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mBatteryChargeListener) {
            for (Entry<IBatteryChargeListener, Integer> entry8 : this.mBatteryChargeListener.entrySet()) {
                IBatteryChargeListener l8 = (IBatteryChargeListener) entry8.getKey();
                Log.i(TAG, "IBatteryChargeListener register : " + l8);
                try {
                    service.registerBatteryChargeListener(l8);
                } catch (RemoteException e8) {
                    Log.e(TAG, "getServiceInterface, registerBatteryChargeListener is Failed.", e8);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mEVScanDisplayListener) {
            for (Entry<IEVScanDisplayListener, Integer> entry9 : this.mEVScanDisplayListener.entrySet()) {
                IEVScanDisplayListener l9 = (IEVScanDisplayListener) entry9.getKey();
                Log.i(TAG, "IEVScanDisplayListener register : " + l9);
                try {
                    service.registerEVScanDisplayListener(l9);
                } catch (RemoteException e9) {
                    Log.e(TAG, "getServiceInterface, registerEVScanDisplayListener is Failed.", e9);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mEVEcoInterfaceListener) {
            for (Entry<IEVEcoInterfaceListener, Integer> entry10 : this.mEVEcoInterfaceListener.entrySet()) {
                IEVEcoInterfaceListener l10 = (IEVEcoInterfaceListener) entry10.getKey();
                Log.i(TAG, "IEVEcoInterfaceListener register : " + l10);
                try {
                    service.registerEVEcoInterfaceListener(l10);
                } catch (RemoteException e10) {
                    Log.e(TAG, "getServiceInterface, registerEVEcoInterfaceListener is Failed.", e10);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mEVPowerDisplayListener) {
            for (Entry<IEVPowerDisplayListener, Integer> entry11 : this.mEVPowerDisplayListener.entrySet()) {
                IEVPowerDisplayListener l11 = (IEVPowerDisplayListener) entry11.getKey();
                Log.i(TAG, "IEVPowerDisplayListener register : " + l11);
                try {
                    service.registerEVPowerDisplayListener(l11);
                } catch (RemoteException e11) {
                    Log.e(TAG, "getServiceInterface, registerEVPowerDisplayListene is Failed.", e11);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mGreenCarCanCluP02Listener) {
            for (Entry<IGreenCarCanCluP02Listener, Integer> entry12 : this.mGreenCarCanCluP02Listener.entrySet()) {
                IGreenCarCanCluP02Listener l12 = (IGreenCarCanCluP02Listener) entry12.getKey();
                Log.i(TAG, "IGreenCarGreenCarCanCluP02Listener register : " + l12);
                try {
                    service.registerGreenCarCanCluP02Listener(l12);
                } catch (RemoteException e12) {
                    Log.e(TAG, "getServiceInterface, registerGreenCarCanCluP02Listene is Failed.", e12);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mGreenCarCanCluPe00Listener) {
            for (Entry<IGreenCarCanCluPe00Listener, Integer> entry13 : this.mGreenCarCanCluPe00Listener.entrySet()) {
                IGreenCarCanCluPe00Listener l13 = (IGreenCarCanCluPe00Listener) entry13.getKey();
                Log.i(TAG, "IGreenCarCanCluPe00Listener register : " + l13);
                try {
                    service.registerGreenCarCanCluPe00Listener(l13);
                } catch (RemoteException e13) {
                    Log.e(TAG, "getServiceInterface, registerGreenCarCanCluPe00Listene is Failed.", e13);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mGreenCarGwEvP02Listener) {
            for (Entry<IGreenCarGwEvP02Listener, Integer> entry14 : this.mGreenCarGwEvP02Listener.entrySet()) {
                IGreenCarGwEvP02Listener l14 = (IGreenCarGwEvP02Listener) entry14.getKey();
                Log.i(TAG, "IGreenCarGwEvP02Listener register : " + l14);
                try {
                    service.registerGreenCarGwEvP02Listener(l14);
                } catch (RemoteException e14) {
                    Log.e(TAG, "getServiceInterface, registerGreenCarGwEvP02Listener is Failed.", e14);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mGreenCarGwEvP06Listener) {
            for (Entry<IGreenCarGwEvP06Listener, Integer> entry15 : this.mGreenCarGwEvP06Listener.entrySet()) {
                IGreenCarGwEvP06Listener l15 = (IGreenCarGwEvP06Listener) entry15.getKey();
                Log.i(TAG, "IGreenCarGwEvP06Listener register : " + l15);
                try {
                    service.registerGreenCarGwEvP06Listener(l15);
                } catch (RemoteException e15) {
                    Log.e(TAG, "getServiceInterface, registerGreenCarGwEvP06Listener is Failed.", e15);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mGreenCarGwEvP06ExtraListener) {
            for (Entry<IGreenCarGwEvP06ExtraListener, Integer> entry16 : this.mGreenCarGwEvP06ExtraListener.entrySet()) {
                IGreenCarGwEvP06ExtraListener l16 = (IGreenCarGwEvP06ExtraListener) entry16.getKey();
                Log.i(TAG, "IGreenCarGwEvP06ExtraListener register : " + l16);
                try {
                    service.registerGreenCarGwEvP06ExtraListener(l16);
                } catch (RemoteException e16) {
                    Log.e(TAG, "getServiceInterface, registerGreenCarGwEvP06ExtraListener is Failed.", e16);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mGreenCarGwEvP07Listener) {
            for (Entry<IGreenCarGwEvP07Listener, Integer> entry17 : this.mGreenCarGwEvP07Listener.entrySet()) {
                IGreenCarGwEvP07Listener l17 = (IGreenCarGwEvP07Listener) entry17.getKey();
                Log.i(TAG, "IGreenCarGwEvP07Listener register : " + l17);
                try {
                    service.registerGreenCarGwEvP07Listener(l17);
                } catch (RemoteException e17) {
                    Log.e(TAG, "getServiceInterface, registerGreenCarGwEvP07Listener is Failed.", e17);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mGreenCarGwEvP08Listener) {
            for (Entry<IGreenCarGwEvP08Listener, Integer> entry18 : this.mGreenCarGwEvP08Listener.entrySet()) {
                IGreenCarGwEvP08Listener l18 = (IGreenCarGwEvP08Listener) entry18.getKey();
                Log.i(TAG, "IGreenCarGwEvP08Listener register : " + l18);
                try {
                    service.registerGreenCarGwEvP08Listener(l18);
                } catch (RemoteException e18) {
                    Log.e(TAG, "getServiceInterface, registerGreenCarGwEvP08Listener is Failed.", e18);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mGreenCarGwEvP09Listener) {
            for (Entry<IGreenCarGwEvP09Listener, Integer> entry19 : this.mGreenCarGwEvP09Listener.entrySet()) {
                IGreenCarGwEvP09Listener l19 = (IGreenCarGwEvP09Listener) entry19.getKey();
                Log.i(TAG, "IGreenCarGwEvP09Listener register : " + l19);
                try {
                    service.registerGreenCarGwEvP09Listener(l19);
                } catch (RemoteException e19) {
                    Log.e(TAG, "getServiceInterface, registerGreenCarGwEvP09Listener is Failed.", e19);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mGreenCarGwEvP10Listener) {
            for (Entry<IGreenCarGwEvP10Listener, Integer> entry20 : this.mGreenCarGwEvP10Listener.entrySet()) {
                IGreenCarGwEvP10Listener l20 = (IGreenCarGwEvP10Listener) entry20.getKey();
                Log.i(TAG, "IGreenCarGwEvP10Listener register : " + l20);
                try {
                    service.registerGreenCarGwEvP10Listener(l20);
                } catch (RemoteException e20) {
                    Log.e(TAG, "getServiceInterface, registerGreenCarGwEvP10Listener is Failed.", e20);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mGreenCarGwEvP11Listener) {
            for (Entry<IGreenCarGwEvP11Listener, Integer> entry21 : this.mGreenCarGwEvP11Listener.entrySet()) {
                IGreenCarGwEvP11Listener l21 = (IGreenCarGwEvP11Listener) entry21.getKey();
                Log.i(TAG, "IGreenCarGwEvP11Listener register : " + l21);
                try {
                    service.registerGreenCarGwEvP11Listener(l21);
                } catch (RemoteException e21) {
                    Log.e(TAG, "getServiceInterface, registerGreenCarGwEvP11Listener is Failed.", e21);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mGreenCarIVIMessageListener) {
            for (Entry<IGreenCarIVIMessageListener, Integer> entry22 : this.mGreenCarIVIMessageListener.entrySet()) {
                IGreenCarIVIMessageListener l22 = (IGreenCarIVIMessageListener) entry22.getKey();
                Log.i(TAG, "IGreenCarIVIMessageListener register : " + l22);
                try {
                    service.registerGreenCarIVIMessageListener(l22);
                } catch (RemoteException e22) {
                    Log.e(TAG, "getServiceInterface, registerGreenCarIVIMessageListener is Failed.", e22);
                    reStartService();
                    return;
                }
            }
        }
        synchronized (this.mEVEcoVCUInvalidStatusListener) {
            for (Entry<IEVEcoVCUInvalidStatusListener, Integer> entry23 : this.mEVEcoVCUInvalidStatusListener.entrySet()) {
                IEVEcoVCUInvalidStatusListener l23 = (IEVEcoVCUInvalidStatusListener) entry23.getKey();
                Log.i(TAG, "IEVEcoVCUInvalidStatusListener register : " + l23);
                try {
                    service.registerEVEcoVCUInvalidStatusListener(l23);
                } catch (RemoteException e23) {
                    Log.e(TAG, "getServiceInterface, registerEVEcoVCUInvalidStatusListener is Failed.", e23);
                    reStartService();
                    return;
                }
            }
        }
    }

    /**
     * Always 10 so far..
     */
    public AskBootingType.BootingTypeEnum getBootingType() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getBootingType");
            }
            if (service != null) {
                int type = service.getBootingType();
                return AskBootingType.BootingTypeEnum.fromInt(type);
            }
            return AskBootingType.BootingTypeEnum.UNKNOWN;
        } catch (RemoteException e) {
            Log.e(TAG, "getBootingType Error");
            reStartService();
            return AskBootingType.BootingTypeEnum.FAILURE;
        }
    }

    public void dismissPopup() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "dismissPopup");
            }
            if (service != null) {
                service.dismissPopup();
            }
        } catch (RemoteException e) {
            Log.e(TAG, "dismissPopup Error");
            reStartService();
        }
    }

    public int getCurrentEcoLevel() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCurrentEcoLevel");
            }
            if (service != null) {
                return service.getCurrentEcoLevel();
            }
            return 15;
        } catch (RemoteException e) {
            Log.e(TAG, "getCurrentEcoLevel Error");
            reStartService();
            return 15;
        }
    }

    public int getBatteryLevel() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getBatteryLevel");
            }
            if (service != null) {
                return service.getBatteryLevel();
            }
            return 31;
        } catch (RemoteException e) {
            Log.e(TAG, "getBatteryLevel Error");
            reStartService();
            return 31;
        }
    }

    public int getCurrentEnergyFlow() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCurrentEnergyFlow");
            }
            if (service != null) {
                return service.getCurrentEnergyFlow();
            }
            return 15;
        } catch (RemoteException e) {
            Log.e(TAG, "getCurrentEnergyFlow Error");
            reStartService();
            return 15;
        }
    }

    public int getFuelConsumptionType() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getFuelConsumptionType");
            }
            if (service != null) {
                return service.getFuelConsumptionType();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getFuelConsumptionType Error");
            reStartService();
            return 0;
        }
    }

    public int getCfCluAvgFclDrvInfoReset() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfCluAvgFclDrvInfoReset");
            }
            if (service != null) {
                return service.getCfCluAvgFclDrvInfoReset();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfCluAvgFclDrvInfoReset Error");
            reStartService();
            return 0;
        }
    }

    public float getCfCluAvgFclDrvInfo() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfCluAvgFclDrvInfo");
            }
            if (service != null) {
                return service.getCfCluAvgFclDrvInfo();
            }
            return 0.0f;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfCluAvgFclDrvInfo Error");
            reStartService();
            return 0.0f;
        }
    }

    public float getAverageFuelEfficiency() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getAverageFuelEfficiency");
            }
            if (service != null) {
                return service.getAverageFuelEfficiency();
            }
            return 0.0f;
        } catch (RemoteException e) {
            Log.e(TAG, "getAverageFuelEfficiency Error");
            reStartService();
            return 0.0f;
        }
    }

    public float getUsedFuelEfficiency() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getUsedFuelEfficiency");
            }
            if (service != null) {
                return service.getUsedFuelEfficiency();
            }
            return 0.0f;
        } catch (RemoteException e) {
            Log.e(TAG, "getUsedFuelEfficiency Error");
            reStartService();
            return 0.0f;
        }
    }

    public float getUsedEelctricMotor() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
            }
            if (service != null) {
                return service.getUsedEelctricMotor();
            }
            return 0.0f;
        } catch (RemoteException e) {
            Log.e(TAG, "getUsedEelctricMotor Error");
            reStartService();
            return 0.0f;
        }
    }

    public float getGraphFuelEfficiency() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getGraphFuelEfficiency");
            }
            if (service != null) {
                return service.getGraphFuelEfficiency();
            }
            return 0.0f;
        } catch (RemoteException e) {
            Log.e(TAG, "getGraphFuelEfficiency Error");
            reStartService();
            return 0.0f;
        }
    }

    public float getGraphEelctricMotor() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getGraphEelctricMotor");
            }
            if (service != null) {
                return service.getGraphEelctricMotor();
            }
            return 0.0f;
        } catch (RemoteException e) {
            Log.e(TAG, "getGraphEelctricMotor Error");
            reStartService();
            return 0.0f;
        }
    }

    public void sendGraphresetResult(int param1) {
        IGreenCar service = getServiceInterface();
        Log.i(TAG, "sendGraphresetResult(), param1 : " + param1);
        try {
            if (DBG) {
                Log.d(TAG, "sendGraphresetResult");
            }
            if (service != null) {
                service.sendGraphresetResult(param1);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendGraphresetResult Error");
            reStartService();
        }
    }

    public int getProgCharSet1StartMin() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgCharSet1StartMin");
            }
            if (service != null) {
                return service.getProgCharSet1StartMin();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgCharSet1StartMin Error");
            reStartService();
            return 0;
        }
    }

    public int getProgCharSet1StartHour() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgCharSet1StartHour");
            }
            if (service != null) {
                return service.getProgCharSet1StartHour();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgCharSet1StartHour Error");
            reStartService();
            return 0;
        }
    }

    public int getProgCharSet1StopMin() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgCharSet1StopMin");
            }
            if (service != null) {
                return service.getProgCharSet1StopMin();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgCharSet1StopMin Error");
            reStartService();
            return 0;
        }
    }

    public int getProgCharSet1StopHour() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgCharSet1StopHour");
            }
            if (service != null) {
                return service.getProgCharSet1StopHour();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgCharSet1StopHour Error");
            reStartService();
            return 0;
        }
    }

    public int getProgCharSet1StopData() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgCharSet1StopData");
            }
            if (service != null) {
                return service.getProgCharSet1StopData();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgCharSet1StopData Error");
            reStartService();
            return 0;
        }
    }

    public int getProgCharSet1StopOpt() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgCharSet1StopOpt");
            }
            if (service != null) {
                return service.getProgCharSet1StopOpt();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgCharSet1StopOpt Error");
            reStartService();
            return 0;
        }
    }

    public int getProgCharSet4() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgCharSet4");
            }
            if (service != null) {
                return service.getProgCharSet4();
            }
            return 15;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgCharSet4 Error");
            reStartService();
            return 15;
        }
    }

    public int getProgCharSet4Mon() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgCharSet4Mon");
            }
            if (service != null) {
                return service.getProgCharSet4Mon();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgCharSet4Mon Error");
            reStartService();
            return 0;
        }
    }

    public int[] getProgCharSet1Week() {
        IGreenCar service = getServiceInterface();
        int[] Error = {0, 0, 0, 0, 0, 0, 0};
        try {
            if (DBG) {
                Log.d(TAG, "getProgCharSet1Week");
            }
            if (service != null) {
                return service.getProgCharSet1Week();
            }
            return Error;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgCharSet1Week Error");
            reStartService();
            return Error;
        }
    }

    public int getProgCharSet1() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgCharSet1");
            }
            if (service != null) {
                return service.getProgCharSet1();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgCharSet1 Error");
            reStartService();
            return 0;
        }
    }

    public int getProgCharSet1Mode() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgCharSet1Mode");
            }
            if (service != null) {
                return service.getProgCharSet1Mode();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgCharSet1Mode Error");
            reStartService();
            return 0;
        }
    }

    public int[] getProgConSet1Week() {
        IGreenCar service = getServiceInterface();
        int[] Error = {0, 0, 0, 0, 0, 0, 0};
        try {
            if (DBG) {
                Log.d(TAG, "getProgConSet1Week");
            }
            if (service != null) {
                return service.getProgConSet1Week();
            }
            return Error;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgConSet1Week Error");
            reStartService();
            return Error;
        }
    }

    public int getProgConSet1() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgConSet1");
            }
            if (service != null) {
                return service.getProgConSet1();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgConSet1 Error");
            reStartService();
            return 0;
        }
    }

    public int getProgConSet1StartMin() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgConSet1");
            }
            if (service != null) {
                return service.getProgConSet1StartMin();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgConSet1 Error");
            reStartService();
            return 0;
        }
    }

    public int getProgConSet1StartHour() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgConSet1");
            }
            if (service != null) {
                return service.getProgConSet1StartHour();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgConSet1 Error");
            reStartService();
            return 0;
        }
    }

    public int getTmuTempMd1() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgConSet1");
            }
            if (service != null) {
                return service.getTmuTempMd1();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgConSet1 Error");
            reStartService();
            return 0;
        }
    }

    public int getTmuDefrostCtr1() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgConSet1");
            }
            if (service != null) {
                return service.getTmuDefrostCtr1();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgConSet1 Error");
            reStartService();
            return 0;
        }
    }

    public float getTmuTempSet1() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgConSet1");
            }
            if (service != null) {
                return service.getTmuTempSet1();
            }
            return 0.0f;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgConSet1 Error");
            reStartService();
            return 0.0f;
        }
    }

    public int[] getProgConSet2Week() {
        IGreenCar service = getServiceInterface();
        int[] Error = {0, 0, 0, 0, 0, 0, 0};
        try {
            if (DBG) {
                Log.d(TAG, "getProgConSet1Week");
            }
            if (service != null) {
                return service.getProgConSet2Week();
            }
            return Error;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgConSet1Week Error");
            reStartService();
            return Error;
        }
    }

    public int getProgConSet2() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgConSet1");
            }
            if (service != null) {
                return service.getProgConSet2();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgConSet1 Error");
            reStartService();
            return 0;
        }
    }

    public int getProgConSet2StartMin() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgConSet1");
            }
            if (service != null) {
                return service.getProgConSet2StartMin();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgConSet1 Error");
            reStartService();
            return 0;
        }
    }

    public int getProgConSet2StartHour() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgConSet1");
            }
            if (service != null) {
                return service.getProgConSet2StartHour();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgConSet1 Error");
            reStartService();
            return 0;
        }
    }

    public int getTmuTempMd2() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getTmuTempMd2");
            }
            if (service != null) {
                return service.getTmuTempMd2();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuTempMd2 Error");
            reStartService();
            return 0;
        }
    }

    public int getTmuDefrostCtr2() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getTmuDefrostCtr2");
            }
            if (service != null) {
                return service.getTmuDefrostCtr2();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getTmuDefrostCtr2 Error");
            reStartService();
            return 0;
        }
    }

    public float getTmuTempSet2() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getProgConSet1");
            }
            if (service != null) {
                return service.getTmuTempSet2();
            }
            return 0.0f;
        } catch (RemoteException e) {
            Log.e(TAG, "getProgConSet1 Error");
            reStartService();
            return 0.0f;
        }
    }

    public int getEVProgCharSet1StartMin() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet1StartMin");
            }
            if (service != null) {
                return service.getEVProgCharSet1StartMin();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet1StartMin Error");
            reStartService();
            return 0;
        }
    }

    public int getEVProgCharSet1StartHour() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet1StartHour");
            }
            if (service != null) {
                return service.getEVProgCharSet1StartHour();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet1StartHour Error");
            reStartService();
            return 0;
        }
    }

    public int getEVProgCharSet1StopMin() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet1StopMin");
            }
            if (service != null) {
                return service.getEVProgCharSet1StopMin();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet1StopMin Error");
            reStartService();
            return 0;
        }
    }

    public int getEVProgCharSet1StopHour() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet1StopHour");
            }
            if (service != null) {
                return service.getEVProgCharSet1StopHour();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet1StopHour Error");
            reStartService();
            return 0;
        }
    }

    public int getEVProgCharSet1StopData() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet1StopData");
            }
            if (service != null) {
                return service.getEVProgCharSet1StopData();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet1StopData Error");
            reStartService();
            return 0;
        }
    }

    public int getEVProgCharSet1StopOpt() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet1StopOpt");
            }
            if (service != null) {
                return service.getEVProgCharSet1StopOpt();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet1StopOpt Error");
            reStartService();
            return 0;
        }
    }

    public int[] getEVProgCharSet1Week() {
        IGreenCar service = getServiceInterface();
        int[] Error = {0, 0, 0, 0, 0, 0, 0};
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet1Week");
            }
            if (service != null) {
                return service.getEVProgCharSet1Week();
            }
            return Error;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet1Week Error");
            reStartService();
            return Error;
        }
    }

    public int getEVProgCharSet1() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet1");
            }
            if (service != null) {
                return service.getEVProgCharSet1();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet1 Error");
            reStartService();
            return 0;
        }
    }

    public int getEVProgCharSet2StartMin() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet2StartMin");
            }
            if (service != null) {
                return service.getEVProgCharSet2StartMin();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet2StartMin Error");
            reStartService();
            return 0;
        }
    }

    public int getEVProgCharSet2StartHour() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet2StartHour");
            }
            if (service != null) {
                return service.getEVProgCharSet2StartHour();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet2StartHour Error");
            reStartService();
            return 0;
        }
    }

    public int getEVProgCharSet2StopMin() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet2StopMin");
            }
            if (service != null) {
                return service.getEVProgCharSet2StopMin();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet2StopMin Error");
            reStartService();
            return 0;
        }
    }

    public int getEVProgCharSet2StopHour() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet2StopHour");
            }
            if (service != null) {
                return service.getEVProgCharSet2StopHour();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet2StopHour Error");
            reStartService();
            return 0;
        }
    }

    public int getEVProgCharSet2StopData() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet2StopData");
            }
            if (service != null) {
                return service.getEVProgCharSet2StopData();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet2StopData Error");
            reStartService();
            return 0;
        }
    }

    public int getEVProgCharSet2StopOpt() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet2StopOpt");
            }
            if (service != null) {
                return service.getEVProgCharSet2StopOpt();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet2StopOpt Error");
            reStartService();
            return 0;
        }
    }

    public int[] getEVProgCharSet2Week() {
        IGreenCar service = getServiceInterface();
        int[] Error = {0, 0, 0, 0, 0, 0, 0};
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet2Week");
            }
            if (service != null) {
                return service.getEVProgCharSet2Week();
            }
            return Error;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet2Week Error");
            reStartService();
            return Error;
        }
    }

    public int getEVProgCharSet2() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVProgCharSet2");
            }
            if (service != null) {
                return service.getEVProgCharSet2();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVProgCharSet2 Error");
            reStartService();
            return 0;
        }
    }

    public int getHcuRdy() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHcuRdy");
            }
            if (service != null) {
                return service.getHcuRdy();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHcuRdy Error");
            reStartService();
            return 0;
        }
    }

    public int getCfHcuRdy() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfHcuRdy");
            }
            if (service != null) {
                return service.getHcuRdy();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfHcuRdy Error");
            reStartService();
            return 0;
        }
    }

    public int getCfHcuHevRdy() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfHcuHevRdy");
            }
            if (service != null) {
                return service.getCfHcuHevRdy();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfHcuHevRdy Error");
            reStartService();
            return 0;
        }
    }

    public int getEVOdometry() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVOdometry");
            }
            if (service != null) {
                return service.getEVOdometry();
            }
            return 511;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVOdometry Error");
            reStartService();
            return 511;
        }
    }

    public int getGasOdometry() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getGasOdometry");
            }
            if (service != null) {
                return service.getGasOdometry();
            }
            return 1023;
        } catch (RemoteException e) {
            Log.e(TAG, "getGasOdometry Error");
            reStartService();
            return 1023;
        }
    }

    public int getTotalOdometry() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getTotalOdometry");
            }
            if (service != null) {
                return service.getTotalOdometry();
            }
            return 2047;
        } catch (RemoteException e) {
            Log.e(TAG, "getTotalOdometry Error");
            reStartService();
            return 2047;
        }
    }

    public int getTripUnit() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getTripUnit");
            }
            if (service != null) {
                return service.getTripUnit();
            }
            return 3;
        } catch (RemoteException e) {
            Log.e(TAG, "getTripUnit Error");
            reStartService();
            return 3;
        }
    }

    public int getCluOdometer() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCluOdometer");
            }
            if (service != null) {
                return service.getCluOdometer();
            }
            return CluOdometer.ERROR;
        } catch (RemoteException e) {
            Log.e(TAG, "getCluOdometer Error");
            reStartService();
            return CluOdometer.ERROR;
        }
    }

    public int getCOdometer() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCOdometer");
            }
            if (service != null) {
                return service.getCOdometer();
            }
            return CluOdometer.ERROR;
        } catch (RemoteException e) {
            Log.e(TAG, "getCOdometer Error");
            reStartService();
            return CluOdometer.ERROR;
        }
    }

    public int getCluTripUnit() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCluTripUnit");
            }
            if (service != null) {
                return service.getCluTripUnit();
            }
            return 3;
        } catch (RemoteException e) {
            Log.e(TAG, "getCluTripUnit Error");
            reStartService();
            return 3;
        }
    }

    public int getBatteryChargePersent() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getBatteryChargePersent");
            }
            if (service != null) {
                return service.getBatteryChargePersent();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getBatteryChargePersent Error");
            reStartService();
            return 0;
        }
    }

    public int getBatteryChargeTime120V() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getBatteryChargeTime120V");
            }
            if (service != null) {
                return service.getBatteryChargeTime120V();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getBatteryChargeTime120V Error");
            reStartService();
            return 0;
        }
    }

    public int getBatteryChargeTime240V() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getBatteryChargeTime240V");
            }
            if (service != null) {
                return service.getBatteryChargeTime240V();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getBatteryChargeTime240V Error");
            reStartService();
            return 0;
        }
    }

    /**
     * Cable connected: 1, else 0.
     * See {@link #getStandardCharge()}  and {@link #getCfBmsFstCha()}
     */
    public int getChargeStatus() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getChargeStatus");
            }
            if (service != null) {
                return service.getChargeStatus();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getChargeStatus Error");
            reStartService();
            return 0;
        }
    }

    /**
     * If AC charging this is 1.
     */
    public int getStandardCharge() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getStandardCharge");
            }
            if (service != null) {
                return service.getStandardCharge();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getStandardCharge Error");
            reStartService();
            return 0;
        }
    }

    public int getStandardCharge120V() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getStandardCharge120V");
            }
            if (service != null) {
                return service.getStandardCharge120V();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getStandardCharge120V Error");
            reStartService();
            return 0;
        }
    }

    public int getChargeRemainedTimemin() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getChargeRemainedTimemin");
            }
            if (service != null) {
                return service.getChargeRemainedTimemin();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getChargeRemainedTimemin Error");
            reStartService();
            return 0;
        }
    }

    public int getCrBmsTgSocQcChg() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrBmsTgSocQcChg");
            }
            if (service != null) {
                return service.getCrBmsTgSocQcChg();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrBmsTgSocQcChg Error");
            reStartService();
            return 0;
        }
    }

    public int getCrBmsTgSocScChg() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrBmsTgSocScChg");
            }
            if (service != null) {
                return service.getCrBmsTgSocScChg();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrBmsTgSocScChg Error");
            reStartService();
            return 0;
        }
    }

    public int getCrVcuTgSocDteScChg() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrVcuTgSocDteScChg");
            }
            if (service != null) {
                return service.getCrVcuTgSocDteScChg();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrVcuTgSocDteScChg Error");
            reStartService();
            return 0;
        }
    }

    public int getCrVcuTgSocDteQcChg() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrVcuTgSocDteQcChg");
            }
            if (service != null) {
                return service.getCrVcuTgSocDteQcChg();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrVcuTgSocDteQcChg Error");
            reStartService();
            return 0;
        }
    }

    public int getDatcMainBlowerDisp() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getDatcMainBlowerDisp");
            }
            if (service != null) {
                return service.getDatcMainBlowerDisp();
            }
            return 15;
        } catch (RemoteException e) {
            Log.e(TAG, "getDatcMainBlowerDisp Error");
            reStartService();
            return 15;
        }
    }

    public int getReservedclimateState() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getReservedclimateState");
            }
            if (service != null) {
                return service.getReservedclimateState();
            }
            return 3;
        } catch (RemoteException e) {
            Log.e(TAG, "getReservedclimateState Error");
            reStartService();
            return 3;
        }
    }

    public int getDatcEvScnDisp() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getDatcEvScnDisp");
            }
            if (service != null) {
                return service.getDatcEvScnDisp();
            }
            return 3;
        } catch (RemoteException e) {
            Log.e(TAG, "getDatcEvScnDisp Error");
            reStartService();
            return 3;
        }
    }

    public int getCRDatcBatteryCompPwrConW() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCRDatcBatteryCompPwrConW");
            }
            if (service != null) {
                return service.getCRDatcBatteryCompPwrConW();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCRDatcBatteryCompPwrConW Error");
            reStartService();
            return 0;
        }
    }

    public int getCRDatcBatteryPowSumWh() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCRDatcBatteryPowSumWh");
            }
            if (service != null) {
                return service.getCRDatcBatteryPowSumWh();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCRDatcBatteryPowSumWh Error");
            reStartService();
            return 0;
        }
    }

    public int getEcoPotentialSport() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEcoPotentialSport");
            }
            if (service != null) {
                return service.getEcoPotentialSport();
            }
            return 255;
        } catch (RemoteException e) {
            Log.e(TAG, "getEcoPotentialSport Error");
            reStartService();
            return 255;
        }
    }

    public int getEcoPotentialNormal() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEcoPotentialNormal");
            }
            if (service != null) {
                return service.getEcoPotentialNormal();
            }
            return 255;
        } catch (RemoteException e) {
            Log.e(TAG, "getEcoPotentialNormal Error");
            reStartService();
            return 255;
        }
    }

    public int getEcoPotentialEco() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEcoPotentialEco");
            }
            if (service != null) {
                return service.getEcoPotentialEco();
            }
            return 255;
        } catch (RemoteException e) {
            Log.e(TAG, "getEcoPotentialEco Error");
            reStartService();
            return 255;
        }
    }

    public int getVehicleMaxSpeed() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getVehicleMaxSpeed");
            }
            if (service != null) {
                return service.getVehicleMaxSpeed();
            }
            return 255;
        } catch (RemoteException e) {
            Log.e(TAG, "getVehicleMaxSpeed Error");
            reStartService();
            return 255;
        }
    }

    public int getSpeedLimitStatu() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getSpeedLimitStatu");
            }
            if (service != null) {
                return service.getSpeedLimitStatu();
            }
            return 3;
        } catch (RemoteException e) {
            Log.e(TAG, "getSpeedLimitStatu Error");
            reStartService();
            return 3;
        }
    }

    public int getRegenLevelSport() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getRegenLevelSport");
            }
            if (service != null) {
                return service.getRegenLevelSport();
            }
            return 3;
        } catch (RemoteException e) {
            Log.e(TAG, "getRegenLevelSport Error");
            reStartService();
            return 3;
        }
    }

    public int getRegenLevelNormal() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getRegenLevelNormal");
            }
            if (service != null) {
                return service.getRegenLevelNormal();
            }
            return 3;
        } catch (RemoteException e) {
            Log.e(TAG, "getRegenLevelNormal Error");
            reStartService();
            return 3;
        }
    }

    public int getRegenLevelEco() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getRegenLevelEco");
            }
            if (service != null) {
                return service.getRegenLevelEco();
            }
            return 3;
        } catch (RemoteException e) {
            Log.e(TAG, "getRegenLevelEco Error");
            reStartService();
            return 3;
        }
    }

    public int getVCUInvalidStatus() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getVCUInvalidStatus");
            }
            if (service != null) {
                return service.getVCUInvalidStatus();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getVCUInvalidStatus Error");
            reStartService();
            return 0;
        }
    }

    public int getEVSportClimateLimitStatus() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVSportClimateLimitStatus");
            }
            if (service != null) {
                return service.getEVSportClimateLimitStatus();
            }
            return 3;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVSportClimateLimitStatus Error");
            reStartService();
            return 3;
        }
    }

    public int getEVNormalClimateLimitStatus() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVNormalClimateLimitStatus");
            }
            if (service != null) {
                return service.getEVNormalClimateLimitStatus();
            }
            return 3;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVNormalClimateLimitStatus Error");
            reStartService();
            return 3;
        }
    }

    public int getEVEcoClimateLimitStatus() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVEcoClimateLimitStatus");
            }
            if (service != null) {
                return service.getEVEcoClimateLimitStatus();
            }
            return 3;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVEcoClimateLimitStatus Error");
            reStartService();
            return 3;
        }
    }

    public int getEVSEFaultFlag() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVSEFaultFlag");
            }
            if (service != null) {
                return service.getEVSEFaultFlag();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVSEFaultFlag Error");
            reStartService();
            return 0;
        }
    }

    public int getCfVcuAvnDteCalc() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfVcuAvnDteCalc");
            }
            if (service != null) {
                return service.getCfVcuAvnDteCalc();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfVcuAvnDteCalc Error");
            reStartService();
            return 0;
        }
    }

    public int getCrVcuFatcCst() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrVcuFatcCst");
            }
            if (service != null) {
                return service.getCrVcuFatcCst();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrVcuFatcCst Error");
            reStartService();
            return 0;
        }
    }

    public int getCfVcuAirconCtr() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfVcuAirconCtr");
            }
            if (service != null) {
                return service.getCfVcuAirconCtr();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfVcuAirconCtr Error");
            reStartService();
            return 0;
        }
    }

    public int getDriveMode() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getDriveMode");
            }
            if (service != null) {
                return service.getDriveMode();
            }
            return 3;
        } catch (RemoteException e) {
            Log.e(TAG, "getDriveMode Error");
            reStartService();
            return 3;
        }
    }

    public int getCrVcuDistEmptyKm() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrVcuDistEmptyKm");
            }
            if (service != null) {
                return service.getCrVcuDistEmptyKm();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrVcuDistEmptyKm Error");
            reStartService();
            return 0;
        }
    }

    public int getCfVcuDteOff() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfVcuDteOff");
            }
            if (service != null) {
                return service.getCfVcuDteOff();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfVcuDteOff Error");
            reStartService();
            return 0;
        }
    }

    /**
     * If we are quick charging this is 1.
     */
    public int getCfBmsFstCha() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfBmsFstCha");
            }
            if (service != null) {
                return service.getCfBmsFstCha();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfBmsFstCha Error");
            reStartService();
            return 0;
        }
    }

    public int getCrBmsQcChgRemainedTimeMin() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrBmsQcChgRemainedTimeMin");
            }
            if (service != null) {
                return service.getCrBmsQcChgRemainedTimeMin();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrBmsQcChgRemainedTimeMin Error");
            reStartService();
            return 0;
        }
    }

    public int getCrVcuDistEmptyAddKm() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrVcuDistEmptyAddKm");
            }
            if (service != null) {
                return service.getCrVcuDistEmptyAddKm();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrVcuDistEmptyAddKm Error");
            reStartService();
            return 0;
        }
    }

    public int getCrMcuMotPwrAvnKw() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrMcuMotPwrAvnKw");
            }
            if (service != null) {
                return service.getCrMcuMotPwrAvnKw();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrMcuMotPwrAvnKw Error");
            reStartService();
            return 0;
        }
    }

    public int getCrLdcPwrMonW() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrLdcPwrMonW");
            }
            if (service != null) {
                return service.getCrLdcPwrMonW();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrLdcPwrMonW Error");
            reStartService();
            return 0;
        }
    }

    public int getCrDatcAcnCompPwrConW() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrDatcAcnCompPwrConW");
            }
            if (service != null) {
                return service.getCrDatcAcnCompPwrConW();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrDatcAcnCompPwrConW Error");
            reStartService();
            return 0;
        }
    }

    public int getCfBmsFstEvseFltAlram() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfBmsFstEvseFltAlram");
            }
            if (service != null) {
                return service.getCfBmsFstEvseFltAlram();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfBmsFstEvseFltAlram Error");
            reStartService();
            return 0;
        }
    }

    public int getCluP02CfVcuPgmRun5() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCluP02CfVcuPgmRun5");
            }
            if (service != null) {
                return service.getCluP02CfVcuPgmRun5();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCluP02CfVcuPgmRun5 Error");
            reStartService();
            return 0;
        }
    }

    public int getCanCluP02CrVcuEcoSco() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCanCluP02CrVcuEcoSco");
            }
            if (service != null) {
                return service.getCanCluP02CrVcuEcoSco();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCanCluP02CrVcuEcoSco Error");
            reStartService();
            return 0;
        }
    }

    public int getCfClu1DCPwrCspDrvHis() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfClu1DCPwrCspDrvHis");
            }
            if (service != null) {
                return service.getCfClu1DCPwrCspDrvHis();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfClu1DCPwrCspDrvHis Error");
            reStartService();
            return 0;
        }
    }

    public int getCanCluPe00CfVcuRdy() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCanCluPe00CfVcuRdy");
            }
            if (service != null) {
                return service.getCanCluPe00CfVcuRdy();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCanCluPe00CfVcuRdy Error");
            reStartService();
            return 0;
        }
    }

    public int getCanCluPe00CfVcuLdx12VCharge() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCanCluPe00CfVcuLdx12VCharge");
            }
            if (service != null) {
                return service.getCanCluPe00CfVcuLdx12VCharge();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCanCluPe00CfVcuLdx12VCharge Error");
            reStartService();
            return 0;
        }
    }

    public int getCanCluPe00CfVcuEvRdy() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCanCluPe00CfVcuEvRdy");
            }
            if (service != null) {
                return service.getCanCluPe00CfVcuEvRdy();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCanCluPe00CfVcuEvRdy Error");
            reStartService();
            return 0;
        }
    }

    public int getCFVcuEcoSco() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCFVcuEcoSco");
            }
            if (service != null) {
                return service.getCFVcuEcoSco();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCFVcuEcoSco Error");
            reStartService();
            return 0;
        }
    }

    public int getCFVcuFueEffStat() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCFVcuFueEffStat");
            }
            if (service != null) {
                return service.getCFVcuFueEffStat();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCFVcuFueEffStat Error");
            reStartService();
            return 0;
        }
    }

    public int getCFVcuHighFueEffPc() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCFVcuHighFueEffPc");
            }
            if (service != null) {
                return service.getCFVcuHighFueEffPc();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCFVcuHighFueEffPc Error");
            reStartService();
            return 0;
        }
    }

    public int getCFVcuNorFueEffPc() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCFVcuNorFueEffPc");
            }
            if (service != null) {
                return service.getCFVcuNorFueEffPc();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCFVcuNorFueEffPc Error");
            reStartService();
            return 0;
        }
    }

    public int getCFVcuLowFueEffPc() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCFVcuLowFueEffPc");
            }
            if (service != null) {
                return service.getCFVcuLowFueEffPc();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCFVcuLowFueEffPc Error");
            reStartService();
            return 0;
        }
    }

    public int getCfObcEvseInCurMode() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfObcEvseInCurMode");
            }
            if (service != null) {
                return service.getCfObcEvseInCurMode();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfObcEvseInCurMode Error");
            reStartService();
            return 0;
        }
    }

    public int getCfObcIccbInCurMode() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfObcIccbInCurMode");
            }
            if (service != null) {
                return service.getCfObcIccbInCurMode();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfObcIccbInCurMode Error");
            reStartService();
            return 0;
        }
    }

    public int getCfObcDCChargingStat() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfObcDCChargingStat");
            }
            if (service != null) {
                return service.getCfObcDCChargingStat();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfObcDCChargingStat Error");
            reStartService();
            return 0;
        }
    }

    public int getCfObcRdy() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfObcRdy");
            }
            if (service != null) {
                return service.getCfObcRdy();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfObcRdy Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvEconStMinWeekDay() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvEconStMinWeekDay");
            }
            if (service != null) {
                return service.getCrEvEconStMinWeekDay();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvEconStMinWeekDay Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvEconStHrWeekDay() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvEconStHrWeekDay");
            }
            if (service != null) {
                return service.getCrEvEconStHrWeekDay();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvEconStHrWeekDay Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvEconEndMinWeekDay() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvEconEndMinWeekDay");
            }
            if (service != null) {
                return service.getCrEvEconEndMinWeekDay();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvEconEndMinWeekDay Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvEconEndHrWeekDay() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvEconEndHrWeekDay");
            }
            if (service != null) {
                return service.getCrEvEconEndHrWeekDay();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvEconEndHrWeekDay Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvEconStMinWeekEnd() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvEconStMinWeekEnd");
            }
            if (service != null) {
                return service.getCrEvEconStMinWeekEnd();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvEconStMinWeekEnd Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvEconStHrWeekEnd() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvEconStHrWeekEnd");
            }
            if (service != null) {
                return service.getCrEvEconStHrWeekEnd();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvEconStHrWeekEnd Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvEconEndMinWeekEnd() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvEconEndMinWeekEnd");
            }
            if (service != null) {
                return service.getCrEvEconEndMinWeekEnd();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvEconEndMinWeekEnd Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvEconEndHrWeekEnd() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfObcIccbInCurMode");
            }
            if (service != null) {
                return service.getCrEvEconEndHrWeekEnd();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfObcIccbInCurMode Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvChgCtrMode() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfObcIccbInCurMode");
            }
            if (service != null) {
                return service.getCrEvChgCtrMode();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfObcIccbInCurMode Error");
            reStartService();
            return 0;
        }
    }

    public int getCfVcuLowSocLp() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfVcuLowSocLp");
            }
            if (service != null) {
                return service.getCfVcuLowSocLp();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfVcuLowSocLp Error");
            reStartService();
            return 0;
        }
    }

    public int getCfObcRdy_old() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfObcRdy");
            }
            if (service != null) {
                return service.getCfObcRdy();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfObcRdy Error");
            reStartService();
            return 0;
        }
    }

    public int getCrDatcPtcPwrConW() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrDatcPtcPwrConW");
            }
            if (service != null) {
                return service.getCrDatcPtcPwrConW();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrDatcPtcPwrConW Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvDepartSet1Min() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvDepartSet1Min");
            }
            if (service != null) {
                return service.getCrEvDepartSet1Min();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvDepartSet1Hour Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvDepartSet1Hour() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvDepartSet1Hour");
            }
            if (service != null) {
                return service.getCrEvDepartSet1Hour();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvDepartSet1Hour Error");
            reStartService();
            return 0;
        }
    }

    public int getCfEvDepartSet1Enable() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfEvDepartSet1Enable");
            }
            if (service != null) {
                return service.getCfEvDepartSet1Enable();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfEvDepartSet1Enable Error");
            reStartService();
            return 0;
        }
    }

    public int[] getCfEvDepartSet1Week() {
        IGreenCar service = getServiceInterface();
        int[] mSet1Week = {0, 0, 0, 0, 0, 0};
        try {
            if (DBG) {
                Log.d(TAG, "getCfEvDepartSet1Week");
            }
            if (service != null) {
                return service.getCfEvDepartSet1Week();
            }
            return mSet1Week;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfEvDepartSet1Week Error");
            reStartService();
            return mSet1Week;
        }
    }

    public int getCfEvDepartSet1TempUnit() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfEvDepartSet1TempUnit");
            }
            if (service != null) {
                return service.getCfEvDepartSet1TempUnit();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfEvDepartSet1TempUnit Error");
            reStartService();
            return 0;
        }
    }

    public float getCrEvDepartSet1TempSet() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvDepartSet1TempSet");
            }
            if (service != null) {
                return service.getCrEvDepartSet1TempSet();
            }
            return 0.0f;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvDepartSet1TempSet Error");
            reStartService();
            return 0.0f;
        }
    }

    public int getCfEvDepartSet1PreCondSet() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfEvDepartSet1PreCondSet");
            }
            if (service != null) {
                return service.getCfEvDepartSet1PreCondSet();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfEvDepartSet1PreCondSet Error");
            reStartService();
            return 0;
        }
    }

    public int getCfEvDepartSet1DefrostCtr() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfEvDepartSet1DefrostCtr");
            }
            if (service != null) {
                return service.getCfEvDepartSet1DefrostCtr();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfEvDepartSet1DefrostCtr Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvDepartSet2Min() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvDepartSet2Hour");
            }
            if (service != null) {
                return service.getCrEvDepartSet2Min();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvDepartSet2Hour Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvDepartSet2Hour() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvDepartSet2Hour");
            }
            if (service != null) {
                return service.getCrEvDepartSet2Hour();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvDepartSet2Hour Error");
            reStartService();
            return 0;
        }
    }

    public int getCfEvDepartSet2Enable() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfEvDepartSet2Enable");
            }
            if (service != null) {
                return service.getCfEvDepartSet2Enable();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfEvDepartSet2Enable Error");
            reStartService();
            return 0;
        }
    }

    public int[] getCfEvDepartSet2Week() {
        IGreenCar service = getServiceInterface();
        int[] mSet2Week = {0, 0, 0, 0, 0, 0};
        try {
            if (DBG) {
                Log.d(TAG, "getCfEvDepartSet2Week");
            }
            if (service != null) {
                return service.getCfEvDepartSet2Week();
            }
            return mSet2Week;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfEvDepartSet2Week Error");
            reStartService();
            return mSet2Week;
        }
    }

    public int getCfEvDepartSet2TempUnit() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfEvDepartSet2TempUnit");
            }
            if (service != null) {
                return service.getCfEvDepartSet2TempUnit();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfEvDepartSet2TempUnit Error");
            reStartService();
            return 0;
        }
    }

    public float getCrEvDepartSet2TempSet() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvDepartSet2TempSet");
            }
            if (service != null) {
                return service.getCrEvDepartSet2TempSet();
            }
            return 0.0f;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvDepartSet2TempSet Error");
            reStartService();
            return 0.0f;
        }
    }

    public int getCfEvDepartSet2PreCondSet() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfEvDepartSet2PreCondSet");
            }
            if (service != null) {
                return service.getCfEvDepartSet2PreCondSet();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfEvDepartSet2PreCondSet Error");
            reStartService();
            return 0;
        }
    }

    public int getCfEvDepartSet2DefrostCtr() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfEvDepartSet2DefrostCtr");
            }
            if (service != null) {
                return service.getCfEvDepartSet2DefrostCtr();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfEvDepartSet2DefrostCtr Error");
            reStartService();
            return 0;
        }
    }

    public int getEVVCUInvalidStatus() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getEVVCUInvalidStatus");
            }
            if (service != null) {
                return service.getEVVCUInvalidStatus();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getEVVCUInvalidStatus Error");
            reStartService();
            return 0;
        }
    }

    public int getCrBmsScChgRemTimeICCBDom() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrBmsScChgRemTimeICCBDom");
            }
            if (service != null) {
                return service.getCrBmsScChgRemTimeICCBDom();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrBmsScChgRemTimeICCBDom Error");
            reStartService();
            return 0;
        }
    }

    public int getCrBmsScChgRemTimeICCBEuro() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrBmsScChgRemTimeICCBEuro");
            }
            if (service != null) {
                return service.getCrBmsScChgRemTimeICCBEuro();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrBmsScChgRemTimeICCBEuro Error");
            reStartService();
            return 0;
        }
    }

    public int getCrBmsRealScChgRemTime() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrBmsRealScChgRemTime");
            }
            if (service != null) {
                return service.getCrBmsRealScChgRemTime();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrBmsRealScChgRemTime Error");
            reStartService();
            return 0;
        }
    }

    public int getCrBmsEvEnergyCapa() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrBmsEvEnergyCapa");
            }
            if (service != null) {
                return service.getCrBmsEvEnergyCapa();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrBmsEvEnergyCapa Error");
            reStartService();
            return 0;
        }
    }

    public int getCrMcuGenPowerWh() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrMcuGenPowerWh");
            }
            if (service != null) {
                return service.getCrMcuGenPowerWh();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrMcuGenPowerWh Error");
            reStartService();
            return 0;
        }
    }

    public int getCrDatcClimatePowSumWh() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrDatcClimatePowSumWh");
            }
            if (service != null) {
                return service.getCrDatcClimatePowSumWh();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrDatcClimatePowSumWh Error");
            reStartService();
            return 0;
        }
    }

    public int getCrMcuMotPowerWh() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrMcuMotPowerWh");
            }
            if (service != null) {
                return service.getCrMcuMotPowerWh();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrMcuMotPowerWh Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvSchedChgEndDay() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvSchedChgEndDay");
            }
            if (service != null) {
                return service.getCrEvSchedChgEndDay();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvSchedChgEndDay Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvSchedChgEndHr() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvSchedChgEndHr");
            }
            if (service != null) {
                return service.getCrEvSchedChgEndHr();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvSchedChgEndHr Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvSchedChgEndMin() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvSchedChgEndMin");
            }
            if (service != null) {
                return service.getCrEvSchedChgEndMin();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvSchedChgEndMin Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvSchedChgStDay() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvSchedChgStDay");
            }
            if (service != null) {
                return service.getCrEvSchedChgStDay();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvSchedChgStDay Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvSchedChgStHr() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvSchedChgStHr");
            }
            if (service != null) {
                return service.getCrEvSchedChgStHr();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvSchedChgStHr Error");
            reStartService();
            return 0;
        }
    }

    public int getCrEvSchedChgStMin() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrEvSchedChgStMin");
            }
            if (service != null) {
                return service.getCrEvSchedChgStMin();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrEvSchedChgStMin Error");
            reStartService();
            return 0;
        }
    }

    public void sendChargeReservationSet(int mCharSet01, int mCharSet02) {
        IGreenCar service = getServiceInterface();
        Log.i(TAG, "sendChargeReservationSet(), CharSet01 : " + mCharSet01 + ", CharSet02 : " + mCharSet02);
        try {
            if (DBG) {
                Log.d(TAG, "sendChargeReservationSet");
            }
            if (service != null) {
                service.sendChargeReservationSet(mCharSet01, mCharSet02);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendChargeReservationSet Error");
            reStartService();
        }
    }

    public void sendChargeReservationSet01(int mCharSet, int mStartHour, int mStartMin, int mStopHour, int mStopMin, int[] mWeek, int mStopOpt, int mStopData) {
        IGreenCar service = getServiceInterface();
        StringBuffer sb = new StringBuffer();
        sb.append("sendChargeReservationSet01(), CharSet : ");
        sb.append(mCharSet);
        sb.append(", StartHour : ");
        sb.append(mStartHour);
        sb.append(", StartMin : ");
        sb.append(mStartMin);
        sb.append(", StopHour : ");
        sb.append(mStopHour);
        sb.append(", StopMin : ");
        sb.append(mStopMin);
        sb.append(", Week : ");
        sb.append(mWeek);
        sb.append(", StopOpt : ");
        sb.append(mStopOpt);
        sb.append(", StopData : ");
        sb.append(mStopData);
        Log.i(TAG, sb.toString());
        try {
            if (DBG) {
                Log.d(TAG, "sendChargeReservationSet");
            }
            if (service != null) {
                service.sendChargeReservationSet01(mCharSet, mStartHour, mStartMin, mStopHour, mStopMin, mWeek, mStopOpt, mStopData);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendChargeReservationSet Error");
            reStartService();
        }
    }

    public void sendChargeReservationSet02(int mCharSet, int mStartHour, int mStartMin, int mStopHour, int mStopMin, int[] mWeek, int mStopOpt, int mStopData) {
        IGreenCar service = getServiceInterface();
        StringBuffer sb = new StringBuffer();
        sb.append("sendChargeReservationSet02(), CharSet : ");
        sb.append(mCharSet);
        sb.append(", StartHour : ");
        sb.append(mStartHour);
        sb.append(", StartMin : ");
        sb.append(mStartMin);
        sb.append(", StopHour : ");
        sb.append(mStopHour);
        sb.append(", StopMin : ");
        sb.append(mStopMin);
        sb.append(", Week : ");
        sb.append(mWeek);
        sb.append(", StopOpt : ");
        sb.append(mStopOpt);
        sb.append(", StopData : ");
        sb.append(mStopData);
        Log.i(TAG, sb.toString());
        try {
            if (DBG) {
                Log.d(TAG, "sendChargeReservationSet");
            }
            if (service != null) {
                service.sendChargeReservationSet02(mCharSet, mStartHour, mStartMin, mStopHour, mStopMin, mWeek, mStopOpt, mStopData);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendChargeReservationSet Error");
            reStartService();
        }
    }

    public void sendCooperateReservationSet(int mSet01, int mSet02) {
        IGreenCar service = getServiceInterface();
        Log.i(TAG, "sendCooperateReservationSet(), Set01 : " + mSet01 + ", Set02 : " + mSet02);
        try {
            if (DBG) {
                Log.d(TAG, "sendCooperateReservationSet");
            }
            if (service != null) {
                service.sendCooperateReservationSet(mSet01, mSet02);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendCooperateReservationSet Error");
            reStartService();
        }
    }

    public void sendCooperateReservationSet01(int mSet, int mMin, int mHour, int[] mWeek, int mTempMd, int mDefrostCtr, float mTempSet) {
        IGreenCar service = getServiceInterface();
        StringBuffer sb = new StringBuffer();
        sb.append("sendCooperateReservationSet01(), Set : ");
        sb.append(mSet);
        sb.append(", Min : ");
        sb.append(mMin);
        sb.append(", Hour : ");
        sb.append(mHour);
        sb.append(", TempMd : ");
        sb.append(mTempMd);
        sb.append(", DefrostCtr : ");
        sb.append(mDefrostCtr);
        sb.append(", TempSet : ");
        sb.append(mTempSet);
        Log.i(TAG, sb.toString());
        try {
            if (DBG) {
                Log.d(TAG, "sendCooperateReservationSet01");
            }
            if (service != null) {
                service.sendCooperateReservationSet01(mSet, mMin, mHour, mWeek, mTempMd, mDefrostCtr, mTempSet);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendCooperateReservationSet01 Error");
            reStartService();
        }
    }

    public void sendCooperateReservationSet02(int mSet, int mMin, int mHour, int[] mWeek, int mTempMd, int mDefrostCtr, float mTempSet) {
        IGreenCar service = getServiceInterface();
        StringBuffer sb = new StringBuffer();
        sb.append("sendCooperateReservationSet01(), Set : ");
        sb.append(mSet);
        sb.append(", Min : ");
        sb.append(mMin);
        sb.append(", Hour : ");
        sb.append(mHour);
        sb.append(", TempMd : ");
        sb.append(mTempMd);
        sb.append(", DefrostCtr : ");
        sb.append(mDefrostCtr);
        sb.append(", TempSet : ");
        sb.append(mTempSet);
        Log.i(TAG, sb.toString());
        try {
            if (DBG) {
                Log.d(TAG, "sendCooperateReservationSet02");
            }
            if (service != null) {
                service.sendCooperateReservationSet02(mSet, mMin, mHour, mWeek, mTempMd, mDefrostCtr, mTempSet);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendCooperateReservationSet02 Error");
            reStartService();
        }
    }

    public void sendPHEVBatteryChargeTime(int mTmuRdy, int mHour, int mMin, int mSec, int mWeek) {
        IGreenCar service = getServiceInterface();
        StringBuffer sb = new StringBuffer();
        sb.append("sendPHEVBatteryCharge Tmu_Rdy : ");
        sb.append(mTmuRdy);
        sb.append(", mHour : ");
        sb.append(mHour);
        sb.append(", mMin : ");
        sb.append(mMin);
        sb.append(", mSec : ");
        sb.append(mSec);
        sb.append(", mWeek : ");
        sb.append(mWeek);
        Log.i(TAG, sb.toString());
        try {
            if (DBG) {
                Log.d(TAG, "sendPHEVBatteryCharge");
            }
            if (service != null) {
                service.sendPHEVBatteryChargeTime(mTmuRdy, mHour, mMin, mSec, mWeek);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendPHEVBatteryCharge Error");
            reStartService();
        }
    }

    public void sendPHEVBatteryChargeSet(int mCharSet, int mMode, int mStartHour, int mStartMin, int mStopHour, int mStopMin, int[] mWeek, int mStopOpt, int mStopData) {
        IGreenCar service = getServiceInterface();
        StringBuffer sb = new StringBuffer();
        sb.append("sendPHEVBatteryChargeSet(), CharSet : ");
        sb.append(mCharSet);
        sb.append(", mMode : ");
        sb.append(mMode);
        sb.append(", StartHour : ");
        sb.append(mStartHour);
        sb.append(", StartMin : ");
        sb.append(mStartMin);
        sb.append(", StopHour : ");
        sb.append(mStopHour);
        sb.append(", StopMin : ");
        sb.append(mStopMin);
        sb.append(", Week : ");
        sb.append(mWeek);
        sb.append(", StopOpt : ");
        sb.append(mStopOpt);
        sb.append(", StopData : ");
        sb.append(mStopData);
        Log.i(TAG, sb.toString());
        try {
            if (DBG) {
                Log.d(TAG, "sendPHEVBatteryChargeSet");
            }
            if (service != null) {
                service.sendPHEVBatteryChargeSet(mCharSet, mMode, mStartHour, mStartMin, mStopHour, mStopMin, mWeek, mStopOpt, mStopData);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendPHEVBatteryChargeSet Error");
            reStartService();
        }
    }

    public void sendEVLimitSetting(int mSpeedLimitOnOff, int mNormalClimateLimit, int mSportClimateLimit, int mEcoClimateLimit, int mNormalRegenrationLevel, int mSportRegenrationLevel, int mEcoRegenrationLevel, int mClimateScnOnOff, int mMaxSpeed) {
        IGreenCar service = getServiceInterface();
        StringBuffer sb = new StringBuffer();
        sb.append("sendEVLimitSetting(), mSpeedLimitOnOff : ");
        sb.append(mSpeedLimitOnOff);
        sb.append(", mNormalClimateLimit : ");
        sb.append(mNormalClimateLimit);
        sb.append(", mSportClimateLimit : ");
        sb.append(mSportClimateLimit);
        sb.append(", mEcoClimateLimit : ");
        sb.append(mEcoClimateLimit);
        sb.append(", mNormalRegenrationLevel : ");
        sb.append(mNormalRegenrationLevel);
        sb.append(", mSportRegenrationLevel : ");
        sb.append(mSportRegenrationLevel);
        sb.append(", mEcoRegenrationLevel : ");
        sb.append(mEcoRegenrationLevel);
        sb.append(", mClimateScnOnOff : ");
        sb.append(mClimateScnOnOff);
        sb.append(", mMaxSpeed : ");
        sb.append(mMaxSpeed);
        Log.i(TAG, sb.toString());
        try {
            if (DBG) {
                Log.d(TAG, "sendEVLimitSetting");
            }
            if (service != null) {
                service.sendEVLimitSetting(mSpeedLimitOnOff, mNormalClimateLimit, mSportClimateLimit, mEcoClimateLimit, mNormalRegenrationLevel, mSportRegenrationLevel, mEcoRegenrationLevel, mClimateScnOnOff, mMaxSpeed);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendEVLimitSetting Error");
            reStartService();
        }
    }

    public void sendEVModeStateSetting(int mCfObcEvseInCurModeState, int mCfObcIccbInCurModeState) {
        IGreenCar service = getServiceInterface();
        Log.i(TAG, "sendEVLimitSetting(), mSpeedLimitOnOff : , mCfObcEvseInCurModeState : " + mCfObcEvseInCurModeState + ", mCfObcIccbInCurModeState : " + mCfObcIccbInCurModeState);
        try {
            if (DBG) {
                Log.d(TAG, "sendEVLimitSetting");
            }
            if (service != null) {
                service.sendEVModeStateSetting(mCfObcEvseInCurModeState, mCfObcIccbInCurModeState);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendEVLimitSetting Error");
            reStartService();
        }
    }

    public void sendHuEvP01Setting(int mCrHuEconStMinWeekDay, int mCrHuEconStHrWeekDay, int mCrHuEconEndMinWeekDay, int mCrHuEconEndHrWeekDay, int mCrHuEconStMinWeekEnd, int mCrHuEconStHrWeekEnd, int mCrHuEconEndMinWeekEnd, int mCrHuEconEndHrWeekEnd, int mCrHuChgCtrMode) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "sendHuGwP03Setting");
            }
            if (service != null) {
                service.sendHuEvP01Setting(mCrHuEconStMinWeekDay, mCrHuEconStHrWeekDay, mCrHuEconEndMinWeekDay, mCrHuEconEndHrWeekDay, mCrHuEconStMinWeekEnd, mCrHuEconStHrWeekEnd, mCrHuEconEndMinWeekEnd, mCrHuEconEndHrWeekEnd, mCrHuChgCtrMode);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendPHEVBatteryChargeSet Error");
            reStartService();
        }
    }

    public void sendHuEvP02Setting(int mSetting, int mMin, int mHour, int mEnable, int[] mWeek, int mTempUnit, float mTempSet, int mPreCondSet, int mDefrostCtr) {
        StringBuffer sb = new StringBuffer();
        sb.append("sendHuEvP02Setting(), mSetting : ");
        sb.append(mSetting);
        sb.append(", mMin : ");
        sb.append(mMin);
        sb.append(", mHour : ");
        sb.append(mHour);
        sb.append(", mEnable : ");
        sb.append(mEnable);
        sb.append(", mWeek : ");
        sb.append(mWeek);
        sb.append(", mTempUnit : ");
        sb.append(mTempUnit);
        sb.append(", mTempSet : ");
        sb.append(mTempSet);
        sb.append(", mPreCondSet : ");
        sb.append(mPreCondSet);
        sb.append(", mDefrostCtr : ");
        sb.append(mDefrostCtr);
        Log.i(TAG, sb.toString());
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "sendHuGwP03Setting");
            }
            if (service != null) {
                service.sendHuEvP02Setting(mSetting, mMin, mHour, mEnable, mWeek, mTempUnit, mTempSet, mPreCondSet, mDefrostCtr);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendPHEVBatteryChargeSet Error");
            reStartService();
        }
    }

    public void sendHuGwP03Setting(int[] mCfTmuRoadType, int[] mCrTmuDrvDistance) {
        IGreenCar service = getServiceInterface();
        Log.i(TAG, "sendHuGwP03Setting(), mCfTmuRoadType : " + mCfTmuRoadType + ", mCrTmuDrvDistance : " + mCrTmuDrvDistance);
        try {
            if (DBG) {
                Log.d(TAG, "sendHuGwP03Setting");
            }
            if (service != null) {
                service.sendHuGwP03Setting(mCfTmuRoadType, mCrTmuDrvDistance);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendPHEVBatteryChargeSet Error");
            reStartService();
        }
    }

    public void sendHuGwE00Setting(int HuTgSocQcChgSet, int HuTgSocScChgSet) {
        IGreenCar service = getServiceInterface();
        Log.i(TAG, "sendHuGwE00Setting(), HuTgSocQcChgSet : " + HuTgSocQcChgSet + ", HuTgSocScChgSet : " + HuTgSocScChgSet);
        try {
            if (DBG) {
                Log.d(TAG, "sendHuGwE00Setting()");
            }
            if (service != null) {
                service.sendHuGwE00Setting(HuTgSocQcChgSet, HuTgSocScChgSet);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendHuGwE00Setting Error");
            reStartService();
        }
    }

    public int getHuGwP02CfTmuProgCharSet1() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuGwP02CfTmuProgCharSet1");
            }
            if (service != null) {
                return service.getHuGwP02CfTmuProgCharSet1();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuGwP02CfTmuProgCharSet1 Error");
            reStartService();
            return 0;
        }
    }

    public int getHuGwP02CfTmuProgCharSet2() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuGwP02CfTmuProgCharSet2");
            }
            if (service != null) {
                return service.getHuGwP02CfTmuProgCharSet2();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuGwP02CfTmuProgCharSet2 Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvPe00CEvSpeedLimitOnOff() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvPe00CEvSpeedLimitOnOff");
            }
            if (service != null) {
                return service.getHuEvPe00CEvSpeedLimitOnOff();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvPe00CEvSpeedLimitOnOff Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvPe00CEvNormalClimateLimit() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvPe00CEvNormalClimateLimit");
            }
            if (service != null) {
                return service.getHuEvPe00CEvNormalClimateLimit();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvPe00CEvNormalClimateLimit Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvPe00CEvSportClimateLimit() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvPe00CEvSportClimateLimit");
            }
            if (service != null) {
                return service.getHuEvPe00CEvSportClimateLimit();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvPe00CEvSportClimateLimit Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvPe00CEvEcoClimateLimit() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvPe00CEvEcoClimateLimit");
            }
            if (service != null) {
                return service.getHuEvPe00CEvEcoClimateLimit();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvPe00CEvEcoClimateLimit Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvPe00CEvNormalRegenrationLevel() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvPe00CEvNormalRegenrationLevel");
            }
            if (service != null) {
                return service.getHuEvPe00CEvNormalRegenrationLevel();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvPe00CEvNormalRegenrationLevel Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvPe00CEvSportRegenrationLevel() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvPe00CEvSportRegenrationLevel");
            }
            if (service != null) {
                return service.getHuEvPe00CEvSportRegenrationLevel();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvPe00CEvSportRegenrationLevel Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvPe00CEvEcoRegenrationLevel() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvPe00CEvEcoRegenrationLevel");
            }
            if (service != null) {
                return service.getHuEvPe00CEvEcoRegenrationLevel();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvPe00CEvEcoRegenrationLevel Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvPe00CEvClimateScnOnOff() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvPe00CEvClimateScnOnOff");
            }
            if (service != null) {
                return service.getHuEvPe00CEvClimateScnOnOff();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvPe00CEvClimateScnOnOff Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvPe00CEvMaxSpeed() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvPe00CEvMaxSpeed");
            }
            if (service != null) {
                return service.getHuEvPe00CEvMaxSpeed();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvPe00CEvMaxSpeed Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvPe00CfObcEvseInCurModeState() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvPe00CfObcEvseInCurModeState");
            }
            if (service != null) {
                return service.getHuEvPe00CfObcEvseInCurModeState();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvPe00CfObcEvseInCurModeState Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvPe00CfObcIccbInCurModeState() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvPe00CfObcIccbInCurModeState");
            }
            if (service != null) {
                return service.getHuEvPe00CfObcIccbInCurModeState();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvPe00CfObcIccbInCurModeState Error");
            reStartService();
            return 0;
        }
    }

    public int getHuGwP05CfTmuRdy() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuGwP05CfTmuRdy");
            }
            if (service != null) {
                return service.getHuGwP05CfTmuRdy();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuGwP05CfTmuRdy Error");
            reStartService();
            return 0;
        }
    }

    public int getHuPhevP00CfTmuProgCharSet1() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuPhevP00CfTmuProgCharSet1");
            }
            if (service != null) {
                return service.getHuPhevP00CfTmuProgCharSet1();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuPhevP00CfTmuProgCharSet1 Error");
            reStartService();
            return 0;
        }
    }

    public int getHuPhevP00CfTmuProgCharSet1Mode() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuPhevP00CfTmuProgCharSet1Mode");
            }
            if (service != null) {
                return service.getHuPhevP00CfTmuProgCharSet1Mode();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuPhevP00CfTmuProgCharSet1Mode Error");
            reStartService();
            return 0;
        }
    }

    public int getHuPhevP00CrTmuProgCharSet1StartHour() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuPhevP00CrTmuProgCharSet1StartHour");
            }
            if (service != null) {
                return service.getHuPhevP00CrTmuProgCharSet1StartHour();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuPhevP00CrTmuProgCharSet1StartHour Error");
            reStartService();
            return 0;
        }
    }

    public int getHuPhevP00CrTmuProgCharSet1StartMin() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuPhevP00CrTmuProgCharSet1StartMin");
            }
            if (service != null) {
                return service.getHuPhevP00CrTmuProgCharSet1StartMin();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuPhevP00CrTmuProgCharSet1StartMin Error");
            reStartService();
            return 0;
        }
    }

    public int getHuPhevP00CrTmuProgCharSet1StopHour() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuPhevP00CrTmuProgCharSet1StopHour");
            }
            if (service != null) {
                return service.getHuPhevP00CrTmuProgCharSet1StopHour();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuPhevP00CrTmuProgCharSet1StopHour Error");
            reStartService();
            return 0;
        }
    }

    public int getHuPhevP00CrTmuProgCharSet1StopMin() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuPhevP00CrTmuProgCharSet1StopMin");
            }
            if (service != null) {
                return service.getHuPhevP00CrTmuProgCharSet1StopMin();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuPhevP00CrTmuProgCharSet1StopMin Error");
            reStartService();
            return 0;
        }
    }

    public int[] getHuPhevP00CfTmuProgCharSet1Week() {
        IGreenCar service = getServiceInterface();
        int[] mWeek = {0, 0, 0, 0, 0, 0, 0};
        try {
            if (DBG) {
                Log.d(TAG, "getHuPhevP00CfTmuProgCharSet1Week");
            }
            if (service != null) {
                return service.getHuPhevP00CfTmuProgCharSet1Week();
            }
            return mWeek;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuPhevP00CfTmuProgCharSet1Week Error");
            reStartService();
            return mWeek;
        }
    }

    public int getHuPhevP00CfTmuProgCharSet1StopOpt() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuPhevP00CfTmuProgCharSet1StopOpt");
            }
            if (service != null) {
                return service.getHuPhevP00CfTmuProgCharSet1StopOpt();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuPhevP00CfTmuProgCharSet1StopOpt Error");
            reStartService();
            return 0;
        }
    }

    public int getHuPhevP00CrTmuProgCharSet1StopData() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuPhevP00CrTmuProgCharSet1StopData");
            }
            if (service != null) {
                return service.getHuPhevP00CrTmuProgCharSet1StopData();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuPhevP00CrTmuProgCharSet1StopData Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP01CrHuEconStMinWeekDay() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP01CrHuEconStMinWeekDay");
            }
            if (service != null) {
                return service.getHuEvP01CrHuEconStMinWeekDay();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP01CrHuEconStMinWeekDay Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP01CrHuEconStHrWeekDay() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP01CrHuEconStHrWeekDay");
            }
            if (service != null) {
                return service.getHuEvP01CrHuEconStHrWeekDay();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP01CrHuEconStHrWeekDay Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP01CrHuEconEndMinWeekDay() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP01CrHuEconEndMinWeekDay");
            }
            if (service != null) {
                return service.getHuEvP01CrHuEconEndMinWeekDay();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP01CrHuEconEndMinWeekDay Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP01CrHuEconEndHrWeekDay() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP01CrHuEconEndHrWeekDay");
            }
            if (service != null) {
                return service.getHuEvP01CrHuEconEndHrWeekDay();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP01CrHuEconEndHrWeekDay Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP01CrHuEconStMinWeekEnd() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP01CrHuEconStMinWeekEnd");
            }
            if (service != null) {
                return service.getHuEvP01CrHuEconStMinWeekEnd();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP01CrHuEconStMinWeekEnd Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP01CrHuEconStHrWeekEnd() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP01CrHuEconStHrWeekEnd");
            }
            if (service != null) {
                return service.getHuEvP01CrHuEconStHrWeekEnd();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP01CrHuEconStHrWeekEnd Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP01CrHuEconEndMinWeekEnd() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP01CrHuEconEndMinWeekEnd");
            }
            if (service != null) {
                return service.getHuEvP01CrHuEconEndMinWeekEnd();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP01CrHuEconEndMinWeekEnd Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP01CrHuEconEndHrWeekEnd() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP01CrHuEconEndHrWeekEnd");
            }
            if (service != null) {
                return service.getHuEvP01CrHuEconEndHrWeekEnd();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP01CrHuEconEndHrWeekEnd Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP01CrHuChgCtrMode() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP01CrHuChgCtrMode");
            }
            if (service != null) {
                return service.getHuEvP01CrHuChgCtrMode();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP01CrHuChgCtrMode Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP02CrHuDepartSet1Min() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CrHuDepartSet1Min");
            }
            if (service != null) {
                return service.getHuEvP02CrHuDepartSet1Min();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CrHuDepartSet1Min Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP02CrHuDepartSet1Hour() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CrHuDepartSet1Hour");
            }
            if (service != null) {
                return service.getHuEvP02CrHuDepartSet1Hour();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CrHuDepartSet1Hour Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP02CfHuDepartSet1Enable() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CfHuDepartSet1Enable");
            }
            if (service != null) {
                return service.getHuEvP02CfHuDepartSet1Enable();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CfHuDepartSet1Enable Error");
            reStartService();
            return 0;
        }
    }

    public int[] getHuEvP02CfHuDepartSet1Week() {
        IGreenCar service = getServiceInterface();
        int[] mWeek = {0, 0, 0, 0, 0, 0, 0};
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CfHuDepartSet1Week");
            }
            if (service != null) {
                return service.getHuEvP02CfHuDepartSet1Week();
            }
            return mWeek;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CfHuDepartSet1Week Error");
            reStartService();
            return mWeek;
        }
    }

    public int getHuEvP02CfHuDepartSet1TempUnit() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CfHuDepartSet1TempUnit");
            }
            if (service != null) {
                return service.getHuEvP02CfHuDepartSet1TempUnit();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CfHuDepartSet1TempUnit Error");
            reStartService();
            return 0;
        }
    }

    public float getHuEvP02CrHuDepartSet1TempSet() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CrHuDepartSet1TempSet");
            }
            if (service != null) {
                return service.getHuEvP02CrHuDepartSet1TempSet();
            }
            return 0.0f;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CrHuDepartSet1TempSet Error");
            reStartService();
            return 0.0f;
        }
    }

    public int getHuEvP02CfHuDepartSet1PreCondSet() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CfHuDepartSet1PreCondSet");
            }
            if (service != null) {
                return service.getHuEvP02CfHuDepartSet1PreCondSet();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CfHuDepartSet1PreCondSet Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP02CfHuDepartSet1DefrostCtr() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CfHuDepartSet1DefrostCtr");
            }
            if (service != null) {
                return service.getHuEvP02CfHuDepartSet1DefrostCtr();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CfHuDepartSet1DefrostCtr Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP02CrHuDepartSet2Min() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CrHuDepartSet2Min");
            }
            if (service != null) {
                return service.getHuEvP02CrHuDepartSet2Min();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CrHuDepartSet2Min Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP02CrHuDepartSet2Hour() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CrHuDepartSet2Hour");
            }
            if (service != null) {
                return service.getHuEvP02CrHuDepartSet2Hour();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CrHuDepartSet2Hour Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP02CfHuDepartSet2Enable() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CfHuDepartSet2Enable");
            }
            if (service != null) {
                return service.getHuEvP02CfHuDepartSet2Enable();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CfHuDepartSet2Enable Error");
            reStartService();
            return 0;
        }
    }

    public int[] getHuEvP02CfHuDepartSet2Week() {
        IGreenCar service = getServiceInterface();
        int[] mWeek = {0, 0, 0, 0, 0, 0, 0};
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CfHuDepartSet2Week");
            }
            if (service != null) {
                return service.getHuEvP02CfHuDepartSet2Week();
            }
            return mWeek;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CfHuDepartSet2Week Error");
            reStartService();
            return mWeek;
        }
    }

    public int getHuEvP02CfHuDepartSet2TempUnit() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CfHuDepartSet2TempUnit");
            }
            if (service != null) {
                return service.getHuEvP02CfHuDepartSet2TempUnit();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CfHuDepartSet2TempUnit Error");
            reStartService();
            return 0;
        }
    }

    public float getHuEvP02CrHuDepartSet2TempSet() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CrHuDepartSet2TempSet");
            }
            if (service != null) {
                return service.getHuEvP02CrHuDepartSet2TempSet();
            }
            return 0.0f;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CrHuDepartSet2TempSet Error");
            reStartService();
            return 0.0f;
        }
    }

    public int getHuEvP02CfHuDepartSet2PreCondSet() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CfHuDepartSet2PreCondSet");
            }
            if (service != null) {
                return service.getHuEvP02CfHuDepartSet2PreCondSet();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CfHuDepartSet2PreCondSet Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvP02CfHuDepartSet2DefrostCtr() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02CfHuDepartSet2DefrostCtr");
            }
            if (service != null) {
                return service.getHuEvP02CfHuDepartSet2DefrostCtr();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02CfHuDepartSet2DefrostCtr Error");
            reStartService();
            return 0;
        }
    }

    public int[] getHuGwP03CfTmuRoadType() {
        IGreenCar service = getServiceInterface();
        int[] mValue = {0, 0, 0, 0, 0};
        try {
            if (DBG) {
                Log.d(TAG, "getHuGwP02CfTmuProgCharSet1");
            }
            if (service != null) {
                return service.getHuGwP03CfTmuRoadType();
            }
            return mValue;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuGwP02CfTmuProgCharSet1 Error");
            reStartService();
            return mValue;
        }
    }

    public int[] getHuGwP03CrTmuDrvDistance() {
        IGreenCar service = getServiceInterface();
        int[] mValue = {0, 0, 0, 0, 0};
        try {
            if (DBG) {
                Log.d(TAG, "getHuGwP03CrTmuDrvDistance");
            }
            if (service != null) {
                return service.getHuGwP03CrTmuDrvDistance();
            }
            return mValue;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuGwP03CrTmuDrvDistance Error");
            reStartService();
            return mValue;
        }
    }

    public int getHuGwE00HuTgSocQcChgSet() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuGwE00HuTgSocQcChgSet");
            }
            if (service != null) {
                return service.getHuGwE00HuTgSocQcChgSet();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuGwE00HuTgSocQcChgSet Error");
            reStartService();
            return 0;
        }
    }

    public int getHuGwE00HuTgSocScChgSet() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuGwE00HuTgSocScChgSet");
            }
            if (service != null) {
                return service.getHuGwE00HuTgSocScChgSet();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuGwE00HuTgSocScChgSet Error");
            reStartService();
            return 0;
        }
    }

    public IVIMessage getHuEvP01() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP01");
            }
            if (service != null) {
                return service.getHuEvP01();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP01 Error");
            reStartService();
            return null;
        }
    }

    public IVIMessage getHuEvP02() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvP02");
            }
            if (service != null) {
                return service.getHuEvP02();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvP02 Error");
            reStartService();
            return null;
        }
    }

    public IVIMessage getHuGwE00() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuGwE00");
            }
            if (service != null) {
                return service.getHuGwE00();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuGwE00 Error");
            reStartService();
            return null;
        }
    }

    public IVIMessage getHuPhevP00() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "HuPhevP00");
            }
            if (service != null) {
                return service.getHuPhevP00();
            }
            return null;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuPhevP00 Error");
            reStartService();
            return null;
        }
    }

    public void sendHuEvP01(IVIMessage message) {
        IGreenCar service = getServiceInterface();
        Log.i(TAG, "sendHuEvP01(), HuEvP01 : " + message);
        try {
            if (DBG) {
                Log.d(TAG, "sendHuEvP01");
            }
            if (service != null) {
                service.sendHuEvP01(message);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendHuEvP01 Error");
            reStartService();
        }
    }

    public void sendHuEvP02(IVIMessage message) {
        IGreenCar service = getServiceInterface();
        Log.i(TAG, "sendHuEvP02(), HuEvP02 : " + message);
        try {
            if (DBG) {
                Log.d(TAG, "sendHuEvP02");
            }
            if (service != null) {
                service.sendHuEvP02(message);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendHuEvP02 Error");
            reStartService();
        }
    }

    public void sendHuGwE00(IVIMessage message) {
        IGreenCar service = getServiceInterface();
        Log.i(TAG, "sendHuGwE00(), HuGwE00 : " + message);
        try {
            if (DBG) {
                Log.d(TAG, "sendHuGwE00");
            }
            if (service != null) {
                service.sendHuGwE00(message);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendHuGwE00 Error");
            reStartService();
        }
    }

    public void sendHuPhevP00(IVIMessage message) {
        IGreenCar service = getServiceInterface();
        Log.i(TAG, "sendHuPhevP00, HuPhevP00 : " + message);
        try {
            if (DBG) {
                Log.d(TAG, "sendHuPhevP00");
            }
            if (service != null) {
                service.sendHuPhevP00(message);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendHuPhevP00 Error");
            reStartService();
        }
    }

    public void sendHuGwE00MessageSetting(IVIMessage message) {
        IGreenCar service = getServiceInterface();
        Log.i(TAG, "sendHuGwE00MessageSetting, HuGwE00 : " + message);
        try {
            if (DBG) {
                Log.d(TAG, "sendHuGwE00MessageSetting");
            }
            if (service != null) {
                service.sendHuGwE00MessageSetting(message);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendHuGwE00MessageSetting Error");
            reStartService();
        }
    }

    public void sendHuEvPe00MessageSetting(IVIMessage message) {
        IGreenCar service = getServiceInterface();
        Log.i(TAG, "sendHuEvPe00MessageSetting, HuEvPe00 : " + message);
        try {
            if (DBG) {
                Log.d(TAG, "sendHuEvPe00MessageSetting");
            }
            if (service != null) {
                service.sendHuEvPe00MessageSetting(message);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "sendHuEvPe00MessageSetting Error");
            reStartService();
        }
    }

    public int getCFVcuGpsSchedChgAir() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCFVcuGpsSchedChgAir");
            }
            if (service != null) {
                return service.getCFVcuGpsSchedChgAir();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCFVcuGpsSchedChgAir Error");
            reStartService();
            return 0;
        }
    }

    public int getCrBmsTgSocGpsChg() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrBmsTgSocGpsChg");
            }
            if (service != null) {
                return service.getCrBmsTgSocGpsChg();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrBmsTgSocGpsChg Error");
            reStartService();
            return 0;
        }
    }

    public int getCFObcChgStopAlram() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCFObcChgStopAlram");
            }
            if (service != null) {
                return service.getCFObcChgStopAlram();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCFObcChgStopAlram Error");
            reStartService();
            return 0;
        }
    }

    public int getCFObcGpsChgInCurMode() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCFObcGpsChgInCurMode");
            }
            if (service != null) {
                return service.getCFObcGpsChgInCurMode();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCFObcGpsChgInCurMode Error");
            reStartService();
            return 0;
        }
    }

    public int getCfVcuLowSocAlert() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfVcuLowSocAlert");
            }
            if (service != null) {
                return service.getCfVcuLowSocAlert();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfVcuLowSocAlert Error");
            reStartService();
            return 0;
        }
    }

    public int getCrLdcLoadPwrSum() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrLdcLoadPwrSum");
            }
            if (service != null) {
                return service.getCrLdcLoadPwrSum();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrLdcLoadPwrSum Error");
            reStartService();
            return 0;
        }
    }

    public int getCfVcuGpsSchedUpdateRq() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCfVcuGpsSchedUpdateRq");
            }
            if (service != null) {
                return service.getCfVcuGpsSchedUpdateRq();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCfVcuGpsSchedUpdateRq Error");
            reStartService();
            return 0;
        }
    }

    public int getCrBmsWinterMode() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrBmsWinterMode");
            }
            if (service != null) {
                return service.getCrBmsWinterMode();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrBmsWinterMode Error");
            reStartService();
            return 0;
        }
    }

    public int getCrMcuMotPwrAvnKw10() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCrMcuMotPwrAvnKw10");
            }
            if (service != null) {
                return service.getCrMcuMotPwrAvnKw10();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCrMcuMotPwrAvnKw10 Error");
            reStartService();
            return 0;
        }
    }

    public int getCFVcuCO2RdcTripDist() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCFVcuCO2RdcTripDist");
            }
            if (service != null) {
                return service.getCFVcuCO2RdcTripDist();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCFVcuCO2RdcTripDist Error");
            reStartService();
            return 0;
        }
    }

    public int getCFVcuCO2Rdc() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCFVcuCO2Rdc");
            }
            if (service != null) {
                return service.getCFVcuCO2Rdc();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCFVcuCO2Rdc Error");
            reStartService();
            return 0;
        }
    }

    public int getCRBmsHeatPwrMonConW() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCRBmsHeatPwrMonConW");
            }
            if (service != null) {
                return service.getCRBmsHeatPwrMonConW();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCRBmsHeatPwrMonConW Error");
            reStartService();
            return 0;
        }
    }

    public int getCRBmsHeatPwrSumWh() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getCRBmsHeatPwrSumWh");
            }
            if (service != null) {
                return service.getCRBmsHeatPwrSumWh();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getCRBmsHeatPwrSumWh Error");
            reStartService();
            return 0;
        }
    }

    public int getHuGwE00HuTgSocGpsChgSet() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuGwE00HuTgSocGpsChgSet");
            }
            if (service != null) {
                return service.getHuGwE00HuTgSocGpsChgSet();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuGwE00HuTgSocGpsChgSet Error");
            reStartService();
            return 0;
        }
    }

    public int getHuGwE00HuEvWinterMode() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuGwE00HuEvWinterMode");
            }
            if (service != null) {
                return service.getHuGwE00HuEvWinterMode();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuGwE00HuEvWinterMode Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvPe00HuEvGpsSchedUpdateRes() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvPe00HuEvGpsSchedUpdateRes");
            }
            if (service != null) {
                return service.getHuEvPe00HuEvGpsSchedUpdateRes();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvPe00HuEvGpsSchedUpdateRes Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvPe00HuEvGpsSchedState() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvPe00HuEvGpsSchedState");
            }
            if (service != null) {
                return service.getHuEvPe00HuEvGpsSchedState();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvPe00HuEvGpsSchedState Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvPe00CfTmuGpsChgInCurModeState() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvPe00CfTmuGpsChgInCurModeState");
            }
            if (service != null) {
                return service.getHuEvPe00CfTmuGpsChgInCurModeState();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvPe00CfTmuGpsChgInCurModeState Error");
            reStartService();
            return 0;
        }
    }

    public int getHuEvPe00HuEvGpsSchedChgAir() {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "getHuEvPe00HuEvGpsSchedChgAir");
            }
            if (service != null) {
                return service.getHuEvPe00HuEvGpsSchedChgAir();
            }
            return 0;
        } catch (RemoteException e) {
            Log.e(TAG, "getHuEvPe00HuEvGpsSchedChgAir Error");
            reStartService();
            return 0;
        }
    }

    public boolean register(IEcoLevelListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IEcoLevelListener");
            }
            synchronized (this.mEcoLevelListener) {
                if (this.mEcoLevelListener.containsKey(aListener)) {
                    Log.d(TAG, "IEcoLevelListener, already registered listener=" + aListener);
                } else {
                    this.mEcoLevelListener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerEcoLevelListener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IEcoLevelListener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IEcoLevelListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IEcoLevelListener");
            }
            synchronized (this.mEcoLevelListener) {
                if (((Integer) this.mEcoLevelListener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IEcoLevelListener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterEcoLevelListener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IEcoLevelListener Error");
            reStartService();
        }
    }

    public boolean register(IBatteryLevelListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IBatteryLevelListener");
            }
            synchronized (this.mBatteryLevelListener) {
                if (this.mBatteryLevelListener.containsKey(aListener)) {
                    Log.d(TAG, "IBatteryLevelListener, already registered listener=" + aListener);
                } else {
                    this.mBatteryLevelListener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerBatteryLevelListener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IBatteryLevelListener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IBatteryLevelListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IBatteryLevelListener");
            }
            synchronized (this.mBatteryLevelListener) {
                if (((Integer) this.mBatteryLevelListener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IBatteryLevelListener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterBatteryLevelListener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IBatteryLevelListener Error");
            reStartService();
        }
    }

    public boolean register(IEnergyFlowListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IEnergyFlowListener");
            }
            synchronized (this.mEnergyFlowListener) {
                if (this.mEnergyFlowListener.containsKey(aListener)) {
                    Log.d(TAG, "IEnergyFlowListener, already registered listener=" + aListener);
                } else {
                    this.mEnergyFlowListener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerEnergyFlowListener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IEnergyFlowListener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IEnergyFlowListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IEnergyFlowListener");
            }
            synchronized (this.mEnergyFlowListener) {
                if (((Integer) this.mEnergyFlowListener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IEnergyFlowListener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterEnergyFlowListener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IEnergyFlowListener Error");
            reStartService();
        }
    }

    public boolean register(IFuelEconomyListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IFuelEconomyListener");
            }
            synchronized (this.mFuelEconomyListener) {
                if (this.mFuelEconomyListener.containsKey(aListener)) {
                    Log.d(TAG, "IFuelEconomyListener, already registered listener=" + aListener);
                } else {
                    this.mFuelEconomyListener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerFuelEconomyListener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IFuelEconomyListener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IFuelEconomyListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IFuelEconomyListener");
            }
            synchronized (this.mFuelEconomyListener) {
                if (((Integer) this.mFuelEconomyListener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IFuelEconomyListener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterFuelEconomyListener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IFuelEconomyListener Error");
            reStartService();
        }
    }

    public boolean register(IChargeReservationListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IChargeReservationListener");
            }
            synchronized (this.mChargeReservationListener) {
                if (this.mChargeReservationListener.containsKey(aListener)) {
                    Log.d(TAG, "IFuelEconomyListener, already registered listener=" + aListener);
                } else {
                    this.mChargeReservationListener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerChargeReservationListener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IChargeReservationListener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IChargeReservationListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IChargeReservationListener");
            }
            synchronized (this.mChargeReservationListener) {
                if (((Integer) this.mChargeReservationListener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IChargeReservationListener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterChargeReservationListener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IChargeReservationListener Error");
            reStartService();
        }
    }

    public boolean register(IChargeReadyListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IChargeReadyListener");
            }
            synchronized (this.mChargeReadyListener) {
                if (this.mChargeReadyListener.containsKey(aListener)) {
                    Log.d(TAG, "mChargeReadyListener, already registered listener=" + aListener);
                } else {
                    this.mChargeReadyListener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerChargeReadyListener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IChargeReadyListener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IChargeReadyListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IChargeReadyListener");
            }
            synchronized (this.mChargeReadyListener) {
                if (((Integer) this.mChargeReadyListener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IChargeReadyListener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterChargeReadyListener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IChargeReadyListener Error");
            reStartService();
        }
    }

    public boolean register(IOdometryListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IOdometryListener");
            }
            synchronized (this.mOdometryListener) {
                if (this.mOdometryListener.containsKey(aListener)) {
                    Log.d(TAG, "mOdometryListener, already registered listener=" + aListener);
                } else {
                    this.mOdometryListener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerOdometryListener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IOdometryListener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IOdometryListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IOdometryListener");
            }
            synchronized (this.mOdometryListener) {
                if (((Integer) this.mOdometryListener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IOdometryListener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterOdometryListener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IOdometryListener Error");
            reStartService();
        }
    }

    public boolean register(IBatteryChargeListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IBatteryChargeListener");
            }
            synchronized (this.mBatteryChargeListener) {
                if (this.mBatteryChargeListener.containsKey(aListener)) {
                    Log.d(TAG, "mBatteryChargeListener, already registered listener=" + aListener);
                } else {
                    this.mBatteryChargeListener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerBatteryChargeListener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IBatteryChargeListener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IBatteryChargeListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IBatteryChargeListener");
            }
            synchronized (this.mBatteryChargeListener) {
                if (((Integer) this.mBatteryChargeListener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IBatteryChargeListener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterBatteryChargeListener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IBatteryChargeListener Error");
            reStartService();
        }
    }

    public boolean register(IEVScanDisplayListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IEVScanDisplayListener");
            }
            synchronized (this.mEVScanDisplayListener) {
                if (this.mEVScanDisplayListener.containsKey(aListener)) {
                    Log.d(TAG, "mBatteryChargeListener, already registered listener=" + aListener);
                } else {
                    this.mEVScanDisplayListener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerEVScanDisplayListener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IEVScanDisplayListener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IEVScanDisplayListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IEVScanDisplayListener");
            }
            synchronized (this.mEVScanDisplayListener) {
                if (((Integer) this.mEVScanDisplayListener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IEVScanDisplayListener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterEVScanDisplayListener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IEVScanDisplayListener Error");
            reStartService();
        }
    }

    public boolean register(IEVEcoInterfaceListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IEVEcoInterfaceistener");
            }
            synchronized (this.mEVEcoInterfaceListener) {
                if (this.mEVEcoInterfaceListener.containsKey(aListener)) {
                    Log.d(TAG, "mEVEcoInterfaceListener, already registered listener=" + aListener);
                } else {
                    this.mEVEcoInterfaceListener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerEVEcoInterfaceListener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IEVEcoInterfaceListener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IEVEcoInterfaceListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IEVEcoInterfaceListener");
            }
            synchronized (this.mEVEcoInterfaceListener) {
                if (((Integer) this.mEVEcoInterfaceListener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IEVEcoInterfaceListener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterEVEcoInterfaceListener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IEVEcoInterfaceListener Error");
            reStartService();
        }
    }

    public boolean register(IEVPowerDisplayListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IEVPowerDisplayListener");
            }
            synchronized (this.mEVPowerDisplayListener) {
                if (this.mEVPowerDisplayListener.containsKey(aListener)) {
                    Log.d(TAG, "mEVPowerDisplayListener, already registered listener=" + aListener);
                } else {
                    this.mEVPowerDisplayListener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerEVPowerDisplayListener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IEVPowerDisplayListener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IEVPowerDisplayListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IEVPowerDisplayListener");
            }
            synchronized (this.mEVPowerDisplayListener) {
                if (((Integer) this.mEVPowerDisplayListener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IEVPowerDisplayListener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterEVPowerDisplayListener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IEVPowerDisplayListener Error");
            reStartService();
        }
    }

    public boolean register(IGreenCarCanCluP02Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IGreenCarCanCluP02Listener");
            }
            synchronized (this.mGreenCarCanCluP02Listener) {
                if (this.mGreenCarCanCluP02Listener.containsKey(aListener)) {
                    Log.d(TAG, "mGreenCarCanCluP02Listener, already registered listener=" + aListener);
                } else {
                    this.mGreenCarCanCluP02Listener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerGreenCarCanCluP02Listener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IGreenCarCanCluP02Listener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IGreenCarCanCluP02Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IGreenCarCanCluP02Listener");
            }
            synchronized (this.mGreenCarCanCluPe00Listener) {
                if (((Integer) this.mGreenCarCanCluP02Listener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IGreenCarCanCluP02Listener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterGreenCarCanCluP02Listener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IGreenCarCanCluP02Listener Error");
            reStartService();
        }
    }

    public boolean register(IGreenCarCanCluPe00Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IGreenCarCanCluPe00Listener");
            }
            synchronized (this.mGreenCarCanCluPe00Listener) {
                if (this.mGreenCarCanCluPe00Listener.containsKey(aListener)) {
                    Log.d(TAG, "mGreenCarCanCluPe00Listener, already registered listener=" + aListener);
                } else {
                    this.mGreenCarCanCluPe00Listener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerGreenCarCanCluPe00Listener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IGreenCarCanCluPe00Listener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IGreenCarCanCluPe00Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IGreenCarCarCanCluPe00Listener");
            }
            synchronized (this.mGreenCarCanCluPe00Listener) {
                if (((Integer) this.mGreenCarCanCluPe00Listener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IGreenCarCanCluPe00Listener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterGreenCarCanCluPe00Listener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IGreenCarCanCluPe00Listener Error");
            reStartService();
        }
    }

    public boolean register(IGreenCarGwEvP02Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IGreenCarGwEvP02Listener");
            }
            synchronized (this.mGreenCarGwEvP02Listener) {
                if (this.mGreenCarGwEvP02Listener.containsKey(aListener)) {
                    Log.d(TAG, "mGreenCarGwEvP02Listener, already registered listener=" + aListener);
                } else {
                    this.mGreenCarGwEvP02Listener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerGreenCarGwEvP02Listener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IGreenCarGwEvP02Listener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IGreenCarGwEvP02Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IGreenCarGwEvP02Listener");
            }
            synchronized (this.mGreenCarGwEvP02Listener) {
                if (((Integer) this.mGreenCarGwEvP02Listener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IGreenCarGwEvP02Listener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterGreenCarGwEvP02Listener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IGreenCarGwEvP02Listener Error");
            reStartService();
        }
    }

    public boolean register(IGreenCarGwEvP06Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IGreenCarGwEvP06Listener");
            }
            synchronized (this.mGreenCarGwEvP06Listener) {
                if (this.mGreenCarGwEvP06Listener.containsKey(aListener)) {
                    Log.d(TAG, "mGreenCarGwEvP06Listener, already registered listener=" + aListener);
                } else {
                    this.mGreenCarGwEvP06Listener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerGreenCarGwEvP06Listener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IGreenCarGwEvP06Listener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IGreenCarGwEvP06Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IGreenCarGwEvP06Listener");
            }
            synchronized (this.mGreenCarGwEvP06Listener) {
                if (((Integer) this.mGreenCarGwEvP06Listener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IGreenCarGwEvP06Listener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterGreenCarGwEvP06Listener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IGreenCarGwEvP06Listener Error");
            reStartService();
        }
    }

    public boolean register(IGreenCarGwEvP06ExtraListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IGreenCarGwEvP06ExtraListener");
            }
            synchronized (this.mGreenCarGwEvP06ExtraListener) {
                if (this.mGreenCarGwEvP06ExtraListener.containsKey(aListener)) {
                    Log.d(TAG, "mGreenCarGwEvP06ExtraListener, already registered listener=" + aListener);
                } else {
                    this.mGreenCarGwEvP06ExtraListener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerGreenCarGwEvP06ExtraListener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IGreenCarGwEvP06ExtraListener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IGreenCarGwEvP06ExtraListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IGreenCarGwEvP06ExtraListener");
            }
            synchronized (this.mGreenCarGwEvP06ExtraListener) {
                if (((Integer) this.mGreenCarGwEvP06ExtraListener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IGreenCarGwEvP06ExtraListener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterGreenCarGwEvP06ExtraListener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IGreenCarGwEvP06ExtraListener Error");
            reStartService();
        }
    }

    public boolean register(IGreenCarGwEvP07Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IGreenCarGwEvP07Listener");
            }
            synchronized (this.mGreenCarGwEvP07Listener) {
                if (this.mGreenCarGwEvP07Listener.containsKey(aListener)) {
                    Log.d(TAG, "mGreenCarGwEvP07Listener, already registered listener=" + aListener);
                } else {
                    this.mGreenCarGwEvP07Listener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerGreenCarGwEvP07Listener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IGreenCarGwEvP07Listener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IGreenCarGwEvP07Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IGreenCarGwEvP07Listener");
            }
            synchronized (this.mGreenCarGwEvP07Listener) {
                if (((Integer) this.mGreenCarGwEvP07Listener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IGreenCarGwEvP07Listener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterGreenCarGwEvP07Listener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IGreenCarGwEvP07Listener Error");
            reStartService();
        }
    }

    public boolean register(IGreenCarGwEvP08Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IGreenCarGwEvP08Listener");
            }
            synchronized (this.mGreenCarGwEvP08Listener) {
                if (this.mGreenCarGwEvP08Listener.containsKey(aListener)) {
                    Log.d(TAG, "mGreenCarGwEvP08Listener, already registered listener=" + aListener);
                } else {
                    this.mGreenCarGwEvP08Listener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerGreenCarGwEvP08Listener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IGreenCarGwEvP08Listener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IGreenCarGwEvP08Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IGreenCarGwEvP08Listener");
            }
            synchronized (this.mGreenCarGwEvP08Listener) {
                if (((Integer) this.mGreenCarGwEvP08Listener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IGreenCarGwEvP08Listener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterGreenCarGwEvP08Listener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IGreenCarGwEvP08Listener Error");
            reStartService();
        }
    }

    public boolean register(IGreenCarGwEvP09Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IGreenCarGwEvP09Listener");
            }
            synchronized (this.mGreenCarGwEvP09Listener) {
                if (this.mGreenCarGwEvP09Listener.containsKey(aListener)) {
                    Log.d(TAG, "mGreenCarGwEvP09Listener, already registered listener=" + aListener);
                } else {
                    this.mGreenCarGwEvP09Listener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerGreenCarGwEvP09Listener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IGreenCarGwEvP09Listener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IGreenCarGwEvP09Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IGreenCarGwEvP09Listener");
            }
            synchronized (this.mGreenCarGwEvP09Listener) {
                if (((Integer) this.mGreenCarGwEvP09Listener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IGreenCarGwEvP09Listener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterGreenCarGwEvP09Listener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IGreenCarGwEvP09Listener Error");
            reStartService();
        }
    }

    public boolean register(IGreenCarGwEvP10Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IGreenCarGwEvP10Listener");
            }
            synchronized (this.mGreenCarGwEvP10Listener) {
                if (this.mGreenCarGwEvP10Listener.containsKey(aListener)) {
                    Log.d(TAG, "mGreenCarGwEvP10Listener, already registered listener=" + aListener);
                } else {
                    this.mGreenCarGwEvP10Listener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerGreenCarGwEvP10Listener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IGreenCarGwEvP10Listener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IGreenCarGwEvP10Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IGreenCarGwEvP10Listener");
            }
            synchronized (this.mGreenCarGwEvP10Listener) {
                if (((Integer) this.mGreenCarGwEvP10Listener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IGreenCarGwEvP10Listener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterGreenCarGwEvP10Listener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IGreenCarGwEvP10Listener Error");
            reStartService();
        }
    }

    public boolean register(IGreenCarGwEvP11Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IGreenCarGwEvP11Listener");
            }
            synchronized (this.mGreenCarGwEvP11Listener) {
                if (this.mGreenCarGwEvP11Listener.containsKey(aListener)) {
                    Log.d(TAG, "mGreenCarGwEvP11Listener, already registered listener=" + aListener);
                } else {
                    this.mGreenCarGwEvP11Listener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerGreenCarGwEvP11Listener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IGreenCarGwEvP11Listener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IGreenCarGwEvP11Listener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IGreenCarGwEvP11Listener");
            }
            synchronized (this.mGreenCarGwEvP11Listener) {
                if (((Integer) this.mGreenCarGwEvP11Listener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IGreenCarGwEvP11Listener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterGreenCarGwEvP11Listener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IGreenCarGwEvP11Listener Error");
            reStartService();
        }
    }

    public boolean register(IGreenCarIVIMessageListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IGreenCarIVIMessageListener");
            }
            synchronized (this.mGreenCarIVIMessageListener) {
                if (this.mGreenCarIVIMessageListener.containsKey(aListener)) {
                    Log.d(TAG, "mGreenCarIVIMessageListener, already registered listener=" + aListener);
                } else {
                    this.mGreenCarIVIMessageListener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerGreenCarIVIMessageListener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IGreenCarIVIMessageListener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IGreenCarIVIMessageListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IGreenCarIVIMessageListener");
            }
            synchronized (this.mGreenCarIVIMessageListener) {
                if (((Integer) this.mGreenCarIVIMessageListener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IGreenCarIVIMessageListener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterGreenCarIVIMessageListener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IGreenCarIVIMessageListener Error");
            reStartService();
        }
    }

    public boolean register(IEVEcoVCUInvalidStatusListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "register IEVEcoVCUInvalidStatusListener");
            }
            synchronized (this.mEVEcoVCUInvalidStatusListener) {
                if (this.mEVEcoVCUInvalidStatusListener.containsKey(aListener)) {
                    Log.d(TAG, "mEVEcoVCUInvalidStatusListener, already registered listener=" + aListener);
                } else {
                    this.mEVEcoVCUInvalidStatusListener.put(aListener, Integer.valueOf(1));
                }
            }
            if (service == null) {
                return false;
            }
            service.registerEVEcoVCUInvalidStatusListener(aListener);
            return true;
        } catch (RemoteException e) {
            Log.e(TAG, "register IEVEcoVCUInvalidStatusListener Error");
            reStartService();
            return false;
        }
    }

    public void unregister(IEVEcoVCUInvalidStatusListener aListener) {
        IGreenCar service = getServiceInterface();
        try {
            if (DBG) {
                Log.d(TAG, "unregister IEVEcoVCUInvalidStatusListener");
            }
            synchronized (this.mEVEcoVCUInvalidStatusListener) {
                if (((Integer) this.mEVEcoVCUInvalidStatusListener.remove(aListener)).intValue() == 0) {
                    Log.d(TAG, "IEVEcoVCUInvalidStatusListener, No such listener=" + aListener);
                }
            }
            if (service != null) {
                service.unregisterEVEcoVCUInvalidStatusListener(aListener);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregister IEVEcoVCUInvalidStatusListener Error");
            reStartService();
        }
    }
}
