package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuNaviStdPosP extends IVIMessage {
    public int posCurrentLane = -1;
    public int posCyclicCounter = -1;
    public int posMessageType = -1;
    public int posOffset = -1;
    public int posPathIndex = -1;
    public int posPositionAge = -1;
    public int posPositionConfidence = -1;
    public int posPositionIndex = -1;
    public int posPositionProbability = -1;
    public int posRangeAvgSpeed = -1;
    public int posRelativeHeading = -1;

    public static final class PosCurrentLane {
        public static final int ENERGENCY_LANE = 1;
        public static final int INVALID = 7;
        public static final int LEFT_MOST_LANE = 3;
        public static final int ONE_OF_MIDDLE_OVER_THREE_LANES = 5;
        public static final int RESERVED = 6;
        public static final int RIGHT_MOST_LANE = 4;
        public static final int SINGLE_LANE_ROAD = 2;
        public static final int UNKNOWN = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "UNKNOWN";
                case 1:
                    return "ENERGENCY_LANE";
                case 2:
                    return "SINGLE_LANE_ROAD";
                case 3:
                    return "LEFT_MOST_LANE";
                case 4:
                    return "RIGHT_MOST_LANE";
                case 5:
                    return "ONE_OF_MIDDLE_OVER_THREE_LANES";
                case 6:
                    return "RESERVED";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class PosMessageType {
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

    public static final class PosOffset {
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

    public static final class PosPositionAge {
        public static final int INVALID = 511;
        public static final int UNKNOWN = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "UNKNOWN";
                case 511:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class PosPositionConfidence {
        public static final int HIGHEST_CONFIDENCE = 0;
        public static final int INVALID = 7;
        public static final int LOWEST_CONFIDENCE = 6;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "HIGHEST_CONFIDENCE";
                case 6:
                    return "LOWEST_CONFIDENCE";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class PosPositionIndex {
        public static final int INVALID = 3;
        public static final int MOST_PROBABLE_POSITION = 0;
        public static final int SECOND_CANDIDATE = 1;
        public static final int THIRD_CANDIDATE = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "MOST_PROBABLE_POSITION";
                case 1:
                    return "SECOND_CANDIDATE";
                case 2:
                    return "THIRD_CANDIDATE";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class PosPositionProbability {
        public static final int INVALID = 31;
        public static final int UNKNOWN = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "UNKNOWN";
                case 31:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class PosRangeAvgSpeed {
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

    public static final class PosRelativeHeading {
        public static final int DEGREES_LEFT_178_583 = 128;
        public static final int DEGREES_LEFT_1_417 = 253;
        public static final int DEGREES_RIGHT_178_583 = 126;
        public static final int DEGREES_RIGHT_1_417 = 1;
        public static final int INVALID = 255;
        public static final int IN_REAL_NORTH_DIRECTION = 0;
        public static final int OPPOSITE_DIRECTION = 127;
        public static final int UNKNOWN = 254;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "IN_REAL_NORTH_DIRECTION";
                case 1:
                    return "DEGREES_RIGHT_1_417";
                case 126:
                    return "DEGREES_RIGHT_178_583";
                case 127:
                    return "OPPOSITE_DIRECTION";
                case 128:
                    return "DEGREES_LEFT_178_583";
                case 253:
                    return "DEGREES_LEFT_1_417";
                case 254:
                    return "UNKNOWN";
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.posMessageType & 7) << 5);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.posOffset >>> 8) & 31)));
        bArr[1] = (byte) (((this.posOffset >>> 0) & 255) << 0);
        bArr[2] = (byte) ((this.posCyclicCounter & 3) << 6);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.posPathIndex & 63) << 0)));
        bArr[3] = (byte) ((this.posPositionIndex & 3) << 6);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.posPositionProbability & 31) << 1)));
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.posPositionAge >>> 8) & 1)));
        bArr[4] = (byte) (((this.posPositionAge >>> 0) & 255) << 0);
        bArr[5] = (byte) ((this.posPositionConfidence & 7) << 4);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.posCurrentLane & 7) << 1)));
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.posRangeAvgSpeed >>> 8) & 1)));
        bArr[6] = (byte) (((this.posRangeAvgSpeed >>> 0) & 255) << 0);
        bArr[7] = (byte) (this.posRelativeHeading & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_NAVI_STD_POS_P.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.posMessageType = 7;
        this.posOffset = 8191;
        this.posCyclicCounter = 0;
        this.posPathIndex = 0;
        this.posPositionIndex = 3;
        this.posPositionProbability = 31;
        this.posPositionAge = 511;
        this.posPositionConfidence = 7;
        this.posCurrentLane = 7;
        this.posRangeAvgSpeed = 255;
        this.posRelativeHeading = 255;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuNaviStdPosP", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.posMessageType = (bArr[0] >>> 5) & 7;
        this.posOffset = (((bArr[0] >>> 0) & 31) << 8) | (((bArr[1] >>> 0) & 255) << 0);
        this.posCyclicCounter = (bArr[2] >>> 6) & 3;
        this.posPathIndex = (bArr[2] >>> 0) & 63;
        this.posPositionIndex = (bArr[3] >>> 6) & 3;
        this.posPositionProbability = (bArr[3] >>> 1) & 31;
        this.posPositionAge = (((bArr[3] >>> 0) & 1) << 8) | (((bArr[4] >>> 0) & 255) << 0);
        this.posPositionConfidence = (bArr[5] >>> 4) & 7;
        this.posCurrentLane = (bArr[5] >>> 1) & 7;
        this.posRangeAvgSpeed = (((bArr[5] >>> 0) & 1) << 8) | (((bArr[6] >>> 0) & 255) << 0);
        this.posRelativeHeading = (bArr[7] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.posMessageType = parcel.readInt();
        this.posOffset = parcel.readInt();
        this.posCyclicCounter = parcel.readInt();
        this.posPathIndex = parcel.readInt();
        this.posPositionIndex = parcel.readInt();
        this.posPositionProbability = parcel.readInt();
        this.posPositionAge = parcel.readInt();
        this.posPositionConfidence = parcel.readInt();
        this.posCurrentLane = parcel.readInt();
        this.posRangeAvgSpeed = parcel.readInt();
        this.posRelativeHeading = parcel.readInt();
    }

    public HuNaviStdPosP setPosCurrentLane(int i) {
        this.posCurrentLane = i;
        return this;
    }

    public HuNaviStdPosP setPosCyclicCounter(int i) {
        this.posCyclicCounter = i;
        return this;
    }

    public HuNaviStdPosP setPosMessageType(int i) {
        this.posMessageType = i;
        return this;
    }

    public HuNaviStdPosP setPosOffset(int i) {
        this.posOffset = i;
        return this;
    }

    public HuNaviStdPosP setPosPathIndex(int i) {
        this.posPathIndex = i;
        return this;
    }

    public HuNaviStdPosP setPosPositionAge(int i) {
        this.posPositionAge = i;
        return this;
    }

    public HuNaviStdPosP setPosPositionConfidence(int i) {
        this.posPositionConfidence = i;
        return this;
    }

    public HuNaviStdPosP setPosPositionIndex(int i) {
        this.posPositionIndex = i;
        return this;
    }

    public HuNaviStdPosP setPosPositionProbability(int i) {
        this.posPositionProbability = i;
        return this;
    }

    public HuNaviStdPosP setPosRangeAvgSpeed(int i) {
        this.posRangeAvgSpeed = i;
        return this;
    }

    public HuNaviStdPosP setPosRelativeHeading(int i) {
        this.posRelativeHeading = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuNaviStdPosP(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_NAVI_STD_POS_P.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("posMessageType=");
        stringBuffer.append("0x" + Integer.toHexString(this.posMessageType));
        stringBuffer.append("(" + PosMessageType.valueToString(this.posMessageType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("posOffset=");
        stringBuffer.append("0x" + Integer.toHexString(this.posOffset));
        stringBuffer.append("(" + PosOffset.valueToString(this.posOffset) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("posCyclicCounter=");
        stringBuffer.append("0x" + Integer.toHexString(this.posCyclicCounter));
        stringBuffer.append(", ");
        stringBuffer.append("posPathIndex=");
        stringBuffer.append("0x" + Integer.toHexString(this.posPathIndex));
        stringBuffer.append(", ");
        stringBuffer.append("posPositionIndex=");
        stringBuffer.append("0x" + Integer.toHexString(this.posPositionIndex));
        stringBuffer.append("(" + PosPositionIndex.valueToString(this.posPositionIndex) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("posPositionProbability=");
        stringBuffer.append("0x" + Integer.toHexString(this.posPositionProbability));
        stringBuffer.append("(" + PosPositionProbability.valueToString(this.posPositionProbability) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("posPositionAge=");
        stringBuffer.append("0x" + Integer.toHexString(this.posPositionAge));
        stringBuffer.append("(" + PosPositionAge.valueToString(this.posPositionAge) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("posPositionConfidence=");
        stringBuffer.append("0x" + Integer.toHexString(this.posPositionConfidence));
        stringBuffer.append("(" + PosPositionConfidence.valueToString(this.posPositionConfidence) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("posCurrentLane=");
        stringBuffer.append("0x" + Integer.toHexString(this.posCurrentLane));
        stringBuffer.append("(" + PosCurrentLane.valueToString(this.posCurrentLane) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("posRangeAvgSpeed=");
        stringBuffer.append("0x" + Integer.toHexString(this.posRangeAvgSpeed));
        stringBuffer.append("(" + PosRangeAvgSpeed.valueToString(this.posRangeAvgSpeed) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("posRelativeHeading=");
        stringBuffer.append("0x" + Integer.toHexString(this.posRelativeHeading));
        stringBuffer.append("(" + PosRelativeHeading.valueToString(this.posRelativeHeading) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuNaviStdPosP huNaviStdPosP = (HuNaviStdPosP) iVIMessage;
            if (huNaviStdPosP.posMessageType >= 0) {
                this.posMessageType = huNaviStdPosP.posMessageType;
            }
            if (huNaviStdPosP.posOffset >= 0) {
                this.posOffset = huNaviStdPosP.posOffset;
            }
            if (huNaviStdPosP.posCyclicCounter >= 0) {
                this.posCyclicCounter = huNaviStdPosP.posCyclicCounter;
            }
            if (huNaviStdPosP.posPathIndex >= 0) {
                this.posPathIndex = huNaviStdPosP.posPathIndex;
            }
            if (huNaviStdPosP.posPositionIndex >= 0) {
                this.posPositionIndex = huNaviStdPosP.posPositionIndex;
            }
            if (huNaviStdPosP.posPositionProbability >= 0) {
                this.posPositionProbability = huNaviStdPosP.posPositionProbability;
            }
            if (huNaviStdPosP.posPositionAge >= 0) {
                this.posPositionAge = huNaviStdPosP.posPositionAge;
            }
            if (huNaviStdPosP.posPositionConfidence >= 0) {
                this.posPositionConfidence = huNaviStdPosP.posPositionConfidence;
            }
            if (huNaviStdPosP.posCurrentLane >= 0) {
                this.posCurrentLane = huNaviStdPosP.posCurrentLane;
            }
            if (huNaviStdPosP.posRangeAvgSpeed >= 0) {
                this.posRangeAvgSpeed = huNaviStdPosP.posRangeAvgSpeed;
            }
            if (huNaviStdPosP.posRelativeHeading >= 0) {
                this.posRelativeHeading = huNaviStdPosP.posRelativeHeading;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.posMessageType);
        parcel.writeInt(this.posOffset);
        parcel.writeInt(this.posCyclicCounter);
        parcel.writeInt(this.posPathIndex);
        parcel.writeInt(this.posPositionIndex);
        parcel.writeInt(this.posPositionProbability);
        parcel.writeInt(this.posPositionAge);
        parcel.writeInt(this.posPositionConfidence);
        parcel.writeInt(this.posCurrentLane);
        parcel.writeInt(this.posRangeAvgSpeed);
        parcel.writeInt(this.posRelativeHeading);
    }
}
