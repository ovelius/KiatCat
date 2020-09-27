package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;
import com.lge.ivi.upgrade.IviUpgrade;

public final class CanGwChassisPe1 extends IVIMessage {
    public int cCluAltLStatus = -1;
    public int cInhibitState = -1;
    public int cPBrakeStatus = -1;

    public static final class CCluAltLStatus {
        public static final int INVALID = 3;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f573ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CInhibitState {

        /* renamed from: D */
        public static final int f574D = 5;
        public static final int DS_MODE = 4;
        public static final int FAULT = 15;
        public static final int GEAR_2 = 2;
        public static final int GEAR_3 = 3;
        public static final int INTERMEDIATE_POSITION = 14;

        /* renamed from: L */
        public static final int f575L = 1;

        /* renamed from: N */
        public static final int f576N = 6;
        public static final int NONE_EOL_DATA = 13;
        public static final int NOT_DISPLAY_AT_CLUSTER = 9;

        /* renamed from: P */
        public static final int f577P = 0;
        public static final int PADDLE_SHIFT = 12;

        /* renamed from: R */
        public static final int f578R = 7;
        public static final int SPORTSMODE_MANUALSHIFT = 8;
        public static final int SUB_ROM_COMMUNICATION = 10;
        public static final int SUB_ROM_COMMUNICATION_ERROR = 11;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "P";
                case 1:
                    return "L";
                case 2:
                    return "GEAR_2";
                case 3:
                    return "GEAR_3";
                case 4:
                    return "DS_MODE";
                case 5:
                    return IviUpgrade.STR_DIS_ABLE;
                case 6:
                    return "N";
                case 7:
                    return "R";
                case 8:
                    return "SPORTSMODE_MANUALSHIFT";
                case 9:
                    return "NOT_DISPLAY_AT_CLUSTER";
                case 10:
                    return "SUB_ROM_COMMUNICATION";
                case 11:
                    return "SUB_ROM_COMMUNICATION_ERROR";
                case 12:
                    return "PADDLE_SHIFT";
                case 13:
                    return "NONE_EOL_DATA";
                case 14:
                    return "INTERMEDIATE_POSITION";
                case 15:
                    return "FAULT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CPBrakeStatus {
        public static final int INVALID = 3;
        public static final int NULL = 0;
        public static final int OFF = 1;

        /* renamed from: ON */
        public static final int f579ON = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NULL";
                case 1:
                    return "OFF";
                case 2:
                    return "ON";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.cCluAltLStatus & 3) << 6);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cPBrakeStatus & 3) << 4)));
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.cInhibitState & 15) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_GW_CHASSIS_PE_1.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.cCluAltLStatus = 3;
        this.cPBrakeStatus = 3;
        this.cInhibitState = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanGwChassisPe1", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.cCluAltLStatus = (bArr[0] >>> 6) & 3;
        this.cPBrakeStatus = (bArr[0] >>> 4) & 3;
        this.cInhibitState = (bArr[0] >>> 0) & 15;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cCluAltLStatus = parcel.readInt();
        this.cPBrakeStatus = parcel.readInt();
        this.cInhibitState = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanGwChassisPe1(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_GW_CHASSIS_PE_1.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cCluAltLStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.cCluAltLStatus));
        stringBuffer.append("(" + CCluAltLStatus.valueToString(this.cCluAltLStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cPBrakeStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.cPBrakeStatus));
        stringBuffer.append("(" + CPBrakeStatus.valueToString(this.cPBrakeStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cInhibitState=");
        stringBuffer.append("0x" + Integer.toHexString(this.cInhibitState));
        stringBuffer.append("(" + CInhibitState.valueToString(this.cInhibitState) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanGwChassisPe1 canGwChassisPe1 = (CanGwChassisPe1) iVIMessage;
            if (canGwChassisPe1.cCluAltLStatus >= 0) {
                this.cCluAltLStatus = canGwChassisPe1.cCluAltLStatus;
            }
            if (canGwChassisPe1.cPBrakeStatus >= 0) {
                this.cPBrakeStatus = canGwChassisPe1.cPBrakeStatus;
            }
            if (canGwChassisPe1.cInhibitState >= 0) {
                this.cInhibitState = canGwChassisPe1.cInhibitState;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cCluAltLStatus);
        parcel.writeInt(this.cPBrakeStatus);
        parcel.writeInt(this.cInhibitState);
    }
}
