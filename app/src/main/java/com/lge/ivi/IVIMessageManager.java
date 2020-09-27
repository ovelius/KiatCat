package com.lge.ivi;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.lge.ivi.IIVIMessageService.Stub;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;

public class IVIMessageManager extends ManagerBase {
    private static final String SERVICE_NAME = "com.lge.ivi.server.Micom";
    public static final boolean DEBUG = getDebugState("micom");

    /* renamed from: a */
    private static Object instanceLock = new Object();

    /* renamed from: b */
    private static IVIMessageManager f11b = null;

    /* renamed from: c */
    private IIVIMessageService mIIVIMessageService;

    /* renamed from: d */
    private HashMap<OnIVIMessageListener , IVIMessageCallbackWrapper> listenerMap = new HashMap<>();
    /* access modifiers changed from: private */

    /* renamed from: e */
    public Runnable initRunnable = new RetryingInitRunnable(this);

    /* renamed from: f */
    private HashMap<IVIMessageReadyListener, RetryableListenerCallbackRunnable> readyListeners = new HashMap<>();

    public class DISABLE_REASON {
        public static final int FACTORY_RESET = 1;
        public static final int NONE = 0;
        public static final int UPGRADE_MODE = 2;
    }

    public interface IVIMessageReadyListener {
        void onIVIMessageReady();
    }

    public class MessageNotReceivedException extends Exception {
    }

    private IVIMessageManager(Context context) {
    }

    /* access modifiers changed from: private */
    /* renamed from: a */
    public void m3a() {
        synchronized (this) {
            this.mIIVIMessageService = null;
        }
        if (this.mHandler == null) {
            Log.e("IVIMessageManager", "clearService, has no handlers.");
            return;
        }
        Log.i("IVIMessageManager", "clearService, try re-initializing after 300 ms.");
        this.mHandler.removeCallbacks(this.initRunnable);
        this.mHandler.postDelayed(this.initRunnable, 300);
    }

    /* renamed from: a */
    private void registerIVIListenerInternal(int[] iArr, OnIVIMessageListener onIVIMessageListener) {
        IIVIMessageService b = getOrBindService();
        if (this.listenerMap.containsKey(onIVIMessageListener)) {
            throw new IllegalArgumentException("Already registered listener: l = " + onIVIMessageListener);
        }
        IVIMessageCallbackWrapper zVar = new IVIMessageCallbackWrapper(this, iArr, onIVIMessageListener);
        this.listenerMap.put(onIVIMessageListener, zVar);
        if (b == null) {
            Log.e("IVIMessageManager", "registerIVIMessageListener, service is null.");
            return;
        }
        try {
            b.registerIVIMessageDispatcher(iArr, zVar, zVar.listenerKey());
        } catch (Exception e) {
            Log.e("IVIMessageManager", "registerIVIMessageListener: remote exception");
            m3a();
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
    public synchronized IIVIMessageService getOrBindService() {
        IIVIMessageService iIVIMessageService;
        if (this.mIIVIMessageService == null) {
            this.mIIVIMessageService = Stub.asInterface(reflectBinder());
            if (this.mIIVIMessageService == null) {
                Log.e("IVIMessageManager", "getServiceInterface, failed to obtain the IIVIMessageService.", new RuntimeException());
                iIVIMessageService = null;
            } else {
                try {
                    this.mIIVIMessageService.asBinder().linkToDeath(new IVIServiceDeathRecipient(this, this.mIIVIMessageService), 0);
                    if (this.mHandler != null) {
                        this.mHandler.removeCallbacks(this.initRunnable);
                    }
                    for (IVIMessageCallbackWrapper zVar : this.listenerMap.values()) {
                        try {
                            this.mIIVIMessageService.registerIVIMessageDispatcher(zVar.mo3010b(), zVar, zVar.listenerKey());
                        } catch (RemoteException e) {
                            Log.e("IVIMessageManager", "getServiceInterface, registerIVIMessageMessageDispatcher is Failed.", e);
                            m3a();
                            iIVIMessageService = null;
                        }
                    }
                } catch (RemoteException e2) {
                    Log.e("IVIMessageManager", "getServiceInterface, failed to link to death.", e2);
                    m3a();
                    iIVIMessageService = null;
                }
            }
        }
        iIVIMessageService = this.mIIVIMessageService;
        return iIVIMessageService;
    }

    public static IVIMessageManager getInstance(Context context) {
        IVIMessageManager iVIMessageManager;
        synchronized (instanceLock) {
            if (f11b == null) {
                f11b = new IVIMessageManager(context.getApplicationContext());
            }
            iVIMessageManager = f11b;
        }
        return iVIMessageManager;
    }

    public void disableWatchdog(int i) {
        Log.v("IVIMessageManager", "disableWatchdog() : " + i);
        IIVIMessageService b = getOrBindService();
        if (b == null) {
            Log.e("IVIMessageManager", "sendList, service is null.");
            return;
        }
        try {
            b.disableWatchdog(i);
        } catch (RemoteException e) {
            Log.e("IVIMessageManager", "disableWatchdog(): Fails", e);
        }
    }

    public IVIMessage getLastMessage(int i) {
        IVIMessage iVIMessage = null;
        Log.v("IVIMessageManager", "getLastMessage(id=" + eIVIMessage.getName(i) + ")");
        IIVIMessageService b = getOrBindService();
        if (b == null) {
            Log.e("IVIMessageManager", "getLastMessage, service is null.");
        } else {
            try {
                iVIMessage = b.getLastMessage(i);
                if (iVIMessage == null) {
                    throw new RuntimeException("Message not received!");
                    // MessageNotReceivedException();
                }
            } catch (RemoteException e) {
                Log.e("IVIMessageManager", "getLastMessage() failed", e);
            }
        }
        return iVIMessage;
    }

    public boolean isIVIMessageReady() {
        boolean z = false;
        IIVIMessageService b = getOrBindService();
        if (b == null) {
            Log.e("IVIMessageManager", "Failed to call isIVIMessageReady. service is null");
            return z;
        }
        try {
            return b.isIVIMessageReady();
        } catch (RemoteException e) {
            Log.e("IVIMessageManager", "Failed to call isIVIMessageReady", e);
            m3a();
            return z;
        }
    }

    public void registerIVIMessageListener(int i, OnIVIMessageListener onIVIMessageListener) {
        Log.v("IVIMessageManager", "registerIVIMessageListener:id = " + Integer.toHexString(i) + ", l = " + onIVIMessageListener);
        registerIVIListenerInternal(new int[]{i}, onIVIMessageListener);
    }

    public void registerIVIMessageListener(int[] iArr, OnIVIMessageListener onIVIMessageListener) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int valueOf : iArr) {
            stringBuffer.append(String.format("%04X ", new Object[]{Integer.valueOf(valueOf)}));
        }
        Log.v("IVIMessageManager", "registerIVIMessageListener:id = " + stringBuffer.toString() + ", l = " + onIVIMessageListener);
        registerIVIListenerInternal(iArr, onIVIMessageListener);
    }

    public void registerIVIMessageReadyListener(IVIMessageReadyListener iVIMessageReadyListener) {
        RetryableListenerCallbackRunnable abVar;
        IIVIMessageService b = getOrBindService();
        synchronized (this) {
            if (this.readyListeners.containsKey(iVIMessageReadyListener)) {
                throw new IllegalArgumentException("registerIVIMessageListener, already registered listener = " + iVIMessageReadyListener);
            }
            abVar = new RetryableListenerCallbackRunnable(this, iVIMessageReadyListener, null);
            this.readyListeners.put(iVIMessageReadyListener, abVar);
        }
        if (b == null) {
            Log.e("IVIMessageManager", "registerIVIMessageReadyListener, service is null.");
            return;
        }
        try {
            b.registerIVIMessageReadyListener(abVar);
        } catch (RemoteException e) {
            Log.e("IVIMessageManager", "registerIVIMessageReadyDispatcher is failed.", e);
            m3a();
        }
    }

    public void send(int i, byte[] bArr) {
        Log.v("IVIMessageManager", "send(id=0x" + Integer.toHexString(i) + ")");
        if (DEBUG) {
            Log.d("IVIMessageManager", "send(): stack trace", new Exception());
        }
        IIVIMessageService b = getOrBindService();
        if (b == null) {
            Log.e("IVIMessageManager", "sendRaw, service is null.");
            return;
        }
        try {
            b.sendRaw(i, bArr);
        } catch (RemoteException e) {
            Log.e("IVIMessageManager", "send: remote exception", e);
        }
    }

    public void send(IVIMessage iVIMessage) {
        Log.v("IVIMessageManager", "send(messageId=0x" + Integer.toHexString(iVIMessage.getMessageID()) + ")");
        if (iVIMessage.isCan()) {
            Log.v("IVIMessageManager", "send(): Sending CanMessage");
            IIVIMessageService b = getOrBindService();
            if (b == null) {
                Log.e("IVIMessageManager", "send, service is null.");
                return;
            }
            try {
                b.sendObject(iVIMessage);
            } catch (RemoteException e) {
                Log.e("IVIMessageManager", "send(): Fails", e);
            }
        } else {
            send(iVIMessage.getMessageID(), iVIMessage.compose());
        }
    }

    public void send(List list) {
        Log.v("IVIMessageManager", "send(list)");
        IIVIMessageService b = getOrBindService();
        if (b == null) {
            Log.e("IVIMessageManager", "sendList, service is null.");
            return;
        }
        try {
            b.sendObjects(list);
        } catch (RemoteException e) {
            Log.e("IVIMessageManager", "send(): Fails", e);
        }
    }

    public void unregisterIVIMessageListener(OnIVIMessageListener onIVIMessageListener) {
        Log.v("IVIMessageManager", "unregisterIVIMessageListener: l = " + onIVIMessageListener);
        IVIMessageCallbackWrapper zVar = (IVIMessageCallbackWrapper) this.listenerMap.remove(onIVIMessageListener);
        if (zVar == null) {
            throw new IllegalArgumentException("No such listener");
        }
        zVar.mo3009a();
        IIVIMessageService b = getOrBindService();
        if (b == null) {
            Log.e("IVIMessageManager", "unregisterIVIMessageListener, service is null.");
            return;
        }
        try {
            b.unregisterIVIMessageDispatcher(zVar, zVar.listenerKey());
        } catch (RemoteException e) {
            Log.e("IVIMessageManager", "unregisterIVIMessageListener: remote exception");
            m3a();
        }
    }

    public void unregisterIVIMessageReadyListener(IVIMessageReadyListener iVIMessageReadyListener) {
        RetryableListenerCallbackRunnable abVar;
        synchronized (this) {
            abVar = (RetryableListenerCallbackRunnable) this.readyListeners.remove(iVIMessageReadyListener);
            if (abVar == null) {
                throw new IllegalArgumentException("unregisterIVIMessageReadyListener, No such listener.");
            }
        }
        IIVIMessageService b = getOrBindService();
        if (b == null) {
            Log.e("IVIMessageManager", "unregisterIVIMessageReadyListener, service is null.");
            return;
        }
        try {
            b.unregisterIVIMessageReadyListener(abVar);
        } catch (RemoteException e) {
            Log.e("IVIMessageManager", "unregisterIVIMessageReadyDispatcher is Failed.", e);
            m3a();
        }
    }
}
