package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanCluPe01 extends IVIMessage {
    public int cCluActiveEcoSw = -1;
    public int cDetent = -1;
    public int cDriverDoorSwitch = -1;
    public int cDrivingModeOn = -1;
    public int cDrivingModeState = -1;
    public int cfCluLowFuelWarning = -1;
    public int cluCurrentDispState = -1;
    public int cluPowerInfo = -1;
    public int cluRegion = -1;
    public int cluRheostatLevel = -1;
    public int cluType = -1;
    public int cluVersionMajor = -1;
    public int cluVersionMinor = -1;

    public static final class CCluActiveEcoSw {
        public static final int DEFAULT = 0;
        public static final int INVALID = 3;
        public static final int OFF = 1;

        /* renamed from: ON */
        public static final int f538ON = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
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

    public static final class CDetent {
        public static final int DEFAULT = 0;
        public static final int INVALID = 3;
        public static final int OFF = 1;

        /* renamed from: ON */
        public static final int f539ON = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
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

    public static final class CDriverDoorSwitch {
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

    public static final class CDrivingModeOn {
        public static final int INVALID = 3;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f540ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CDrivingModeState {
        public static final int COMFORT = 5;
        public static final int DEFAULT = 0;
        public static final int ECO = 3;
        public static final int INVALID = 7;
        public static final int NORMAL = 1;
        public static final int RESERVED = 6;
        public static final int SNOW = 4;
        public static final int SPORT = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "NORMAL";
                case 2:
                    return "SPORT";
                case 3:
                    return "ECO";
                case 4:
                    return "SNOW";
                case 5:
                    return "COMFORT";
                case 6:
                    return "RESERVED";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CfCluLowFuelWarning {
        public static final int INVALID = 3;
        public static final int LOW_FUEL_WARNING = 1;
        public static final int NOT_USED = 2;
        public static final int OFF = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "LOW_FUEL_WARNING";
                case 2:
                    return "NOT_USED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluCurrentDispState {
        public static final int INVALID = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluPowerInfo {
        public static final int IGN = 1;
        public static final int INVALID = 3;
        public static final int OFF = 0;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "IGN";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluRegion {
        public static final int INVALID = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluRheostatLevel {
        public static final int DETENT = 21;
        public static final int INVALID = 31;
        public static final int RESERVED = 0;
        public static final int RESET_VALUE = 20;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "RESERVED";
                case 20:
                    return "RESET_VALUE";
                case 21:
                    return "DETENT";
                case 31:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluType {
        public static final int INVALID = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluVersionMajor {
        public static final int INVALID = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CluVersionMinor {
        public static final int INVALID = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) (this.cluType & 255);
        bArr[1] = (byte) (this.cluRegion & 255);
        bArr[2] = (byte) (this.cluVersionMinor & 255);
        bArr[3] = (byte) (this.cluVersionMajor & 255);
        bArr[4] = (byte) (this.cluCurrentDispState & 255);
        bArr[5] = (byte) ((this.cluPowerInfo & 3) << 5);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.cfCluLowFuelWarning & 3) << 3)));
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.cDriverDoorSwitch & 3) << 0)));
        bArr[6] = (byte) ((this.cluRheostatLevel & 31) << 3);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.cDrivingModeState & 7) << 0)));
        bArr[7] = (byte) ((this.cDrivingModeOn & 3) << 4);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cDetent & 3) << 2)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.cCluActiveEcoSw & 3) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_PE_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.cluType = 3;
        this.cluRegion = 3;
        this.cluVersionMinor = 3;
        this.cluVersionMajor = 3;
        this.cluCurrentDispState = 3;
        this.cluPowerInfo = 3;
        this.cfCluLowFuelWarning = 3;
        this.cDriverDoorSwitch = 3;
        this.cluRheostatLevel = 31;
        this.cDrivingModeState = 7;
        this.cDrivingModeOn = 3;
        this.cDetent = 3;
        this.cCluActiveEcoSw = 3;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluPe01", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.cluType = (bArr[0] >>> 0) & 255;
        this.cluRegion = (bArr[1] >>> 0) & 255;
        this.cluVersionMinor = (bArr[2] >>> 0) & 255;
        this.cluVersionMajor = (bArr[3] >>> 0) & 255;
        this.cluCurrentDispState = (bArr[4] >>> 0) & 255;
        this.cluPowerInfo = (bArr[5] >>> 5) & 3;
        this.cfCluLowFuelWarning = (bArr[5] >>> 3) & 3;
        this.cDriverDoorSwitch = (bArr[5] >>> 0) & 3;
        this.cluRheostatLevel = (bArr[6] >>> 3) & 31;
        this.cDrivingModeState = (bArr[6] >>> 0) & 7;
        this.cDrivingModeOn = (bArr[7] >>> 4) & 3;
        this.cDetent = (bArr[7] >>> 2) & 3;
        this.cCluActiveEcoSw = (bArr[7] >>> 0) & 3;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cluType = parcel.readInt();
        this.cluRegion = parcel.readInt();
        this.cluVersionMinor = parcel.readInt();
        this.cluVersionMajor = parcel.readInt();
        this.cluCurrentDispState = parcel.readInt();
        this.cluPowerInfo = parcel.readInt();
        this.cfCluLowFuelWarning = parcel.readInt();
        this.cDriverDoorSwitch = parcel.readInt();
        this.cluRheostatLevel = parcel.readInt();
        this.cDrivingModeState = parcel.readInt();
        this.cDrivingModeOn = parcel.readInt();
        this.cDetent = parcel.readInt();
        this.cCluActiveEcoSw = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluPe01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_PE_01.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cluType=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluType));
        stringBuffer.append("(" + CluType.valueToString(this.cluType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluRegion=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluRegion));
        stringBuffer.append("(" + CluRegion.valueToString(this.cluRegion) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluVersionMinor=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluVersionMinor));
        stringBuffer.append("(" + CluVersionMinor.valueToString(this.cluVersionMinor) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluVersionMajor=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluVersionMajor));
        stringBuffer.append("(" + CluVersionMajor.valueToString(this.cluVersionMajor) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluCurrentDispState=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluCurrentDispState));
        stringBuffer.append("(" + CluCurrentDispState.valueToString(this.cluCurrentDispState) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluPowerInfo=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluPowerInfo));
        stringBuffer.append("(" + CluPowerInfo.valueToString(this.cluPowerInfo) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cfCluLowFuelWarning=");
        stringBuffer.append("0x" + Integer.toHexString(this.cfCluLowFuelWarning));
        stringBuffer.append("(" + CfCluLowFuelWarning.valueToString(this.cfCluLowFuelWarning) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cDriverDoorSwitch=");
        stringBuffer.append("0x" + Integer.toHexString(this.cDriverDoorSwitch));
        stringBuffer.append("(" + CDriverDoorSwitch.valueToString(this.cDriverDoorSwitch) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cluRheostatLevel=");
        stringBuffer.append("0x" + Integer.toHexString(this.cluRheostatLevel));
        stringBuffer.append("(" + CluRheostatLevel.valueToString(this.cluRheostatLevel) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cDrivingModeState=");
        stringBuffer.append("0x" + Integer.toHexString(this.cDrivingModeState));
        stringBuffer.append("(" + CDrivingModeState.valueToString(this.cDrivingModeState) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cDrivingModeOn=");
        stringBuffer.append("0x" + Integer.toHexString(this.cDrivingModeOn));
        stringBuffer.append("(" + CDrivingModeOn.valueToString(this.cDrivingModeOn) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cDetent=");
        stringBuffer.append("0x" + Integer.toHexString(this.cDetent));
        stringBuffer.append("(" + CDetent.valueToString(this.cDetent) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("cCluActiveEcoSw=");
        stringBuffer.append("0x" + Integer.toHexString(this.cCluActiveEcoSw));
        stringBuffer.append("(" + CCluActiveEcoSw.valueToString(this.cCluActiveEcoSw) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluPe01 canCluPe01 = (CanCluPe01) iVIMessage;
            if (canCluPe01.cluType >= 0) {
                this.cluType = canCluPe01.cluType;
            }
            if (canCluPe01.cluRegion >= 0) {
                this.cluRegion = canCluPe01.cluRegion;
            }
            if (canCluPe01.cluVersionMinor >= 0) {
                this.cluVersionMinor = canCluPe01.cluVersionMinor;
            }
            if (canCluPe01.cluVersionMajor >= 0) {
                this.cluVersionMajor = canCluPe01.cluVersionMajor;
            }
            if (canCluPe01.cluCurrentDispState >= 0) {
                this.cluCurrentDispState = canCluPe01.cluCurrentDispState;
            }
            if (canCluPe01.cluPowerInfo >= 0) {
                this.cluPowerInfo = canCluPe01.cluPowerInfo;
            }
            if (canCluPe01.cfCluLowFuelWarning >= 0) {
                this.cfCluLowFuelWarning = canCluPe01.cfCluLowFuelWarning;
            }
            if (canCluPe01.cDriverDoorSwitch >= 0) {
                this.cDriverDoorSwitch = canCluPe01.cDriverDoorSwitch;
            }
            if (canCluPe01.cluRheostatLevel >= 0) {
                this.cluRheostatLevel = canCluPe01.cluRheostatLevel;
            }
            if (canCluPe01.cDrivingModeState >= 0) {
                this.cDrivingModeState = canCluPe01.cDrivingModeState;
            }
            if (canCluPe01.cDrivingModeOn >= 0) {
                this.cDrivingModeOn = canCluPe01.cDrivingModeOn;
            }
            if (canCluPe01.cDetent >= 0) {
                this.cDetent = canCluPe01.cDetent;
            }
            if (canCluPe01.cCluActiveEcoSw >= 0) {
                this.cCluActiveEcoSw = canCluPe01.cCluActiveEcoSw;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cluType);
        parcel.writeInt(this.cluRegion);
        parcel.writeInt(this.cluVersionMinor);
        parcel.writeInt(this.cluVersionMajor);
        parcel.writeInt(this.cluCurrentDispState);
        parcel.writeInt(this.cluPowerInfo);
        parcel.writeInt(this.cfCluLowFuelWarning);
        parcel.writeInt(this.cDriverDoorSwitch);
        parcel.writeInt(this.cluRheostatLevel);
        parcel.writeInt(this.cDrivingModeState);
        parcel.writeInt(this.cDrivingModeOn);
        parcel.writeInt(this.cDetent);
        parcel.writeInt(this.cCluActiveEcoSw);
    }
}
