package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcAccSignalEvent extends IVIMessage {
    public int accStatus = -1;

    public static final class AccStatus {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f633ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.accStatus & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_ACC_SIGNAL_EVENT.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.accStatus = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcAccSignalEvent", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.accStatus = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.accStatus = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcAccSignalEvent(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_ACC_SIGNAL_EVENT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("accStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.accStatus));
        stringBuffer.append("(" + AccStatus.valueToString(this.accStatus) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcAccSignalEvent etcAccSignalEvent = (EtcAccSignalEvent) iVIMessage;
            if (etcAccSignalEvent.accStatus >= 0) {
                this.accStatus = etcAccSignalEvent.accStatus;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.accStatus);
    }
}
