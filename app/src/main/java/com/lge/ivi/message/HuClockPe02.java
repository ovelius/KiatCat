package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuClockPe02 extends IVIMessage {
    public int huStatus = -1;
    public int huTimeSetting = -1;

    public static final class HuStatus {
        public static final int BOOTING_HEAD_UNIT = 1;
        public static final int GPS_RECEIVING = 2;
        public static final int GPS_UNAVAILABLE_MODE = 4;
        public static final int INVALID = 15;
        public static final int NOT_USED = 0;
        public static final int NO_GPS = 5;
        public static final int SETTING_MODE = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "BOOTING_HEAD_UNIT";
                case 2:
                    return "GPS_RECEIVING";
                case 3:
                    return "SETTING_MODE";
                case 4:
                    return "GPS_UNAVAILABLE_MODE";
                case 5:
                    return "NO_GPS";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuTimeSetting {
        public static final int GPS_TIME = 2;
        public static final int INVALID = 3;
        public static final int NOT_USED = 0;
        public static final int USER_TIME = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "USER_TIME";
                case 2:
                    return "GPS_TIME";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.huTimeSetting & 3) << 6);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.huStatus & 15) << 2)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_CLOCK_PE_02.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.huTimeSetting = 3;
        this.huStatus = 15;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuClockPe02", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.huTimeSetting = (bArr[0] >>> 6) & 3;
        this.huStatus = (bArr[0] >>> 2) & 15;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.huTimeSetting = parcel.readInt();
        this.huStatus = parcel.readInt();
    }

    public HuClockPe02 setHuStatus(int i) {
        this.huStatus = i;
        return this;
    }

    public HuClockPe02 setHuTimeSetting(int i) {
        this.huTimeSetting = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuClockPe02(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_CLOCK_PE_02.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("huTimeSetting=");
        stringBuffer.append("0x" + Integer.toHexString(this.huTimeSetting));
        stringBuffer.append("(" + HuTimeSetting.valueToString(this.huTimeSetting) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.huStatus));
        stringBuffer.append("(" + HuStatus.valueToString(this.huStatus) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuClockPe02 huClockPe02 = (HuClockPe02) iVIMessage;
            if (huClockPe02.huTimeSetting >= 0) {
                this.huTimeSetting = huClockPe02.huTimeSetting;
            }
            if (huClockPe02.huStatus >= 0) {
                this.huStatus = huClockPe02.huStatus;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.huTimeSetting);
        parcel.writeInt(this.huStatus);
    }
}
