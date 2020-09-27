package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DatcPC01 extends IVIMessage {
    public int datcCfTripUnit = -1;
    public int datcDteValue = -1;

    public static final class DatcCfTripUnit {
        public static final int INVALID = 3;

        /* renamed from: KM */
        public static final int f595KM = 1;
        public static final int MILE = 2;
        public static final int NOT_USED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "KM";
                case 2:
                    return "MILE";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcDteValue {
        public static final int INVALID = 0;
        public static final int NOT_ACCOUNT = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "INVALID";
                case 1:
                    return "NOT_ACCOUNT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.datcDteValue >>> 2) & 255);
        bArr[1] = (byte) (((this.datcDteValue >>> 0) & 3) << 6);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.datcCfTripUnit & 3) << 4)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DATC_P_C_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.datcDteValue = 0;
        this.datcCfTripUnit = 3;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("DatcPC01", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.datcDteValue = (((bArr[0] >>> 0) & 255) << 2) | (((bArr[1] >>> 6) & 3) << 0);
        this.datcCfTripUnit = (bArr[1] >>> 4) & 3;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.datcDteValue = parcel.readInt();
        this.datcCfTripUnit = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DatcPC01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DATC_P_C_01.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("datcDteValue=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcDteValue));
        stringBuffer.append("(" + DatcDteValue.valueToString(this.datcDteValue) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcCfTripUnit=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcCfTripUnit));
        stringBuffer.append("(" + DatcCfTripUnit.valueToString(this.datcCfTripUnit) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DatcPC01 datcPC01 = (DatcPC01) iVIMessage;
            if (datcPC01.datcDteValue >= 0) {
                this.datcDteValue = datcPC01.datcDteValue;
            }
            if (datcPC01.datcCfTripUnit >= 0) {
                this.datcCfTripUnit = datcPC01.datcCfTripUnit;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.datcDteValue);
        parcel.writeInt(this.datcCfTripUnit);
    }
}
