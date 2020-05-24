package com.lge.ivi.tms;

import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Slog;
import com.lge.ivi.tms.ITelematicsAppStatusManager.Stub;

public class TelematicsAppStatusManager {
    public static final int ACN = 0;
    public static final int ACTIVATION = 3;
    public static final int AUTO_DIAG = 7;
    public static final int CONCIERGE = 2;
    public static final int DAA = 5;
    public static final int DRIVINGINFO = 6;
    public static final int OTHER = 9;
    public static final int REAR_CARMERA = 8;
    private static final String SERVICE_NAME = "com.lge.ivi.server.TelematicsAppStatusManager";
    public static final int SOS = 1;
    private static final String TAG = "TelematicsAppStatusManager";
    public static final int UNKNOWN = -1;

    /* renamed from: VI */
    public static final int f357VI = 4;
    private static TelematicsAppStatusManager sInstance;
    private ITelematicsAppStatusManager mService = getServiceInterface();

    private TelematicsAppStatusManager() {
    }

    public static synchronized TelematicsAppStatusManager getInstance() {
        TelematicsAppStatusManager telematicsAppStatusManager;
        synchronized (TelematicsAppStatusManager.class) {
            if (sInstance == null) {
                sInstance = new TelematicsAppStatusManager();
                sInstance.getServiceInterface();
            }
            telematicsAppStatusManager = sInstance;
        }
        return telematicsAppStatusManager;
    }

    private synchronized ITelematicsAppStatusManager getServiceInterface() {
        ITelematicsAppStatusManager iTelematicsAppStatusManager;
        if (this.mService == null) {
            this.mService = Stub.asInterface(ServiceManager.getService(SERVICE_NAME));
            if (this.mService == null) {
                iTelematicsAppStatusManager = null;
            }
        }
        iTelematicsAppStatusManager = this.mService;
        return iTelematicsAppStatusManager;
    }

    public int getTMSCallState() {
        ITelematicsAppStatusManager service = getServiceInterface();
        int state = 0;
        if (service == null) {
            return state;
        }
        try {
            return service.getTMSCallState();
        } catch (RemoteException e) {
            Slog.e(TAG, "getTMSCallState func occurs RemoteException", e);
            return state;
        }
    }

    public int getCurrentAppType() {
        ITelematicsAppStatusManager service = getServiceInterface();
        int currentAppType = -1;
        if (service == null) {
            return currentAppType;
        }
        try {
            return service.getCurrentAppType();
        } catch (RemoteException e) {
            Slog.e(TAG, "getCurrentAppType func occurs RemoteException", e);
            return currentAppType;
        }
    }

    public int getCurrentRemoteStatus() {
        ITelematicsAppStatusManager service = getServiceInterface();
        int currentRemoteStatus = 0;
        if (service == null) {
            return currentRemoteStatus;
        }
        try {
            return service.getCurrentRemoteStatus();
        } catch (RemoteException e) {
            Slog.e(TAG, "getCurrentRemoteStatus func occurs RemoteException", e);
            return currentRemoteStatus;
        }
    }

    public int getACNFlag() {
        ITelematicsAppStatusManager service = getServiceInterface();
        int mACNFlag = 0;
        if (service == null) {
            return mACNFlag;
        }
        try {
            return service.getACNFlag();
        } catch (RemoteException e) {
            Slog.e(TAG, "getACNFlag func occurs RemoteException", e);
            return mACNFlag;
        }
    }

    public int getSOSFlag() {
        ITelematicsAppStatusManager service = getServiceInterface();
        int mSOSFlag = 0;
        if (service == null) {
            return mSOSFlag;
        }
        try {
            return service.getSOSFlag();
        } catch (RemoteException e) {
            Slog.e(TAG, "getSOSFlag func occurs RemoteException", e);
            return mSOSFlag;
        }
    }

    public boolean isVI() {
        ITelematicsAppStatusManager service = getServiceInterface();
        boolean mIsVI = false;
        if (service == null) {
            return mIsVI;
        }
        try {
            return service.isVI();
        } catch (RemoteException e) {
            Slog.e(TAG, "isVI func occurs RemoteException", e);
            return mIsVI;
        }
    }

    public void getVIStatus() {
        ITelematicsAppStatusManager service = getServiceInterface();
        if (service != null) {
            try {
                service.getVIStatus();
            } catch (RemoteException e) {
                Slog.e(TAG, "getVIStatus func occurs RemoteException", e);
            }
        }
    }

    public void setVIStatus() {
        ITelematicsAppStatusManager service = getServiceInterface();
        if (service != null) {
            try {
                service.setVIStatus();
            } catch (RemoteException e) {
                Slog.e(TAG, "setVIStatus func occurs RemoteException", e);
            }
        }
    }

    public boolean isLeagalMode() {
        ITelematicsAppStatusManager service = getServiceInterface();
        boolean isLeagal = false;
        if (service == null) {
            return isLeagal;
        }
        try {
            return service.isLeagalMode();
        } catch (RemoteException e) {
            Slog.e(TAG, "isLeagalMode func occurs RemoteException", e);
            return isLeagal;
        }
    }

    public boolean isRearCameraMode() {
        ITelematicsAppStatusManager service = getServiceInterface();
        boolean isRearCamera = false;
        if (service == null) {
            return isRearCamera;
        }
        try {
            return service.isRearCameraMode();
        } catch (RemoteException e) {
            Slog.e(TAG, "isRearCameraMode func occurs RemoteException", e);
            return isRearCamera;
        }
    }

    public boolean isRouteSearchStatus() {
        ITelematicsAppStatusManager service = getServiceInterface();
        boolean isRouteSearch = false;
        if (service == null) {
            return isRouteSearch;
        }
        try {
            return service.isRouteSearchStatus();
        } catch (RemoteException e) {
            Slog.e(TAG, "isRouteSearchStatus func occurs RemoteException", e);
            return isRouteSearch;
        }
    }

    public boolean getFrontCamType() {
        ITelematicsAppStatusManager service = getServiceInterface();
        boolean frontCamType = false;
        if (service == null) {
            return frontCamType;
        }
        try {
            return service.getFrontCamType();
        } catch (RemoteException e) {
            Slog.e(TAG, "getFrontCamType func occurs RemoteException", e);
            return frontCamType;
        }
    }

    public boolean getRearCamType() {
        ITelematicsAppStatusManager service = getServiceInterface();
        boolean rearCamType = false;
        if (service == null) {
            return rearCamType;
        }
        try {
            return service.getRearCamType();
        } catch (RemoteException e) {
            Slog.e(TAG, "getRearCamType func occurs RemoteException", e);
            return rearCamType;
        }
    }

    public void setCurrentRemoteStatus(int currentRemoteStatus) {
        ITelematicsAppStatusManager service = getServiceInterface();
        if (service != null) {
            try {
                service.setCurrentRemoteStatus(currentRemoteStatus);
            } catch (RemoteException e) {
                Slog.e(TAG, "setCurrentRemoteStatus func occurs RemoteException", e);
            }
        }
    }

    public void updateAppStatus(int appType, int callState) {
        ITelematicsAppStatusManager service = getServiceInterface();
        if (service != null) {
            try {
                service.updateAppStatus(appType, callState);
            } catch (RemoteException e) {
                Slog.e(TAG, "updateAppStatus func occurs RemoteException", e);
            }
        }
    }

    public void registerOnTopChangeListener(ITelematicsStatusChangeListener listener) {
        ITelematicsAppStatusManager service = getServiceInterface();
        if (service != null) {
            try {
                service.registerOnTopChangeListener(listener);
            } catch (RemoteException e) {
                Slog.e(TAG, "registerOnTopChangeListener func occurs RemoteException", e);
            } catch (Exception e2) {
                Slog.e(TAG, "registerOnTopChangeListener func occurs Exception", e2);
            }
        }
    }

    public void unregisterOnTopChangeListener(ITelematicsStatusChangeListener listener) {
        ITelematicsAppStatusManager service = getServiceInterface();
        if (service != null) {
            try {
                service.unregisterOnTopChangeListener(listener);
            } catch (RemoteException e) {
                Slog.e(TAG, "unregisterOnTopChangeListener func occurs RemoteException", e);
            } catch (Exception e2) {
                Slog.e(TAG, "unregisterOnTopChangeListener func occurs Exception", e2);
            }
        }
    }

    public void setACNFlag(int state) {
        ITelematicsAppStatusManager service = getServiceInterface();
        if (service != null) {
            try {
                service.setACNFlag(state);
            } catch (RemoteException e) {
                Slog.e(TAG, "setACNFlag func occurs RemoteException", e);
            }
        }
    }

    public void setSOSFlag(int state) {
        ITelematicsAppStatusManager service = getServiceInterface();
        if (service != null) {
            try {
                service.setSOSFlag(state);
            } catch (RemoteException e) {
                Slog.e(TAG, "setSOSFlag func occurs RemoteException", e);
            }
        }
    }
}
