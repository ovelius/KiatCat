package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DatcPB01 extends IVIMessage {
    public int cInhibitD = -1;
    public int cInhibitN = -1;
    public int cInhibitP = -1;
    public int cInhibitR = -1;
    public int cWheelFl = -1;
    public int cWheelFr = -1;
    public int cWheelRl = -1;
    public int cWheelRr = -1;

    public static final class CInhibitD {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f591ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CInhibitN {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f592ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CInhibitP {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f593ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CInhibitR {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f594ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CWheelFl {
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

    public static final class CWheelFr {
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

    public static final class CWheelRl {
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

    public static final class CWheelRr {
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

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.cWheelFl >>> 4) & 255);
        bArr[1] = (byte) (((this.cWheelFl >>> 0) & 15) << 4);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.cWheelFr >>> 8) & 15)));
        bArr[2] = (byte) (((this.cWheelFr >>> 0) & 255) << 0);
        bArr[3] = (byte) ((this.cWheelRl >>> 4) & 255);
        bArr[4] = (byte) (((this.cWheelRl >>> 0) & 15) << 4);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.cWheelRr >>> 8) & 15)));
        bArr[5] = (byte) (((this.cWheelRr >>> 0) & 255) << 0);
        bArr[6] = (byte) ((this.cInhibitR & 1) << 3);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.cInhibitP & 1) << 2)));
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.cInhibitN & 1) << 1)));
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.cInhibitD & 1) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DATC_P_B_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.cWheelFl = 0;
        this.cWheelFr = 0;
        this.cWheelRl = 0;
        this.cWheelRr = 0;
        this.cInhibitR = 0;
        this.cInhibitP = 0;
        this.cInhibitN = 0;
        this.cInhibitD = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("DatcPB01", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.cWheelFl = (((bArr[0] >>> 0) & 255) << 4) | (((bArr[1] >>> 4) & 15) << 0);
        this.cWheelFr = (((bArr[1] >>> 0) & 15) << 8) | (((bArr[2] >>> 0) & 255) << 0);
        this.cWheelRl = (((bArr[3] >>> 0) & 255) << 4) | (((bArr[4] >>> 4) & 15) << 0);
        this.cWheelRr = (((bArr[4] >>> 0) & 15) << 8) | (((bArr[5] >>> 0) & 255) << 0);
        this.cInhibitR = (bArr[6] >>> 3) & 1;
        this.cInhibitP = (bArr[6] >>> 2) & 1;
        this.cInhibitN = (bArr[6] >>> 1) & 1;
        this.cInhibitD = (bArr[6] >>> 0) & 1;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cWheelFl = parcel.readInt();
        this.cWheelFr = parcel.readInt();
        this.cWheelRl = parcel.readInt();
        this.cWheelRr = parcel.readInt();
        this.cInhibitR = parcel.readInt();
        this.cInhibitP = parcel.readInt();
        this.cInhibitN = parcel.readInt();
        this.cInhibitD = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DatcPB01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DATC_P_B_01.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cWheelFl=");
        stringBuffer.append("0x" + Integer.toHexString(this.cWheelFl));
        stringBuffer.append("(" + CWheelFl.valueToString(this.cWheelFl) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cWheelFr=");
        stringBuffer.append("0x" + Integer.toHexString(this.cWheelFr));
        stringBuffer.append("(" + CWheelFr.valueToString(this.cWheelFr) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cWheelRl=");
        stringBuffer.append("0x" + Integer.toHexString(this.cWheelRl));
        stringBuffer.append("(" + CWheelRl.valueToString(this.cWheelRl) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cWheelRr=");
        stringBuffer.append("0x" + Integer.toHexString(this.cWheelRr));
        stringBuffer.append("(" + CWheelRr.valueToString(this.cWheelRr) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cInhibitR=");
        stringBuffer.append("0x" + Integer.toHexString(this.cInhibitR));
        stringBuffer.append("(" + CInhibitR.valueToString(this.cInhibitR) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cInhibitP=");
        stringBuffer.append("0x" + Integer.toHexString(this.cInhibitP));
        stringBuffer.append("(" + CInhibitP.valueToString(this.cInhibitP) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cInhibitN=");
        stringBuffer.append("0x" + Integer.toHexString(this.cInhibitN));
        stringBuffer.append("(" + CInhibitN.valueToString(this.cInhibitN) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cInhibitD=");
        stringBuffer.append("0x" + Integer.toHexString(this.cInhibitD));
        stringBuffer.append("(" + CInhibitD.valueToString(this.cInhibitD) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DatcPB01 datcPB01 = (DatcPB01) iVIMessage;
            if (datcPB01.cWheelFl >= 0) {
                this.cWheelFl = datcPB01.cWheelFl;
            }
            if (datcPB01.cWheelFr >= 0) {
                this.cWheelFr = datcPB01.cWheelFr;
            }
            if (datcPB01.cWheelRl >= 0) {
                this.cWheelRl = datcPB01.cWheelRl;
            }
            if (datcPB01.cWheelRr >= 0) {
                this.cWheelRr = datcPB01.cWheelRr;
            }
            if (datcPB01.cInhibitR >= 0) {
                this.cInhibitR = datcPB01.cInhibitR;
            }
            if (datcPB01.cInhibitP >= 0) {
                this.cInhibitP = datcPB01.cInhibitP;
            }
            if (datcPB01.cInhibitN >= 0) {
                this.cInhibitN = datcPB01.cInhibitN;
            }
            if (datcPB01.cInhibitD >= 0) {
                this.cInhibitD = datcPB01.cInhibitD;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cWheelFl);
        parcel.writeInt(this.cWheelFr);
        parcel.writeInt(this.cWheelRl);
        parcel.writeInt(this.cWheelRr);
        parcel.writeInt(this.cInhibitR);
        parcel.writeInt(this.cInhibitP);
        parcel.writeInt(this.cInhibitN);
        parcel.writeInt(this.cInhibitD);
    }
}
