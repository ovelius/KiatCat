package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanCluP01 extends IVIMessage {
    public int cfDte = -1;
    public int cfTripUnit = -1;

    public  static final class CfDte {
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

    public static final class CfTripUnit {
        public static final int INVALID = 3;

        /* renamed from: KM */
        public static final int f536KM = 1;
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

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.cfDte >>> 2) & 255);
        bArr[1] = (byte) (((this.cfDte >>> 0) & 3) << 6);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.cfTripUnit & 3) << 4)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_P_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.cfDte = 0;
        this.cfTripUnit = 3;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluP01", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.cfDte = (((bArr[0] >>> 0) & 255) << 2) | (((bArr[1] >>> 6) & 3) << 0);
        this.cfTripUnit = (bArr[1] >>> 4) & 3;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cfDte = parcel.readInt();
        this.cfTripUnit = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluP01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_P_01.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cfDte=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfDte));
        stringBuffer.append("(" + CfDte.valueToString(this.cfDte) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfTripUnit=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfTripUnit));
        stringBuffer.append("(" + CfTripUnit.valueToString(this.cfTripUnit) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluP01 canCluP01 = (CanCluP01) iVIMessage;
            if (canCluP01.cfDte >= 0) {
                this.cfDte = canCluP01.cfDte;
            }
            if (canCluP01.cfTripUnit >= 0) {
                this.cfTripUnit = canCluP01.cfTripUnit;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cfDte);
        parcel.writeInt(this.cfTripUnit);
    }
}
