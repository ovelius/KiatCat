package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class ClockE01 extends IVIMessage {
    public int acMotorStatus = -1;

    public static final class AcMotorStatus {
        public static final int INVALID = 3;
        public static final int MOTOR_ERROR = 2;
        public static final int MOTOR_OK = 1;
        public static final int NOT_USED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "MOTOR_OK";
                case 2:
                    return "MOTOR_ERROR";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.acMotorStatus & 3) << 6);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CLOCK_E_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.acMotorStatus = 3;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("ClockE01", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.acMotorStatus = (bArr[0] >>> 6) & 3;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.acMotorStatus = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<ClockE01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CLOCK_E_01.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("acMotorStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.acMotorStatus));
        stringBuffer.append("(" + AcMotorStatus.valueToString(this.acMotorStatus) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            ClockE01 clockE01 = (ClockE01) iVIMessage;
            if (clockE01.acMotorStatus >= 0) {
                this.acMotorStatus = clockE01.acMotorStatus;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.acMotorStatus);
    }
}
