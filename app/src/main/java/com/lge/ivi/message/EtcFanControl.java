package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcFanControl extends IVIMessage {
    public int fanControl = -1;

    public static final class FanControl {
        public static final int FAN_OFF = 0;
        public static final int LEVEL1 = 1;
        public static final int LEVEL2 = 2;
        public static final int LEVEL3 = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "FAN_OFF";
                case 1:
                    return "LEVEL1";
                case 2:
                    return "LEVEL2";
                case 3:
                    return "LEVEL3";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.fanControl & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_FAN_CONTROL.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.fanControl = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcFanControl", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.fanControl = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.fanControl = parcel.readInt();
    }

    public EtcFanControl setFanControl(int i) {
        this.fanControl = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcFanControl(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_FAN_CONTROL.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("fanControl=");
        stringBuffer.append("0x" + Integer.toHexString(this.fanControl));
        stringBuffer.append("(" + FanControl.valueToString(this.fanControl) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcFanControl etcFanControl = (EtcFanControl) iVIMessage;
            if (etcFanControl.fanControl >= 0) {
                this.fanControl = etcFanControl.fanControl;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.fanControl);
    }
}
