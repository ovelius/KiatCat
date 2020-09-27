package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuNaviStdProlongE extends IVIMessage {
    public int prolongCountrolPoint = -1;
    public int prolongCyclicCounter = -1;
    public int prolongMessageType = -1;
    public int prolongOffset = -1;
    public int prolongPathIndex = -1;
    public int prolongProfileType = -1;
    public int prolongRetransmission = -1;
    public int prolongUpdate = -1;
    public int prolongValue = -1;

    public static final class ProlongCountrolPoint {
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

    public static final class ProlongMessageType {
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

    public static final class ProlongOffset {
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

    public static final class ProlongProfileType {
        public static final int ALERT_INFORMATION_SPOT = 16;
        public static final int ALTITUDE = 3;
        public static final int CONTROL_POINT_ALTITUDE = 6;
        public static final int CONTROL_POINT_LATITUDE = 5;
        public static final int CONTROL_POINT_LONGITUDE = 4;
        public static final int INVALID = 0;
        public static final int LATITUDE = 2;
        public static final int LINK_IDENTIFIER = 7;
        public static final int LONGITUDE = 1;
        public static final int TRAFFIC_SIGN = 8;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "INVALID";
                case 1:
                    return "LONGITUDE";
                case 2:
                    return "LATITUDE";
                case 3:
                    return "ALTITUDE";
                case 4:
                    return "CONTROL_POINT_LONGITUDE";
                case 5:
                    return "CONTROL_POINT_LATITUDE";
                case 6:
                    return "CONTROL_POINT_ALTITUDE";
                case 7:
                    return "LINK_IDENTIFIER";
                case 8:
                    return "TRAFFIC_SIGN";
                case 16:
                    return "ALERT_INFORMATION_SPOT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class ProlongRetransmission {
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

    public static final class ProlongUpdate {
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

    public static final class ProlongValue {
        public static final int INVALID = -1;

        public static String valueToString(int i) {
            switch (i) {
                case -1:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.prolongValue >>> 24) & 255);
        bArr[1] = (byte) (((this.prolongValue >>> 16) & 255) << 0);
        bArr[2] = (byte) (((this.prolongValue >>> 8) & 255) << 0);
        bArr[3] = (byte) (((this.prolongValue >>> 0) & 255) << 0);
        bArr[4] = (byte) ((this.prolongMessageType & 7) << 5);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.prolongOffset >>> 8) & 31)));
        bArr[5] = (byte) (((this.prolongOffset >>> 0) & 255) << 0);
        bArr[6] = (byte) ((this.prolongCyclicCounter & 3) << 6);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.prolongPathIndex & 63) << 0)));
        bArr[7] = (byte) ((this.prolongProfileType & 31) << 3);
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.prolongCountrolPoint & 1) << 2)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.prolongRetransmission & 1) << 1)));
        bArr[7] = (byte) (bArr[7] | ((byte) ((this.prolongUpdate & 1) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_NAVI_STD_PROLONG_E.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.prolongValue = -1;
        this.prolongMessageType = 7;
        this.prolongOffset = 8191;
        this.prolongCyclicCounter = 0;
        this.prolongPathIndex = 0;
        this.prolongProfileType = 0;
        this.prolongCountrolPoint = 0;
        this.prolongRetransmission = 0;
        this.prolongUpdate = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuNaviStdProlongE", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.prolongValue = (((bArr[0] >>> 0) & 255) << 24) | (((bArr[1] >>> 0) & 255) << 16) | (((bArr[2] >>> 0) & 255) << 8) | (((bArr[3] >>> 0) & 255) << 0);
        this.prolongMessageType = (bArr[4] >>> 5) & 7;
        this.prolongOffset = (((bArr[4] >>> 0) & 31) << 8) | (((bArr[5] >>> 0) & 255) << 0);
        this.prolongCyclicCounter = (bArr[6] >>> 6) & 3;
        this.prolongPathIndex = (bArr[6] >>> 0) & 63;
        this.prolongProfileType = (bArr[7] >>> 3) & 31;
        this.prolongCountrolPoint = (bArr[7] >>> 2) & 1;
        this.prolongRetransmission = (bArr[7] >>> 1) & 1;
        this.prolongUpdate = (bArr[7] >>> 0) & 1;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.prolongValue = parcel.readInt();
        this.prolongMessageType = parcel.readInt();
        this.prolongOffset = parcel.readInt();
        this.prolongCyclicCounter = parcel.readInt();
        this.prolongPathIndex = parcel.readInt();
        this.prolongProfileType = parcel.readInt();
        this.prolongCountrolPoint = parcel.readInt();
        this.prolongRetransmission = parcel.readInt();
        this.prolongUpdate = parcel.readInt();
    }

    public HuNaviStdProlongE setProlongCountrolPoint(int i) {
        this.prolongCountrolPoint = i;
        return this;
    }

    public HuNaviStdProlongE setProlongCyclicCounter(int i) {
        this.prolongCyclicCounter = i;
        return this;
    }

    public HuNaviStdProlongE setProlongMessageType(int i) {
        this.prolongMessageType = i;
        return this;
    }

    public HuNaviStdProlongE setProlongOffset(int i) {
        this.prolongOffset = i;
        return this;
    }

    public HuNaviStdProlongE setProlongPathIndex(int i) {
        this.prolongPathIndex = i;
        return this;
    }

    public HuNaviStdProlongE setProlongProfileType(int i) {
        this.prolongProfileType = i;
        return this;
    }

    public HuNaviStdProlongE setProlongRetransmission(int i) {
        this.prolongRetransmission = i;
        return this;
    }

    public HuNaviStdProlongE setProlongUpdate(int i) {
        this.prolongUpdate = i;
        return this;
    }

    public HuNaviStdProlongE setProlongValue(int i) {
        this.prolongValue = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuNaviStdProlongE(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_NAVI_STD_PROLONG_E.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("prolongValue=");
        stringBuffer.append("0x" + Integer.toHexString(this.prolongValue));
        stringBuffer.append("(" + ProlongValue.valueToString(this.prolongValue) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("prolongMessageType=");
        stringBuffer.append("0x" + Integer.toHexString(this.prolongMessageType));
        stringBuffer.append("(" + ProlongMessageType.valueToString(this.prolongMessageType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("prolongOffset=");
        stringBuffer.append("0x" + Integer.toHexString(this.prolongOffset));
        stringBuffer.append("(" + ProlongOffset.valueToString(this.prolongOffset) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("prolongCyclicCounter=");
        stringBuffer.append("0x" + Integer.toHexString(this.prolongCyclicCounter));
        stringBuffer.append(", ");
        stringBuffer.append("prolongPathIndex=");
        stringBuffer.append("0x" + Integer.toHexString(this.prolongPathIndex));
        stringBuffer.append(", ");
        stringBuffer.append("prolongProfileType=");
        stringBuffer.append("0x" + Integer.toHexString(this.prolongProfileType));
        stringBuffer.append("(" + ProlongProfileType.valueToString(this.prolongProfileType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("prolongCountrolPoint=");
        stringBuffer.append("0x" + Integer.toHexString(this.prolongCountrolPoint));
        stringBuffer.append("(" + ProlongCountrolPoint.valueToString(this.prolongCountrolPoint) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("prolongRetransmission=");
        stringBuffer.append("0x" + Integer.toHexString(this.prolongRetransmission));
        stringBuffer.append("(" + ProlongRetransmission.valueToString(this.prolongRetransmission) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("prolongUpdate=");
        stringBuffer.append("0x" + Integer.toHexString(this.prolongUpdate));
        stringBuffer.append("(" + ProlongUpdate.valueToString(this.prolongUpdate) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuNaviStdProlongE huNaviStdProlongE = (HuNaviStdProlongE) iVIMessage;
            if (huNaviStdProlongE.prolongValue >= 0) {
                this.prolongValue = huNaviStdProlongE.prolongValue;
            }
            if (huNaviStdProlongE.prolongMessageType >= 0) {
                this.prolongMessageType = huNaviStdProlongE.prolongMessageType;
            }
            if (huNaviStdProlongE.prolongOffset >= 0) {
                this.prolongOffset = huNaviStdProlongE.prolongOffset;
            }
            if (huNaviStdProlongE.prolongCyclicCounter >= 0) {
                this.prolongCyclicCounter = huNaviStdProlongE.prolongCyclicCounter;
            }
            if (huNaviStdProlongE.prolongPathIndex >= 0) {
                this.prolongPathIndex = huNaviStdProlongE.prolongPathIndex;
            }
            if (huNaviStdProlongE.prolongProfileType >= 0) {
                this.prolongProfileType = huNaviStdProlongE.prolongProfileType;
            }
            if (huNaviStdProlongE.prolongCountrolPoint >= 0) {
                this.prolongCountrolPoint = huNaviStdProlongE.prolongCountrolPoint;
            }
            if (huNaviStdProlongE.prolongRetransmission >= 0) {
                this.prolongRetransmission = huNaviStdProlongE.prolongRetransmission;
            }
            if (huNaviStdProlongE.prolongUpdate >= 0) {
                this.prolongUpdate = huNaviStdProlongE.prolongUpdate;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.prolongValue);
        parcel.writeInt(this.prolongMessageType);
        parcel.writeInt(this.prolongOffset);
        parcel.writeInt(this.prolongCyclicCounter);
        parcel.writeInt(this.prolongPathIndex);
        parcel.writeInt(this.prolongProfileType);
        parcel.writeInt(this.prolongCountrolPoint);
        parcel.writeInt(this.prolongRetransmission);
        parcel.writeInt(this.prolongUpdate);
    }
}
