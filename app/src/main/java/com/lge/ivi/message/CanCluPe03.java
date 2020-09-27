package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanCluPe03 extends IVIMessage {
    public int cfCluEvDteDisp = -1;
    public int cfCluGasDteDisp = -1;
    public int cfCluTripUnit = -1;
    public int mmCrCluTotalDteDisp = -1;

    public static final class CfCluEvDteDisp {
        public static final int INVALID = 511;

        public static String valueToString(int i) {
            switch (i) {
                case 511:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfCluGasDteDisp {
        public static final int INVALID = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfCluTripUnit {
        public static final int INVALID = 3;

        /* renamed from: KM */
        public static final int f552KM = 1;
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

    public static final class MmCrCluTotalDteDisp {
        public static final int INVALID = 1279;

        public static String valueToString(int i) {
            switch (i) {
                case INVALID /*1279*/:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.cfCluEvDteDisp >>> 8) & 1);
        bArr[1] = (byte) (((this.cfCluEvDteDisp >>> 0) & 255) << 0);
        bArr[2] = (byte) ((this.cfCluGasDteDisp >>> 8) & 3);
        bArr[3] = (byte) (((this.cfCluGasDteDisp >>> 0) & 255) << 0);
        bArr[4] = (byte) ((this.mmCrCluTotalDteDisp >>> 8) & 7);
        bArr[5] = (byte) (((this.mmCrCluTotalDteDisp >>> 0) & 255) << 0);
        bArr[6] = (byte) ((this.cfCluTripUnit & 3) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_PE_03.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.cfCluEvDteDisp = 511;
        this.cfCluGasDteDisp = 1023;
        this.mmCrCluTotalDteDisp = MmCrCluTotalDteDisp.INVALID;
        this.cfCluTripUnit = 3;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluPe03", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.cfCluEvDteDisp = (((bArr[0] >>> 0) & 1) << 8) | (((bArr[1] >>> 0) & 255) << 0);
        this.cfCluGasDteDisp = (((bArr[2] >>> 0) & 3) << 8) | (((bArr[3] >>> 0) & 255) << 0);
        this.mmCrCluTotalDteDisp = (((bArr[4] >>> 0) & 7) << 8) | (((bArr[5] >>> 0) & 255) << 0);
        this.cfCluTripUnit = (bArr[6] >>> 0) & 3;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cfCluEvDteDisp = parcel.readInt();
        this.cfCluGasDteDisp = parcel.readInt();
        this.mmCrCluTotalDteDisp = parcel.readInt();
        this.cfCluTripUnit = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluPe03(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_PE_03.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cfCluEvDteDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfCluEvDteDisp));
        stringBuffer.append("(" + CfCluEvDteDisp.valueToString(this.cfCluEvDteDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfCluGasDteDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfCluGasDteDisp));
        stringBuffer.append("(" + CfCluGasDteDisp.valueToString(this.cfCluGasDteDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("mmCrCluTotalDteDisp=");
        stringBuffer.append("0x" + Integer.toHexString(this.mmCrCluTotalDteDisp));
        stringBuffer.append("(" + MmCrCluTotalDteDisp.valueToString(this.mmCrCluTotalDteDisp) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfCluTripUnit=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfCluTripUnit));
        stringBuffer.append("(" + CfCluTripUnit.valueToString(this.cfCluTripUnit) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluPe03 canCluPe03 = (CanCluPe03) iVIMessage;
            if (canCluPe03.cfCluEvDteDisp >= 0) {
                this.cfCluEvDteDisp = canCluPe03.cfCluEvDteDisp;
            }
            if (canCluPe03.cfCluGasDteDisp >= 0) {
                this.cfCluGasDteDisp = canCluPe03.cfCluGasDteDisp;
            }
            if (canCluPe03.mmCrCluTotalDteDisp >= 0) {
                this.mmCrCluTotalDteDisp = canCluPe03.mmCrCluTotalDteDisp;
            }
            if (canCluPe03.cfCluTripUnit >= 0) {
                this.cfCluTripUnit = canCluPe03.cfCluTripUnit;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cfCluEvDteDisp);
        parcel.writeInt(this.cfCluGasDteDisp);
        parcel.writeInt(this.mmCrCluTotalDteDisp);
        parcel.writeInt(this.cfCluTripUnit);
    }
}
