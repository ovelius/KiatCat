package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanCluP05 extends IVIMessage {
    public int cluAfc = -1;
    public int cluDte = -1;
    public int cluDteWarn = -1;
    public int cluIfc = -1;
    public int cluOdometer = -1;
    public int cluTripUnit = -1;

    public static final class CluAfc {
        public static final int ERROR = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "ERROR";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluDte {
        public static final int ERROR = 4095;

        public static String valueToString(int i) {
            switch (i) {
                case 4095:
                    return "ERROR";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluDteWarn {
        public static final int DTE_WARNING = 1;
        public static final int INVALID = 3;
        public static final int OFF = 0;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "DTE_WARNING";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluIfc {
        public static final int ERROR = 1023;

        public static String valueToString(int i) {
            switch (i) {
                case 1023:
                    return "ERROR";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluOdometer {
        public static final int ERROR = 16777215;

        public static String valueToString(int i) {
            switch (i) {
                case ERROR /*16777215*/:
                    return "ERROR";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluTripUnit {
        public static final int INVALID = 3;

        /* renamed from: KM */
        public static final int f537KM = 0;
        public static final int MILE = 1;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "KM";
                case 1:
                    return "MILE";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.cluDte >>> 4) & 255);
        bArr[1] = (byte) (((this.cluDte >>> 0) & 15) << 4);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.cluDteWarn & 3) << 2)));
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.cluTripUnit & 3) << 0)));
        bArr[2] = (byte) ((this.cluAfc >>> 2) & 255);
        bArr[3] = (byte) (((this.cluAfc >>> 0) & 3) << 6);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.cluIfc >>> 4) & 63)));
        bArr[4] = (byte) (((this.cluIfc >>> 0) & 15) << 4);
        bArr[5] = (byte) ((this.cluOdometer >>> 16) & 255);
        bArr[6] = (byte) (((this.cluOdometer >>> 8) & 255) << 0);
        bArr[7] = (byte) (((this.cluOdometer >>> 0) & 255) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_P_05.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.cluDte = 0;
        this.cluDteWarn = 3;
        this.cluTripUnit = 3;
        this.cluAfc = 0;
        this.cluIfc = 0;
        this.cluOdometer = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluP05", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.cluDte = (((bArr[0] >>> 0) & 255) << 4) | (((bArr[1] >>> 4) & 15) << 0);
        this.cluDteWarn = (bArr[1] >>> 2) & 3;
        this.cluTripUnit = (bArr[1] >>> 0) & 3;
        this.cluAfc = (((bArr[2] >>> 0) & 255) << 2) | (((bArr[3] >>> 6) & 3) << 0);
        this.cluIfc = (((bArr[3] >>> 0) & 63) << 4) | (((bArr[4] >>> 4) & 15) << 0);
        this.cluOdometer = (((bArr[5] >>> 0) & 255) << 16) | (((bArr[6] >>> 0) & 255) << 8) | (((bArr[7] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cluDte = parcel.readInt();
        this.cluDteWarn = parcel.readInt();
        this.cluTripUnit = parcel.readInt();
        this.cluAfc = parcel.readInt();
        this.cluIfc = parcel.readInt();
        this.cluOdometer = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluP05(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_P_05.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cluDte=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluDte));
        stringBuffer.append("(" + CluDte.valueToString(this.cluDte) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluDteWarn=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluDteWarn));
        stringBuffer.append("(" + CluDteWarn.valueToString(this.cluDteWarn) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluTripUnit=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluTripUnit));
        stringBuffer.append("(" + CluTripUnit.valueToString(this.cluTripUnit) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluAfc=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluAfc));
        stringBuffer.append("(" + CluAfc.valueToString(this.cluAfc) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluIfc=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluIfc));
        stringBuffer.append("(" + CluIfc.valueToString(this.cluIfc) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluOdometer=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluOdometer));
        stringBuffer.append("(" + CluOdometer.valueToString(this.cluOdometer) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluP05 canCluP05 = (CanCluP05) iVIMessage;
            if (canCluP05.cluDte >= 0) {
                this.cluDte = canCluP05.cluDte;
            }
            if (canCluP05.cluDteWarn >= 0) {
                this.cluDteWarn = canCluP05.cluDteWarn;
            }
            if (canCluP05.cluTripUnit >= 0) {
                this.cluTripUnit = canCluP05.cluTripUnit;
            }
            if (canCluP05.cluAfc >= 0) {
                this.cluAfc = canCluP05.cluAfc;
            }
            if (canCluP05.cluIfc >= 0) {
                this.cluIfc = canCluP05.cluIfc;
            }
            if (canCluP05.cluOdometer >= 0) {
                this.cluOdometer = canCluP05.cluOdometer;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cluDte);
        parcel.writeInt(this.cluDteWarn);
        parcel.writeInt(this.cluTripUnit);
        parcel.writeInt(this.cluAfc);
        parcel.writeInt(this.cluIfc);
        parcel.writeInt(this.cluOdometer);
    }
}
