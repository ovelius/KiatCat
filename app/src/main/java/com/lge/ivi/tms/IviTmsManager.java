package com.lge.ivi.tms;

import android.os.Handler;
import android.os.IBinder.DeathRecipient;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import com.lge.ivi.tms.ITmsManager.Stub;

public class IviTmsManager {
    private static final int MSG_RESTART = 768;
    private static final String TAG = "TmsManager";
    public static final String TMS_SERVICE = "com.lge.ivi.server.tms";
    private static IviTmsManager sInstance = null;
    /* access modifiers changed from: private */
    public Handler mHandlerReStart;
    private ITmsManager mService;

    private class IviTmsManagerDeathRecipient implements DeathRecipient {
        private final ITmsManager iService;

        public IviTmsManagerDeathRecipient(ITmsManager service) {
            this.iService = service;
        }

        public void binderDied() {
            Log.e(IviTmsManager.TAG, "binderDied...  will be restarted... ");
            this.iService.asBinder().unlinkToDeath(this, 0);
            IviTmsManager.this.restartService();
        }
    }

    private class ReStartThread implements Runnable {
        private ReStartThread() {
        }

        public void run() {
            Looper.prepare();
            IviTmsManager.this.mHandlerReStart = new Handler() {
                public void handleMessage(Message msg) {
                    switch (msg.what) {
                        case 768:
                            if (IviTmsManager.this.getServiceInterface() == null) {
                                IviTmsManager.this.mHandlerReStart.removeMessages(768);
                                IviTmsManager.this.mHandlerReStart.sendMessageDelayed(msg, 500);
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                }
            };
            Looper.loop();
        }
    }

    private IviTmsManager() {
        this.mService = null;
        this.mHandlerReStart = null;
        this.mService = getServiceInterface();
        new Thread(new ReStartThread()).start();
    }

    public static synchronized IviTmsManager getInstance() {
        IviTmsManager iviTmsManager;
        synchronized (IviTmsManager.class) {
            if (sInstance == null) {
                sInstance = new IviTmsManager();
            }
            iviTmsManager = sInstance;
        }
        return iviTmsManager;
    }

    /* access modifiers changed from: private */
    public synchronized ITmsManager getServiceInterface() {
        ITmsManager iTmsManager;
        if (this.mService == null) {
            this.mService = Stub.asInterface(ServiceManager.getService(TMS_SERVICE));
            if (this.mService == null) {
                iTmsManager = null;
            } else {
                try {
                    this.mService.asBinder().linkToDeath(new IviTmsManagerDeathRecipient(this.mService), 0);
                } catch (RemoteException e) {
                    Log.e(TAG, "getServiceInterface, failed to link to death.", e);
                    restartService();
                }
            }
        }
        iTmsManager = this.mService;
        return iTmsManager;
    }

    /* access modifiers changed from: private */
    public void restartService() {
        synchronized (this) {
            this.mService = null;
            Message msg = this.mHandlerReStart.obtainMessage();
            msg.what = 768;
            this.mHandlerReStart.sendMessageDelayed(msg, 500);
        }
    }
}
