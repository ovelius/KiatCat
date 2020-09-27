package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanCluHuE00 extends IVIMessage {
    public int cluClockInfoReq = -1;
    public int cluDateInfoReq = -1;
    public int sysCluVer = -1;

    public static final class CluClockInfoReq {
        public static final int INVALID = 3;
        public static final int OFF = 0;
        public static final int REQUEST = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "REQUEST";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluDateInfoReq {
        public static final int INVALID = 3;
        public static final int OFF = 0;
        public static final int REQUEST = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "REQUEST";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class SysCluVer {
        public static final int INVALID = 65535;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 65535:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.sysCluVer >>> 8) & 255);
        bArr[1] = (byte) (((this.sysCluVer >>> 0) & 255) << 0);
        bArr[2] = (byte) ((this.cluDateInfoReq & 3) << 2);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.cluClockInfoReq & 3) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_HU_E_00.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.sysCluVer = 65535;
        this.cluDateInfoReq = 3;
        this.cluClockInfoReq = 3;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluHuE00", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.sysCluVer = (((bArr[0] >>> 0) & 255) << 8) | (((bArr[1] >>> 0) & 255) << 0);
        this.cluDateInfoReq = (bArr[2] >>> 2) & 3;
        this.cluClockInfoReq = (bArr[2] >>> 0) & 3;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.sysCluVer = parcel.readInt();
        this.cluDateInfoReq = parcel.readInt();
        this.cluClockInfoReq = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluHuE00(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_HU_E_00.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("sysCluVer=");
        stringBuffer.append("0x" + Integer.toHexString(this.sysCluVer));
        stringBuffer.append("(" + SysCluVer.valueToString(this.sysCluVer) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluDateInfoReq=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluDateInfoReq));
        stringBuffer.append("(" + CluDateInfoReq.valueToString(this.cluDateInfoReq) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluClockInfoReq=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluClockInfoReq));
        stringBuffer.append("(" + CluClockInfoReq.valueToString(this.cluClockInfoReq) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluHuE00 canCluHuE00 = (CanCluHuE00) iVIMessage;
            if (canCluHuE00.sysCluVer >= 0) {
                this.sysCluVer = canCluHuE00.sysCluVer;
            }
            if (canCluHuE00.cluDateInfoReq >= 0) {
                this.cluDateInfoReq = canCluHuE00.cluDateInfoReq;
            }
            if (canCluHuE00.cluClockInfoReq >= 0) {
                this.cluClockInfoReq = canCluHuE00.cluClockInfoReq;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.sysCluVer);
        parcel.writeInt(this.cluDateInfoReq);
        parcel.writeInt(this.cluClockInfoReq);
    }
}
