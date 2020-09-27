package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcWatchdogSet extends IVIMessage {
    public int timer = -1;

    public static final class Timer {
        public static final int DISABLE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DISABLE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.timer & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_WATCHDOG_SET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.timer = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcWatchdogSet", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.timer = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.timer = parcel.readInt();
    }

    public EtcWatchdogSet setTimer(int i) {
        this.timer = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcWatchdogSet(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_WATCHDOG_SET.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("timer=");
        stringBuffer.append("0x" + Integer.toHexString(this.timer));
        stringBuffer.append("(" + Timer.valueToString(this.timer) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcWatchdogSet etcWatchdogSet = (EtcWatchdogSet) iVIMessage;
            if (etcWatchdogSet.timer >= 0) {
                this.timer = etcWatchdogSet.timer;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.timer);
    }
}
