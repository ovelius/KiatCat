package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanCluPe02 extends IVIMessage {
    public int cfCluAvgFcl = -1;
    public int cfCluAvgFcu = -1;
    public int cfCluEcoDriveInf = -1;
    public int cfCluEcoScore = -1;
    public int cfCluTermAvgFci = -1;
    public int cfCluTermAvgSync = -1;

    public static final class CfCluAvgFcl {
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

    public static final class CfCluAvgFcu {
        public static final int KM_L = 0;
        public static final int L_100KM = 1;
        public static final int MPG_UK = 3;
        public static final int MPG_US = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "KM_L";
                case 1:
                    return "L_100KM";
                case 2:
                    return "MPG_US";
                case 3:
                    return "MPG_UK";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfCluEcoDriveInf {
        public static final int ERROR = 7;
        public static final int GREEN_LAMP = 1;
        public static final int NOT_ACTIVATED = 0;
        public static final int RED_LAMP_ON = 3;
        public static final int YELLOW_LAMP_ON = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_ACTIVATED";
                case 1:
                    return "GREEN_LAMP";
                case 2:
                    return "YELLOW_LAMP_ON";
                case 3:
                    return "RED_LAMP_ON";
                case 7:
                    return "ERROR";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfCluEcoScore {
        public static final int INVALID = 65535;

        public static String valueToString(int i) {
            switch (i) {
                case 65535:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfCluTermAvgFci {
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

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.cfCluAvgFcu & 3) << 0);
        bArr[1] = (byte) ((this.cfCluAvgFcl >>> 8) & 3);
        bArr[2] = (byte) (((this.cfCluAvgFcl >>> 0) & 255) << 0);
        bArr[3] = (byte) ((this.cfCluTermAvgSync & 3) << 0);
        bArr[4] = (byte) ((this.cfCluEcoDriveInf & 7) << 2);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.cfCluTermAvgFci >>> 8) & 3)));
        bArr[5] = (byte) (((this.cfCluTermAvgFci >>> 0) & 255) << 0);
        bArr[6] = (byte) ((this.cfCluEcoScore >>> 8) & 255);
        bArr[7] = (byte) (((this.cfCluEcoScore >>> 0) & 255) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_PE_02.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.cfCluAvgFcu = 0;
        this.cfCluAvgFcl = 0;
        this.cfCluTermAvgSync = 0;
        this.cfCluEcoDriveInf = 0;
        this.cfCluTermAvgFci = 0;
        this.cfCluEcoScore = 65535;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluPe02", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.cfCluAvgFcu = (bArr[0] >>> 0) & 3;
        this.cfCluAvgFcl = (((bArr[1] >>> 0) & 3) << 8) | (((bArr[2] >>> 0) & 255) << 0);
        this.cfCluTermAvgSync = (bArr[3] >>> 0) & 3;
        this.cfCluEcoDriveInf = (bArr[4] >>> 2) & 7;
        this.cfCluTermAvgFci = (((bArr[4] >>> 0) & 3) << 8) | (((bArr[5] >>> 0) & 255) << 0);
        this.cfCluEcoScore = (((bArr[6] >>> 0) & 255) << 8) | (((bArr[7] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cfCluAvgFcu = parcel.readInt();
        this.cfCluAvgFcl = parcel.readInt();
        this.cfCluTermAvgSync = parcel.readInt();
        this.cfCluEcoDriveInf = parcel.readInt();
        this.cfCluTermAvgFci = parcel.readInt();
        this.cfCluEcoScore = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluPe02(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_PE_02.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cfCluAvgFcu=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfCluAvgFcu));
        stringBuffer.append("(" + CfCluAvgFcu.valueToString(this.cfCluAvgFcu) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfCluAvgFcl=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfCluAvgFcl));
        stringBuffer.append("(" + CfCluAvgFcl.valueToString(this.cfCluAvgFcl) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfCluTermAvgSync=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfCluTermAvgSync));
        stringBuffer.append(", ");
        stringBuffer.append("cfCluEcoDriveInf=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfCluEcoDriveInf));
        stringBuffer.append("(" + CfCluEcoDriveInf.valueToString(this.cfCluEcoDriveInf) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfCluTermAvgFci=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfCluTermAvgFci));
        stringBuffer.append("(" + CfCluTermAvgFci.valueToString(this.cfCluTermAvgFci) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfCluEcoScore=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfCluEcoScore));
        stringBuffer.append("(" + CfCluEcoScore.valueToString(this.cfCluEcoScore) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluPe02 canCluPe02 = (CanCluPe02) iVIMessage;
            if (canCluPe02.cfCluAvgFcu >= 0) {
                this.cfCluAvgFcu = canCluPe02.cfCluAvgFcu;
            }
            if (canCluPe02.cfCluAvgFcl >= 0) {
                this.cfCluAvgFcl = canCluPe02.cfCluAvgFcl;
            }
            if (canCluPe02.cfCluTermAvgSync >= 0) {
                this.cfCluTermAvgSync = canCluPe02.cfCluTermAvgSync;
            }
            if (canCluPe02.cfCluEcoDriveInf >= 0) {
                this.cfCluEcoDriveInf = canCluPe02.cfCluEcoDriveInf;
            }
            if (canCluPe02.cfCluTermAvgFci >= 0) {
                this.cfCluTermAvgFci = canCluPe02.cfCluTermAvgFci;
            }
            if (canCluPe02.cfCluEcoScore >= 0) {
                this.cfCluEcoScore = canCluPe02.cfCluEcoScore;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cfCluAvgFcu);
        parcel.writeInt(this.cfCluAvgFcl);
        parcel.writeInt(this.cfCluTermAvgSync);
        parcel.writeInt(this.cfCluEcoDriveInf);
        parcel.writeInt(this.cfCluTermAvgFci);
        parcel.writeInt(this.cfCluEcoScore);
    }
}
