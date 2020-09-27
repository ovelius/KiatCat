package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DabToFmCoChannelDetect extends IVIMessage {
    public int detected = -1;

    public static final class Detected {
        public static final int DETECT = 1;
        public static final int DISABLE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DISABLE";
                case 1:
                    return "DETECT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.detected & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DAB_TO_FM_CO_CHANNEL_DETECT.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.detected = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("DabToFmCoChannelDetect", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.detected = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.detected = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DabToFmCoChannelDetect(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DAB_TO_FM_CO_CHANNEL_DETECT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("detected=");
        stringBuffer.append("0x" + Integer.toHexString(this.detected));
        stringBuffer.append("(" + Detected.valueToString(this.detected) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DabToFmCoChannelDetect dabToFmCoChannelDetect = (DabToFmCoChannelDetect) iVIMessage;
            if (dabToFmCoChannelDetect.detected >= 0) {
                this.detected = dabToFmCoChannelDetect.detected;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.detected);
    }
}
