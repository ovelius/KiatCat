package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DspMute extends IVIMessage {
    public int mute = -1;

    public static final class Mute {
        public static final int MUTE_OFF = 0;
        public static final int MUTE_ON = 1;
        public static final int NAVI_MUTE_OFF = 16;
        public static final int NAVI_MUTE_ON = 17;
        public static final int PHONE_MUTE_OFF = 32;
        public static final int PHONE_MUTE_ON = 33;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "MUTE_OFF";
                case 1:
                    return "MUTE_ON";
                case 16:
                    return "NAVI_MUTE_OFF";
                case 17:
                    return "NAVI_MUTE_ON";
                case 32:
                    return "PHONE_MUTE_OFF";
                case 33:
                    return "PHONE_MUTE_ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.mute & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DSP_MUTE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mute = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("DspMute", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.mute = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mute = parcel.readInt();
    }

    public DspMute setMute(int i) {
        this.mute = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DspMute(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DSP_MUTE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mute=");
        stringBuffer.append("0x" + Integer.toHexString(this.mute));
        stringBuffer.append("(" + Mute.valueToString(this.mute) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DspMute dspMute = (DspMute) iVIMessage;
            if (dspMute.mute >= 0) {
                this.mute = dspMute.mute;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mute);
    }
}
