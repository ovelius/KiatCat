package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class ClockP01 extends IVIMessage {
    public int clkType = -1;

    public static final class ClkType {
        public static final int GPS_ANALOG_CLOCK = 1;
        public static final int GPS_DIGITAL_CLOCK = 2;
        public static final int INVALID = 15;
        public static final int NULL = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NULL";
                case 1:
                    return "GPS_ANALOG_CLOCK";
                case 2:
                    return "GPS_DIGITAL_CLOCK";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.clkType & 15) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CLOCK_p_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.clkType = 15;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("ClockP01", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.clkType = (bArr[0] >>> 0) & 15;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.clkType = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<ClockP01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CLOCK_p_01.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("clkType=");
        stringBuffer.append("0x" + Integer.toHexString(this.clkType));
        stringBuffer.append("(" + ClkType.valueToString(this.clkType) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            ClockP01 clockP01 = (ClockP01) iVIMessage;
            if (clockP01.clkType >= 0) {
                this.clkType = clockP01.clkType;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.clkType);
    }
}
