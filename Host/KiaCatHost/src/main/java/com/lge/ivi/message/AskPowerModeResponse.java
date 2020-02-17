package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class AskPowerModeResponse extends IVIMessage {
    private static final String TAG = "AskPowerModeResponse";
    public int powerMode = -1;

    public static final class PowerMode {
        public static final int AV_OFF = 3;
        public static final int INVALID = 0;
        public static final int NORMAL_ON = 2;
        public static final int POWER_OFF = 1;

        public static String valueToString(int value) {
            switch (value) {
                case 0:
                    return "INVALID";
                case 1:
                    return MetaInfo.EXTRA_APP_TYPE_POWER_OFF;
                case 2:
                    return "NORMAL_ON";
                case 3:
                    return "AV_OFF";
                default:
                    return "0x" + Integer.toHexString(value);
            }
        }
    }

    /* renamed from: id */
    public int mo383id() {
        return eIVIMessage.ASK_POWER_MODE_RESPONSE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public boolean parse(byte[] b, int len) {
        if (len != 1) {
            Log.e(TAG, "Invalid data size. Expects 1, but " + b.length + " is given");
            return false;
        }
        this.powerMode = (b[0] >>> 0) & 255;
        return true;
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.powerMode & 255)};
    }

    public String toString() {
        StringBuffer sbuf = new StringBuffer();
        sbuf.append("<AskPowerModeResponse(0x");
        sbuf.append(Integer.toHexString(eIVIMessage.ASK_POWER_MODE_RESPONSE.getID()));
        sbuf.append("): powerMode=0x");
        sbuf.append(Integer.toHexString(this.powerMode));
        sbuf.append(", (");
        sbuf.append(PowerMode.valueToString(this.powerMode));
        sbuf.append(")>");
        return sbuf.toString();
    }

    public void writeToParcel(Parcel out, int flags) {
        super.writeToParcel(out, flags);
        out.writeInt(this.powerMode);
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel in) {
        this.powerMode = in.readInt();
    }

    public IVIMessage update(IVIMessage iviMessage) {
        if (iviMessage != null) {
            AskPowerModeResponse m = (AskPowerModeResponse) iviMessage;
            if (m.powerMode >= 0) {
                this.powerMode = m.powerMode;
            }
        }
        return this;
    }

    public void loadDefaults() {
        this.powerMode = 0;
    }
}
