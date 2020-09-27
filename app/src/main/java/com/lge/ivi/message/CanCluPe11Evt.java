package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanCluPe11Evt extends IVIMessage {
    public int naviBusSpdTrap = -1;
    public int naviCurveWarning = -1;
    public int naviFixedSpdTrap = -1;
    public int naviMergeWarning = -1;
    public int naviMobileSpdTrap = -1;
    public int naviNonSpdTrap = -1;
    public int naviOverSpdAlarm = -1;
    public int naviSpdInfoType = -1;
    public int naviSpdLimit = -1;
    public int naviSpdLimitType = -1;
    public int naviSpdLimitUnit = -1;
    public int naviSpdRedLightTrap = -1;
    public int naviWarningZone = -1;

    public static final class NaviBusSpdTrap {
        public static final int INVALID = 15;
        public static final int NONE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviCurveWarning {
        public static final int CURVE_CONTINUOUSLY = 5;
        public static final int INVALID = 15;
        public static final int LEFT = 2;
        public static final int LEFT_CURVE_CONTINUOUSLY = 4;
        public static final int NONE = 0;
        public static final int RIGHT = 1;
        public static final int RIGHT_CURVE_CONTINUOUSLY = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "RIGHT";
                case 2:
                    return "LEFT";
                case 3:
                    return "RIGHT_CURVE_CONTINUOUSLY";
                case 4:
                    return "LEFT_CURVE_CONTINUOUSLY";
                case 5:
                    return "CURVE_CONTINUOUSLY";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviFixedSpdTrap {
        public static final int INVALID = 15;
        public static final int NONE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviMergeWarning {
        public static final int INVALID = 3;
        public static final int LEFT_MERGE = 2;
        public static final int NONE = 0;
        public static final int RIGHT_MERGE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "RIGHT_MERGE";
                case 2:
                    return "LEFT_MERGE";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviMobileSpdTrap {
        public static final int INVALID = 15;
        public static final int NONE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviNonSpdTrap {
        public static final int BADLOADED_TRAP = 6;
        public static final int BUS_ONLY_TRAP = 2;
        public static final int CUT_IN_TRAP = 3;
        public static final int INTERSECTION_BLOCK_TRAP = 10;
        public static final int INVALID = 31;
        public static final int NONE = 0;
        public static final int OTHERS = 13;
        public static final int OVERLOADED_TRAP = 5;
        public static final int PARKING_TRAP = 4;
        public static final int PLATE_RECOGN_CAMERA = 8;
        public static final int RAMP_METERING_TRAP = 11;
        public static final int RED_LIGHT_TRAP = 1;
        public static final int SHOULDER_TRAP = 7;
        public static final int TRAFFIC_CAMERA = 9;
        public static final int USER_REGISTERED_CAMERA = 12;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "RED_LIGHT_TRAP";
                case 2:
                    return "BUS_ONLY_TRAP";
                case 3:
                    return "CUT_IN_TRAP";
                case 4:
                    return "PARKING_TRAP";
                case 5:
                    return "OVERLOADED_TRAP";
                case 6:
                    return "BADLOADED_TRAP";
                case 7:
                    return "SHOULDER_TRAP";
                case 8:
                    return "PLATE_RECOGN_CAMERA";
                case 9:
                    return "TRAFFIC_CAMERA";
                case 10:
                    return "INTERSECTION_BLOCK_TRAP";
                case 11:
                    return "RAMP_METERING_TRAP";
                case 12:
                    return "USER_REGISTERED_CAMERA";
                case 13:
                    return "OTHERS";
                case 31:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviOverSpdAlarm {
        public static final int ALARM = 1;
        public static final int INVALID = 3;
        public static final int NONE = 0;
        public static final int RESERVED = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "ALARM";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviSpdInfoType {
        public static final int BUS_SPEED_TRAP = 7;
        public static final int BUS_SPEED_TRAP_NO_INFO = 8;
        public static final int FIXED_SPEED_TRAP = 1;
        public static final int FIXED_SPEED_TRAP_NO_INFO = 2;
        public static final int INVALID = 15;
        public static final int MOBILE_SPEED_TRAP = 3;
        public static final int MOBILE_SPEED_TRAP_NO_INFO = 4;
        public static final int OFF = 0;
        public static final int SPEED_LIMIT_SCHOOL_ZONE_TYPE_1 = 10;
        public static final int SPEED_LIMIT_SCHOOL_ZONE_TYPE_2 = 12;
        public static final int SPEED_LIMIT_TYPE_1 = 9;
        public static final int SPEED_LIMIT_TYPE_2 = 11;
        public static final int SPEED_RED_LIGHT_TRAP = 5;
        public static final int SPEED_RED_LIGHT_TRAP_NO_INFO = 6;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "FIXED_SPEED_TRAP";
                case 2:
                    return "FIXED_SPEED_TRAP_NO_INFO";
                case 3:
                    return "MOBILE_SPEED_TRAP";
                case 4:
                    return "MOBILE_SPEED_TRAP_NO_INFO";
                case 5:
                    return "SPEED_RED_LIGHT_TRAP";
                case 6:
                    return "SPEED_RED_LIGHT_TRAP_NO_INFO";
                case 7:
                    return "BUS_SPEED_TRAP";
                case 8:
                    return "BUS_SPEED_TRAP_NO_INFO";
                case 9:
                    return "SPEED_LIMIT_TYPE_1";
                case 10:
                    return "SPEED_LIMIT_SCHOOL_ZONE_TYPE_1";
                case 11:
                    return "SPEED_LIMIT_TYPE_2";
                case 12:
                    return "SPEED_LIMIT_SCHOOL_ZONE_TYPE_2";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviSpdLimit {
        public static final int INVALID = 255;
        public static final int NONE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviSpdLimitType {
        public static final int CANADA = 2;
        public static final int INVALID = 3;
        public static final int NONE = 0;

        /* renamed from: US */
        public static final int f572US = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "US";
                case 2:
                    return "CANADA";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviSpdLimitUnit {
        public static final int INVALID = 3;
        public static final int KILOMETER = 1;
        public static final int MILE = 2;
        public static final int NONE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "KILOMETER";
                case 2:
                    return "MILE";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviSpdRedLightTrap {
        public static final int INVALID = 15;
        public static final int NONE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NaviWarningZone {
        public static final int BLACK_SPOT = 1;
        public static final int BOTTLENECK = 9;
        public static final int DOWNHILL = 6;
        public static final int FALLING_ROCKS = 3;
        public static final int FOGGY_AREA = 5;
        public static final int INVALID = 15;
        public static final int NONE = 0;
        public static final int RAILWAY_CROSSING = 4;
        public static final int ROADKILL = 7;
        public static final int SCHOOL_ZONE = 2;
        public static final int SPEED_BUMP = 8;
        public static final int UNDER_CONSTRUCTION = 10;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "BLACK_SPOT";
                case 2:
                    return "SCHOOL_ZONE";
                case 3:
                    return "FALLING_ROCKS";
                case 4:
                    return "RAILWAY_CROSSING";
                case 5:
                    return "FOGGY_AREA";
                case 6:
                    return "DOWNHILL";
                case 7:
                    return "ROADKILL";
                case 8:
                    return "SPEED_BUMP";
                case 9:
                    return "BOTTLENECK";
                case 10:
                    return "UNDER_CONSTRUCTION";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.naviMobileSpdTrap & 15) << 4);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.naviFixedSpdTrap & 15) << 0)));
        bArr[1] = (byte) ((this.naviSpdRedLightTrap & 15) << 4);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.naviOverSpdAlarm & 3) << 2)));
        bArr[2] = (byte) ((this.naviNonSpdTrap & 31) << 0);
        bArr[3] = (byte) ((this.naviWarningZone & 15) << 0);
        bArr[4] = (byte) ((this.naviCurveWarning & 15) << 4);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.naviMergeWarning & 3) << 0)));
        bArr[5] = (byte) ((this.naviBusSpdTrap & 15) << 0);
        bArr[6] = (byte) ((this.naviSpdInfoType & 15) << 4);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.naviSpdLimitUnit & 3) << 2)));
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.naviSpdLimitType & 3) << 0)));
        bArr[7] = (byte) (this.naviSpdLimit & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_PE_11_EVT.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.naviMobileSpdTrap = 15;
        this.naviFixedSpdTrap = 15;
        this.naviSpdRedLightTrap = 15;
        this.naviOverSpdAlarm = 3;
        this.naviNonSpdTrap = 31;
        this.naviWarningZone = 15;
        this.naviCurveWarning = 15;
        this.naviMergeWarning = 3;
        this.naviBusSpdTrap = 15;
        this.naviSpdInfoType = 15;
        this.naviSpdLimitUnit = 3;
        this.naviSpdLimitType = 3;
        this.naviSpdLimit = 255;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluPe11Evt", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.naviMobileSpdTrap = (bArr[0] >>> 4) & 15;
        this.naviFixedSpdTrap = (bArr[0] >>> 0) & 15;
        this.naviSpdRedLightTrap = (bArr[1] >>> 4) & 15;
        this.naviOverSpdAlarm = (bArr[1] >>> 2) & 3;
        this.naviNonSpdTrap = (bArr[2] >>> 0) & 31;
        this.naviWarningZone = (bArr[3] >>> 0) & 15;
        this.naviCurveWarning = (bArr[4] >>> 4) & 15;
        this.naviMergeWarning = (bArr[4] >>> 0) & 3;
        this.naviBusSpdTrap = (bArr[5] >>> 0) & 15;
        this.naviSpdInfoType = (bArr[6] >>> 4) & 15;
        this.naviSpdLimitUnit = (bArr[6] >>> 2) & 3;
        this.naviSpdLimitType = (bArr[6] >>> 0) & 3;
        this.naviSpdLimit = (bArr[7] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.naviMobileSpdTrap = parcel.readInt();
        this.naviFixedSpdTrap = parcel.readInt();
        this.naviSpdRedLightTrap = parcel.readInt();
        this.naviOverSpdAlarm = parcel.readInt();
        this.naviNonSpdTrap = parcel.readInt();
        this.naviWarningZone = parcel.readInt();
        this.naviCurveWarning = parcel.readInt();
        this.naviMergeWarning = parcel.readInt();
        this.naviBusSpdTrap = parcel.readInt();
        this.naviSpdInfoType = parcel.readInt();
        this.naviSpdLimitUnit = parcel.readInt();
        this.naviSpdLimitType = parcel.readInt();
        this.naviSpdLimit = parcel.readInt();
    }

    public CanCluPe11Evt setNaviBusSpdTrap(int i) {
        this.naviBusSpdTrap = i;
        return this;
    }

    public CanCluPe11Evt setNaviCurveWarning(int i) {
        this.naviCurveWarning = i;
        return this;
    }

    public CanCluPe11Evt setNaviFixedSpdTrap(int i) {
        this.naviFixedSpdTrap = i;
        return this;
    }

    public CanCluPe11Evt setNaviMergeWarning(int i) {
        this.naviMergeWarning = i;
        return this;
    }

    public CanCluPe11Evt setNaviMobileSpdTrap(int i) {
        this.naviMobileSpdTrap = i;
        return this;
    }

    public CanCluPe11Evt setNaviNonSpdTrap(int i) {
        this.naviNonSpdTrap = i;
        return this;
    }

    public CanCluPe11Evt setNaviOverSpdAlarm(int i) {
        this.naviOverSpdAlarm = i;
        return this;
    }

    public CanCluPe11Evt setNaviSpdInfoType(int i) {
        this.naviSpdInfoType = i;
        return this;
    }

    public CanCluPe11Evt setNaviSpdLimit(int i) {
        this.naviSpdLimit = i;
        return this;
    }

    public CanCluPe11Evt setNaviSpdLimitType(int i) {
        this.naviSpdLimitType = i;
        return this;
    }

    public CanCluPe11Evt setNaviSpdLimitUnit(int i) {
        this.naviSpdLimitUnit = i;
        return this;
    }

    public CanCluPe11Evt setNaviSpdRedLightTrap(int i) {
        this.naviSpdRedLightTrap = i;
        return this;
    }

    public CanCluPe11Evt setNaviWarningZone(int i) {
        this.naviWarningZone = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluPe11Evt(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_PE_11_EVT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("naviMobileSpdTrap=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviMobileSpdTrap));
        stringBuffer.append("(" + NaviMobileSpdTrap.valueToString(this.naviMobileSpdTrap) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviFixedSpdTrap=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviFixedSpdTrap));
        stringBuffer.append("(" + NaviFixedSpdTrap.valueToString(this.naviFixedSpdTrap) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviSpdRedLightTrap=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviSpdRedLightTrap));
        stringBuffer.append("(" + NaviSpdRedLightTrap.valueToString(this.naviSpdRedLightTrap) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviOverSpdAlarm=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviOverSpdAlarm));
        stringBuffer.append("(" + NaviOverSpdAlarm.valueToString(this.naviOverSpdAlarm) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviNonSpdTrap=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviNonSpdTrap));
        stringBuffer.append("(" + NaviNonSpdTrap.valueToString(this.naviNonSpdTrap) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviWarningZone=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviWarningZone));
        stringBuffer.append("(" + NaviWarningZone.valueToString(this.naviWarningZone) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviCurveWarning=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviCurveWarning));
        stringBuffer.append("(" + NaviCurveWarning.valueToString(this.naviCurveWarning) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviMergeWarning=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviMergeWarning));
        stringBuffer.append("(" + NaviMergeWarning.valueToString(this.naviMergeWarning) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviBusSpdTrap=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviBusSpdTrap));
        stringBuffer.append("(" + NaviBusSpdTrap.valueToString(this.naviBusSpdTrap) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviSpdInfoType=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviSpdInfoType));
        stringBuffer.append("(" + NaviSpdInfoType.valueToString(this.naviSpdInfoType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviSpdLimitUnit=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviSpdLimitUnit));
        stringBuffer.append("(" + NaviSpdLimitUnit.valueToString(this.naviSpdLimitUnit) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviSpdLimitType=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviSpdLimitType));
        stringBuffer.append("(" + NaviSpdLimitType.valueToString(this.naviSpdLimitType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("naviSpdLimit=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviSpdLimit));
        stringBuffer.append("(" + NaviSpdLimit.valueToString(this.naviSpdLimit) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluPe11Evt canCluPe11Evt = (CanCluPe11Evt) iVIMessage;
            if (canCluPe11Evt.naviMobileSpdTrap >= 0) {
                this.naviMobileSpdTrap = canCluPe11Evt.naviMobileSpdTrap;
            }
            if (canCluPe11Evt.naviFixedSpdTrap >= 0) {
                this.naviFixedSpdTrap = canCluPe11Evt.naviFixedSpdTrap;
            }
            if (canCluPe11Evt.naviSpdRedLightTrap >= 0) {
                this.naviSpdRedLightTrap = canCluPe11Evt.naviSpdRedLightTrap;
            }
            if (canCluPe11Evt.naviOverSpdAlarm >= 0) {
                this.naviOverSpdAlarm = canCluPe11Evt.naviOverSpdAlarm;
            }
            if (canCluPe11Evt.naviNonSpdTrap >= 0) {
                this.naviNonSpdTrap = canCluPe11Evt.naviNonSpdTrap;
            }
            if (canCluPe11Evt.naviWarningZone >= 0) {
                this.naviWarningZone = canCluPe11Evt.naviWarningZone;
            }
            if (canCluPe11Evt.naviCurveWarning >= 0) {
                this.naviCurveWarning = canCluPe11Evt.naviCurveWarning;
            }
            if (canCluPe11Evt.naviMergeWarning >= 0) {
                this.naviMergeWarning = canCluPe11Evt.naviMergeWarning;
            }
            if (canCluPe11Evt.naviBusSpdTrap >= 0) {
                this.naviBusSpdTrap = canCluPe11Evt.naviBusSpdTrap;
            }
            if (canCluPe11Evt.naviSpdInfoType >= 0) {
                this.naviSpdInfoType = canCluPe11Evt.naviSpdInfoType;
            }
            if (canCluPe11Evt.naviSpdLimitUnit >= 0) {
                this.naviSpdLimitUnit = canCluPe11Evt.naviSpdLimitUnit;
            }
            if (canCluPe11Evt.naviSpdLimitType >= 0) {
                this.naviSpdLimitType = canCluPe11Evt.naviSpdLimitType;
            }
            if (canCluPe11Evt.naviSpdLimit >= 0) {
                this.naviSpdLimit = canCluPe11Evt.naviSpdLimit;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.naviMobileSpdTrap);
        parcel.writeInt(this.naviFixedSpdTrap);
        parcel.writeInt(this.naviSpdRedLightTrap);
        parcel.writeInt(this.naviOverSpdAlarm);
        parcel.writeInt(this.naviNonSpdTrap);
        parcel.writeInt(this.naviWarningZone);
        parcel.writeInt(this.naviCurveWarning);
        parcel.writeInt(this.naviMergeWarning);
        parcel.writeInt(this.naviBusSpdTrap);
        parcel.writeInt(this.naviSpdInfoType);
        parcel.writeInt(this.naviSpdLimitUnit);
        parcel.writeInt(this.naviSpdLimitType);
        parcel.writeInt(this.naviSpdLimit);
    }
}
