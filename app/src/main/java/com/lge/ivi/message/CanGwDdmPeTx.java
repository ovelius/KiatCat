package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanGwDdmPeTx extends IVIMessage {
    public int cAstDoorStatus = -1;
    public int cDrvDoorStatus = -1;
    public int cOsMirrorStatus = -1;
    public int cRlDoorStatus = -1;
    public int cRrDoorStatus = -1;
    public int cTrunkStatus = -1;

    public static final class CAstDoorStatus {
        public static final int CLOSE = 0;
        public static final int INVALID = 3;
        public static final int OPEN = 1;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "CLOSE";
                case 1:
                    return "OPEN";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CDrvDoorStatus {
        public static final int CLOSE = 0;
        public static final int INVALID = 3;
        public static final int OPEN = 1;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "CLOSE";
                case 1:
                    return "OPEN";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class COsMirrorStatus {
        public static final int FOLD = 1;
        public static final int INVALID = 3;
        public static final int STOP = 0;
        public static final int UNFOLD = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "STOP";
                case 1:
                    return "FOLD";
                case 2:
                    return "UNFOLD";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CRlDoorStatus {
        public static final int CLOSE = 0;
        public static final int INVALID = 3;
        public static final int OPEN = 1;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "CLOSE";
                case 1:
                    return "OPEN";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CRrDoorStatus {
        public static final int CLOSE = 0;
        public static final int INVALID = 3;
        public static final int OPEN = 1;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "CLOSE";
                case 1:
                    return "OPEN";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CTrunkStatus {
        public static final int CLOSED = 0;
        public static final int INVALID = 3;
        public static final int OPENED = 1;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "CLOSED";
                case 1:
                    return "OPENED";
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
        bArr[0] = (byte) ((this.cRrDoorStatus & 3) << 6);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cRlDoorStatus & 3) << 4)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cAstDoorStatus & 3) << 2)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cDrvDoorStatus & 3) << 0)));
        bArr[1] = (byte) ((this.cOsMirrorStatus & 3) << 2);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.cTrunkStatus & 3) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_GW_DDM_PE_TX.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.cRrDoorStatus = 3;
        this.cRlDoorStatus = 3;
        this.cAstDoorStatus = 3;
        this.cDrvDoorStatus = 3;
        this.cOsMirrorStatus = 3;
        this.cTrunkStatus = 3;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanGwDdmPeTx", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.cRrDoorStatus = (bArr[0] >>> 6) & 3;
        this.cRlDoorStatus = (bArr[0] >>> 4) & 3;
        this.cAstDoorStatus = (bArr[0] >>> 2) & 3;
        this.cDrvDoorStatus = (bArr[0] >>> 0) & 3;
        this.cOsMirrorStatus = (bArr[1] >>> 2) & 3;
        this.cTrunkStatus = (bArr[1] >>> 0) & 3;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cRrDoorStatus = parcel.readInt();
        this.cRlDoorStatus = parcel.readInt();
        this.cAstDoorStatus = parcel.readInt();
        this.cDrvDoorStatus = parcel.readInt();
        this.cOsMirrorStatus = parcel.readInt();
        this.cTrunkStatus = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanGwDdmPeTx(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_GW_DDM_PE_TX.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cRrDoorStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.cRrDoorStatus));
        stringBuffer.append("(" + CRrDoorStatus.valueToString(this.cRrDoorStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cRlDoorStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.cRlDoorStatus));
        stringBuffer.append("(" + CRlDoorStatus.valueToString(this.cRlDoorStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cAstDoorStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.cAstDoorStatus));
        stringBuffer.append("(" + CAstDoorStatus.valueToString(this.cAstDoorStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cDrvDoorStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.cDrvDoorStatus));
        stringBuffer.append("(" + CDrvDoorStatus.valueToString(this.cDrvDoorStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cOsMirrorStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.cOsMirrorStatus));
        stringBuffer.append("(" + COsMirrorStatus.valueToString(this.cOsMirrorStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cTrunkStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.cTrunkStatus));
        stringBuffer.append("(" + CTrunkStatus.valueToString(this.cTrunkStatus) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanGwDdmPeTx canGwDdmPeTx = (CanGwDdmPeTx) iVIMessage;
            if (canGwDdmPeTx.cRrDoorStatus >= 0) {
                this.cRrDoorStatus = canGwDdmPeTx.cRrDoorStatus;
            }
            if (canGwDdmPeTx.cRlDoorStatus >= 0) {
                this.cRlDoorStatus = canGwDdmPeTx.cRlDoorStatus;
            }
            if (canGwDdmPeTx.cAstDoorStatus >= 0) {
                this.cAstDoorStatus = canGwDdmPeTx.cAstDoorStatus;
            }
            if (canGwDdmPeTx.cDrvDoorStatus >= 0) {
                this.cDrvDoorStatus = canGwDdmPeTx.cDrvDoorStatus;
            }
            if (canGwDdmPeTx.cOsMirrorStatus >= 0) {
                this.cOsMirrorStatus = canGwDdmPeTx.cOsMirrorStatus;
            }
            if (canGwDdmPeTx.cTrunkStatus >= 0) {
                this.cTrunkStatus = canGwDdmPeTx.cTrunkStatus;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cRrDoorStatus);
        parcel.writeInt(this.cRlDoorStatus);
        parcel.writeInt(this.cAstDoorStatus);
        parcel.writeInt(this.cDrvDoorStatus);
        parcel.writeInt(this.cOsMirrorStatus);
        parcel.writeInt(this.cTrunkStatus);
    }
}
