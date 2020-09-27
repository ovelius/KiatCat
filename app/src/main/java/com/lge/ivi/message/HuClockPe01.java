package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuClockPe01 extends IVIMessage {
    public int huBaseTime = -1;

    public static final class HuBaseTime {
        public static final int INVALID = 131071;

        public static String valueToString(int i) {
            switch (i) {
                case INVALID /*131071*/:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.huBaseTime >>> 9) & 255);
        bArr[1] = (byte) (((this.huBaseTime >>> 1) & 255) << 0);
        bArr[2] = (byte) (((this.huBaseTime >>> 0) & 1) << 7);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_CLOCK_PE_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.huBaseTime = HuBaseTime.INVALID;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuClockPe01", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.huBaseTime = (((bArr[0] >>> 0) & 255) << 9) | (((bArr[1] >>> 0) & 255) << 1) | (((bArr[2] >>> 7) & 1) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.huBaseTime = parcel.readInt();
    }

    public HuClockPe01 setHuBaseTime(int i) {
        this.huBaseTime = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuClockPe01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_CLOCK_PE_01.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("huBaseTime=");
        stringBuffer.append("0x" + Integer.toHexString(this.huBaseTime));
        stringBuffer.append("(" + HuBaseTime.valueToString(this.huBaseTime) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuClockPe01 huClockPe01 = (HuClockPe01) iVIMessage;
            if (huClockPe01.huBaseTime >= 0) {
                this.huBaseTime = huClockPe01.huBaseTime;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.huBaseTime);
    }
}
