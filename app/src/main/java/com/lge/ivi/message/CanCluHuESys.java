package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanCluHuESys extends IVIMessage {
    public int cluCanVersionMajor = -1;
    public int cluCanVersionMinor = -1;
    public int cluHwVersionMajor = -1;
    public int cluHwVersionMinor = -1;
    public int cluSwVersionMajor = -1;
    public int cluSwVersionMinor = -1;

    public  static final class CluCanVersionMajor {
        public static final int INVALID = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public  static final class CluCanVersionMinor {
        public static final int INVALID = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public  static final class CluHwVersionMajor {
        public static final int INVALID = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluHwVersionMinor {
        public static final int INVALID = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluSwVersionMajor {
        public static final int INVALID = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluSwVersionMinor {
        public static final int INVALID = 255;

        public static String valueToString(int i) {
            switch (i) {
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) (this.cluSwVersionMajor & 255);
        bArr[1] = (byte) (this.cluSwVersionMinor & 255);
        bArr[2] = (byte) (this.cluCanVersionMajor & 255);
        bArr[3] = (byte) (this.cluCanVersionMinor & 255);
        bArr[6] = (byte) (this.cluHwVersionMajor & 255);
        bArr[7] = (byte) (this.cluHwVersionMinor & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_HU_E_SYS.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.cluSwVersionMajor = 255;
        this.cluSwVersionMinor = 255;
        this.cluCanVersionMajor = 255;
        this.cluCanVersionMinor = 255;
        this.cluHwVersionMajor = 255;
        this.cluHwVersionMinor = 255;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluHuESys", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.cluSwVersionMajor = (bArr[0] >>> 0) & 255;
        this.cluSwVersionMinor = (bArr[1] >>> 0) & 255;
        this.cluCanVersionMajor = (bArr[2] >>> 0) & 255;
        this.cluCanVersionMinor = (bArr[3] >>> 0) & 255;
        this.cluHwVersionMajor = (bArr[6] >>> 0) & 255;
        this.cluHwVersionMinor = (bArr[7] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cluSwVersionMajor = parcel.readInt();
        this.cluSwVersionMinor = parcel.readInt();
        this.cluCanVersionMajor = parcel.readInt();
        this.cluCanVersionMinor = parcel.readInt();
        this.cluHwVersionMajor = parcel.readInt();
        this.cluHwVersionMinor = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluHuESys(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_HU_E_SYS.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cluSwVersionMajor=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluSwVersionMajor));
        stringBuffer.append("(" + CluSwVersionMajor.valueToString(this.cluSwVersionMajor) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluSwVersionMinor=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluSwVersionMinor));
        stringBuffer.append("(" + CluSwVersionMinor.valueToString(this.cluSwVersionMinor) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluCanVersionMajor=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluCanVersionMajor));
        stringBuffer.append("(" + CluCanVersionMajor.valueToString(this.cluCanVersionMajor) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluCanVersionMinor=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluCanVersionMinor));
        stringBuffer.append("(" + CluCanVersionMinor.valueToString(this.cluCanVersionMinor) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluHwVersionMajor=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluHwVersionMajor));
        stringBuffer.append("(" + CluHwVersionMajor.valueToString(this.cluHwVersionMajor) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluHwVersionMinor=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluHwVersionMinor));
        stringBuffer.append("(" + CluHwVersionMinor.valueToString(this.cluHwVersionMinor) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluHuESys canCluHuESys = (CanCluHuESys) iVIMessage;
            if (canCluHuESys.cluSwVersionMajor >= 0) {
                this.cluSwVersionMajor = canCluHuESys.cluSwVersionMajor;
            }
            if (canCluHuESys.cluSwVersionMinor >= 0) {
                this.cluSwVersionMinor = canCluHuESys.cluSwVersionMinor;
            }
            if (canCluHuESys.cluCanVersionMajor >= 0) {
                this.cluCanVersionMajor = canCluHuESys.cluCanVersionMajor;
            }
            if (canCluHuESys.cluCanVersionMinor >= 0) {
                this.cluCanVersionMinor = canCluHuESys.cluCanVersionMinor;
            }
            if (canCluHuESys.cluHwVersionMajor >= 0) {
                this.cluHwVersionMajor = canCluHuESys.cluHwVersionMajor;
            }
            if (canCluHuESys.cluHwVersionMinor >= 0) {
                this.cluHwVersionMinor = canCluHuESys.cluHwVersionMinor;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cluSwVersionMajor);
        parcel.writeInt(this.cluSwVersionMinor);
        parcel.writeInt(this.cluCanVersionMajor);
        parcel.writeInt(this.cluCanVersionMinor);
        parcel.writeInt(this.cluHwVersionMajor);
        parcel.writeInt(this.cluHwVersionMinor);
    }
}
