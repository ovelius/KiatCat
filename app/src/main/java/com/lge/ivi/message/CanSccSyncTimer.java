package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanSccSyncTimer extends IVIMessage {
    public int syncTimer = -1;

    public static final class SyncTimer {
        public static final int CAN_SLEEP = 0;
        public static final int TIMER_SYNC = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "CAN_SLEEP";
                case 1:
                    return "TIMER_SYNC";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) (this.syncTimer & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_SCC_SYNC_TIMER.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.syncTimer = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanSccSyncTimer", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.syncTimer = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.syncTimer = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanSccSyncTimer(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_SCC_SYNC_TIMER.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("syncTimer=");
        stringBuffer.append("0x" + Integer.toHexString(this.syncTimer));
        stringBuffer.append("(" + SyncTimer.valueToString(this.syncTimer) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanSccSyncTimer canSccSyncTimer = (CanSccSyncTimer) iVIMessage;
            if (canSccSyncTimer.syncTimer >= 0) {
                this.syncTimer = canSccSyncTimer.syncTimer;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.syncTimer);
    }
}
