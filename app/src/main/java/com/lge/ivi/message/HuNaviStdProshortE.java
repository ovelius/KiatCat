package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuNaviStdProshortE extends IVIMessage {
    public int proshortAccuracy = -1;
    public int proshortCountrolPoint = -1;
    public int proshortCyclicCounter = -1;
    public int proshortDistance = -1;
    public int proshortMessageType = -1;
    public int proshortOffset = -1;
    public int proshortPathIndex = -1;
    public int proshortProfileType = -1;
    public int proshortRetransmission = -1;
    public int proshortUpdate = -1;
    public int proshortValue0 = -1;
    public int proshortValue1 = -1;

    public static final class ProshortAccuracy {
        public static final int HIGH_ACCURACY = 0;
        public static final int LOW_ACCURACY = 2;
        public static final int MIDDLE_ACCURACY = 1;
        public static final int UNKNOWN = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "HIGH_ACCURACY";
                case 1:
                    return "MIDDLE_ACCURACY";
                case 2:
                    return "LOW_ACCURACY";
                case 3:
                    return "UNKNOWN";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class ProshortCountrolPoint {
        public static final int FALSE = 0;
        public static final int TRUE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "FALSE";
                case 1:
                    return "TRUE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class ProshortDistance {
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

    public static final class ProshortMessageType {
        public static final int INVALID = 7;
        public static final int META_DATA = 6;
        public static final int POSITION = 1;
        public static final int PROFILE_LONG = 5;
        public static final int PROFILE_SHORT = 4;
        public static final int RESERVED = 0;
        public static final int SEGMENT = 2;
        public static final int STUB = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "RESERVED";
                case 1:
                    return "POSITION";
                case 2:
                    return "SEGMENT";
                case 3:
                    return "STUB";
                case 4:
                    return "PROFILE_SHORT";
                case 5:
                    return "PROFILE_LONG";
                case 6:
                    return "META_DATA";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class ProshortOffset {
        public static final int INVALID = 8191;

        public static String valueToString(int i) {
            switch (i) {
                case 8191:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class ProshortProfileType {
        public static final int ALERT_INFORMATION_SECTION = 16;
        public static final int CURVATURE = 1;
        public static final int CURVATURE_AVERAGE_SPEED = 17;
        public static final int HEADING_CHANGE = 8;
        public static final int INVALID = 0;
        public static final int ROAD_ACCESSIBILITY = 5;
        public static final int ROAD_CONDITION = 6;
        public static final int ROUTE_NUMBER_TYPES = 2;
        public static final int SLOPE_LINEAR = 4;
        public static final int SLOPE_STEP = 3;
        public static final int VARIABLE_SPEED_SIGN_POSITION = 7;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "INVALID";
                case 1:
                    return "CURVATURE";
                case 2:
                    return "ROUTE_NUMBER_TYPES";
                case 3:
                    return "SLOPE_STEP";
                case 4:
                    return "SLOPE_LINEAR";
                case 5:
                    return "ROAD_ACCESSIBILITY";
                case 6:
                    return "ROAD_CONDITION";
                case 7:
                    return "VARIABLE_SPEED_SIGN_POSITION";
                case 8:
                    return "HEADING_CHANGE";
                case 16:
                    return "ALERT_INFORMATION_SECTION";
                case 17:
                    return "CURVATURE_AVERAGE_SPEED";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class ProshortRetransmission {
        public static final int FALSE = 0;
        public static final int TRUE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "FALSE";
                case 1:
                    return "TRUE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class ProshortUpdate {
        public static final int FALSE = 0;
        public static final int TRUE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "FALSE";
                case 1:
                    return "TRUE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class ProshortValue0 {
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

    public static final class ProshortValue1 {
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

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.proshortMessageType & 7) << 5);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.proshortOffset >>> 8) & 31)));
        bArr[1] = (byte) (((this.proshortOffset >>> 0) & 255) << 0);
        bArr[2] = (byte) ((this.proshortCyclicCounter & 3) << 6);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.proshortPathIndex & 63) << 0)));
        bArr[3] = (byte) ((this.proshortAccuracy & 3) << 6);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.proshortDistance >>> 4) & 63)));
        bArr[4] = (byte) (((this.proshortDistance >>> 0) & 15) << 4);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.proshortValue0 >>> 6) & 15)));
        bArr[5] = (byte) (((this.proshortValue0 >>> 0) & 63) << 2);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.proshortValue1 >>> 8) & 3)));
        bArr[6] = (byte) (((this.proshortValue1 >>> 0) & 255) << 0);
        bArr[7] = (byte) ((this.proshortProfileType & 31) << 3);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.proshortCountrolPoint & 1) << 2)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.proshortRetransmission & 1) << 1)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.proshortUpdate & 1) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_NAVI_STD_PROSHORT_E.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.proshortMessageType = 7;
        this.proshortOffset = 8191;
        this.proshortCyclicCounter = 0;
        this.proshortPathIndex = 0;
        this.proshortAccuracy = 0;
        this.proshortDistance = 1023;
        this.proshortValue0 = 1023;
        this.proshortValue1 = 1023;
        this.proshortProfileType = 0;
        this.proshortCountrolPoint = 0;
        this.proshortRetransmission = 0;
        this.proshortUpdate = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuNaviStdProshortE", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.proshortMessageType = (bArr[0] >>> 5) & 7;
        this.proshortOffset = (((bArr[0] >>> 0) & 31) << 8) | (((bArr[1] >>> 0) & 255) << 0);
        this.proshortCyclicCounter = (bArr[2] >>> 6) & 3;
        this.proshortPathIndex = (bArr[2] >>> 0) & 63;
        this.proshortAccuracy = (bArr[3] >>> 6) & 3;
        this.proshortDistance = (((bArr[3] >>> 0) & 63) << 4) | (((bArr[4] >>> 4) & 15) << 0);
        this.proshortValue0 = (((bArr[4] >>> 0) & 15) << 6) | (((bArr[5] >>> 2) & 63) << 0);
        this.proshortValue1 = (((bArr[5] >>> 0) & 3) << 8) | (((bArr[6] >>> 0) & 255) << 0);
        this.proshortProfileType = (bArr[7] >>> 3) & 31;
        this.proshortCountrolPoint = (bArr[7] >>> 2) & 1;
        this.proshortRetransmission = (bArr[7] >>> 1) & 1;
        this.proshortUpdate = (bArr[7] >>> 0) & 1;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.proshortMessageType = parcel.readInt();
        this.proshortOffset = parcel.readInt();
        this.proshortCyclicCounter = parcel.readInt();
        this.proshortPathIndex = parcel.readInt();
        this.proshortAccuracy = parcel.readInt();
        this.proshortDistance = parcel.readInt();
        this.proshortValue0 = parcel.readInt();
        this.proshortValue1 = parcel.readInt();
        this.proshortProfileType = parcel.readInt();
        this.proshortCountrolPoint = parcel.readInt();
        this.proshortRetransmission = parcel.readInt();
        this.proshortUpdate = parcel.readInt();
    }

    public HuNaviStdProshortE setProshortAccuracy(int i) {
        this.proshortAccuracy = i;
        return this;
    }

    public HuNaviStdProshortE setProshortCountrolPoint(int i) {
        this.proshortCountrolPoint = i;
        return this;
    }

    public HuNaviStdProshortE setProshortCyclicCounter(int i) {
        this.proshortCyclicCounter = i;
        return this;
    }

    public HuNaviStdProshortE setProshortDistance(int i) {
        this.proshortDistance = i;
        return this;
    }

    public HuNaviStdProshortE setProshortMessageType(int i) {
        this.proshortMessageType = i;
        return this;
    }

    public HuNaviStdProshortE setProshortOffset(int i) {
        this.proshortOffset = i;
        return this;
    }

    public HuNaviStdProshortE setProshortPathIndex(int i) {
        this.proshortPathIndex = i;
        return this;
    }

    public HuNaviStdProshortE setProshortProfileType(int i) {
        this.proshortProfileType = i;
        return this;
    }

    public HuNaviStdProshortE setProshortRetransmission(int i) {
        this.proshortRetransmission = i;
        return this;
    }

    public HuNaviStdProshortE setProshortUpdate(int i) {
        this.proshortUpdate = i;
        return this;
    }

    public HuNaviStdProshortE setProshortValue0(int i) {
        this.proshortValue0 = i;
        return this;
    }

    public HuNaviStdProshortE setProshortValue1(int i) {
        this.proshortValue1 = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuNaviStdProshortE(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_NAVI_STD_PROSHORT_E.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("proshortMessageType=");
        stringBuffer.append("0x" + Integer.toHexString(this.proshortMessageType));
        stringBuffer.append("(" + ProshortMessageType.valueToString(this.proshortMessageType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("proshortOffset=");
        stringBuffer.append("0x" + Integer.toHexString(this.proshortOffset));
        stringBuffer.append("(" + ProshortOffset.valueToString(this.proshortOffset) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("proshortCyclicCounter=");
        stringBuffer.append("0x" + Integer.toHexString(this.proshortCyclicCounter));
        stringBuffer.append(", ");
        stringBuffer.append("proshortPathIndex=");
        stringBuffer.append("0x" + Integer.toHexString(this.proshortPathIndex));
        stringBuffer.append(", ");
        stringBuffer.append("proshortAccuracy=");
        stringBuffer.append("0x" + Integer.toHexString(this.proshortAccuracy));
        stringBuffer.append("(" + ProshortAccuracy.valueToString(this.proshortAccuracy) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("proshortDistance=");
        stringBuffer.append("0x" + Integer.toHexString(this.proshortDistance));
        stringBuffer.append("(" + ProshortDistance.valueToString(this.proshortDistance) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("proshortValue0=");
        stringBuffer.append("0x" + Integer.toHexString(this.proshortValue0));
        stringBuffer.append("(" + ProshortValue0.valueToString(this.proshortValue0) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("proshortValue1=");
        stringBuffer.append("0x" + Integer.toHexString(this.proshortValue1));
        stringBuffer.append("(" + ProshortValue1.valueToString(this.proshortValue1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("proshortProfileType=");
        stringBuffer.append("0x" + Integer.toHexString(this.proshortProfileType));
        stringBuffer.append("(" + ProshortProfileType.valueToString(this.proshortProfileType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("proshortCountrolPoint=");
        stringBuffer.append("0x" + Integer.toHexString(this.proshortCountrolPoint));
        stringBuffer.append("(" + ProshortCountrolPoint.valueToString(this.proshortCountrolPoint) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("proshortRetransmission=");
        stringBuffer.append("0x" + Integer.toHexString(this.proshortRetransmission));
        stringBuffer.append("(" + ProshortRetransmission.valueToString(this.proshortRetransmission) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("proshortUpdate=");
        stringBuffer.append("0x" + Integer.toHexString(this.proshortUpdate));
        stringBuffer.append("(" + ProshortUpdate.valueToString(this.proshortUpdate) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuNaviStdProshortE huNaviStdProshortE = (HuNaviStdProshortE) iVIMessage;
            if (huNaviStdProshortE.proshortMessageType >= 0) {
                this.proshortMessageType = huNaviStdProshortE.proshortMessageType;
            }
            if (huNaviStdProshortE.proshortOffset >= 0) {
                this.proshortOffset = huNaviStdProshortE.proshortOffset;
            }
            if (huNaviStdProshortE.proshortCyclicCounter >= 0) {
                this.proshortCyclicCounter = huNaviStdProshortE.proshortCyclicCounter;
            }
            if (huNaviStdProshortE.proshortPathIndex >= 0) {
                this.proshortPathIndex = huNaviStdProshortE.proshortPathIndex;
            }
            if (huNaviStdProshortE.proshortAccuracy >= 0) {
                this.proshortAccuracy = huNaviStdProshortE.proshortAccuracy;
            }
            if (huNaviStdProshortE.proshortDistance >= 0) {
                this.proshortDistance = huNaviStdProshortE.proshortDistance;
            }
            if (huNaviStdProshortE.proshortValue0 >= 0) {
                this.proshortValue0 = huNaviStdProshortE.proshortValue0;
            }
            if (huNaviStdProshortE.proshortValue1 >= 0) {
                this.proshortValue1 = huNaviStdProshortE.proshortValue1;
            }
            if (huNaviStdProshortE.proshortProfileType >= 0) {
                this.proshortProfileType = huNaviStdProshortE.proshortProfileType;
            }
            if (huNaviStdProshortE.proshortCountrolPoint >= 0) {
                this.proshortCountrolPoint = huNaviStdProshortE.proshortCountrolPoint;
            }
            if (huNaviStdProshortE.proshortRetransmission >= 0) {
                this.proshortRetransmission = huNaviStdProshortE.proshortRetransmission;
            }
            if (huNaviStdProshortE.proshortUpdate >= 0) {
                this.proshortUpdate = huNaviStdProshortE.proshortUpdate;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.proshortMessageType);
        parcel.writeInt(this.proshortOffset);
        parcel.writeInt(this.proshortCyclicCounter);
        parcel.writeInt(this.proshortPathIndex);
        parcel.writeInt(this.proshortAccuracy);
        parcel.writeInt(this.proshortDistance);
        parcel.writeInt(this.proshortValue0);
        parcel.writeInt(this.proshortValue1);
        parcel.writeInt(this.proshortProfileType);
        parcel.writeInt(this.proshortCountrolPoint);
        parcel.writeInt(this.proshortRetransmission);
        parcel.writeInt(this.proshortUpdate);
    }
}
