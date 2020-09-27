package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuNaviP01 extends IVIMessage {
    public int msgGroupNum2 = -1;
    public int nextCamDist = -1;
    public int nextCamSpdLimit = -1;
    public int nextCamType = -1;
    public int rangeCamAvgMovingSpd = -1;
    public int rangeCamDist = -1;
    public int rangeCamInfo = -1;
    public int rangeCamSpdLimit = -1;

    public static final class MsgGroupNum2 {
        public static final int INVALID = 7;
        public static final int RESERVED = 6;

        public static String valueToString(int i) {
            switch (i) {
                case 6:
                    return "RESERVED";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NextCamDist {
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

    public static final class NextCamSpdLimit {
        public static final int INVALID = 15;

        public static String valueToString(int i) {
            switch (i) {
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class NextCamType {
        public static final int DEFAULT = 0;
        public static final int ETC_CAM = 5;
        public static final int FIXED_MOVING_TYPE_SPEED = 4;
        public static final int FIXED_TYPE_SPEED = 1;
        public static final int INVALID = 15;
        public static final int MOVING_TYPE_SPEED = 2;
        public static final int SIGNAL_SPEED = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "FIXED_TYPE_SPEED";
                case 2:
                    return "MOVING_TYPE_SPEED";
                case 3:
                    return "SIGNAL_SPEED";
                case 4:
                    return "FIXED_MOVING_TYPE_SPEED";
                case 5:
                    return "ETC_CAM";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RangeCamAvgMovingSpd {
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

    public static final class RangeCamDist {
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

    public static final class RangeCamInfo {
        public static final int DEFAULT = 0;
        public static final int INVALID = 7;
        public static final int NOT_WITHIN_RANGE_CAM_ZONE = 2;
        public static final int WITHIN_RANGE_CAM_ZONE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "DEFAULT";
                case 1:
                    return "WITHIN_RANGE_CAM_ZONE";
                case 2:
                    return "NOT_WITHIN_RANGE_CAM_ZONE";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class RangeCamSpdLimit {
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
        bArr[0] = (byte) ((this.nextCamType & 15) << 4);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.msgGroupNum2 & 7) << 0)));
        bArr[1] = (byte) ((this.nextCamDist >>> 2) & 255);
        bArr[2] = (byte) (((this.nextCamDist >>> 0) & 3) << 6);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.nextCamSpdLimit & 15) << 0)));
        bArr[4] = (byte) ((this.rangeCamInfo & 7) << 4);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.rangeCamDist >>> 12) & 15)));
        bArr[5] = (byte) (((this.rangeCamDist >>> 4) & 255) << 0);
        bArr[6] = (byte) (((this.rangeCamDist >>> 0) & 15) << 4);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.rangeCamSpdLimit & 15) << 0)));
        bArr[7] = (byte) (this.rangeCamAvgMovingSpd & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_NAVI_P_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.nextCamType = 15;
        this.msgGroupNum2 = 7;
        this.nextCamDist = 1023;
        this.nextCamSpdLimit = 15;
        this.rangeCamInfo = 7;
        this.rangeCamDist = 65535;
        this.rangeCamSpdLimit = 255;
        this.rangeCamAvgMovingSpd = 255;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuNaviP01", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.nextCamType = (bArr[0] >>> 4) & 15;
        this.msgGroupNum2 = (bArr[0] >>> 0) & 7;
        this.nextCamDist = (((bArr[1] >>> 0) & 255) << 2) | (((bArr[2] >>> 6) & 3) << 0);
        this.nextCamSpdLimit = (bArr[2] >>> 0) & 15;
        this.rangeCamInfo = (bArr[4] >>> 4) & 7;
        this.rangeCamDist = (((bArr[4] >>> 0) & 15) << 12) | (((bArr[5] >>> 0) & 255) << 4) | (((bArr[6] >>> 4) & 15) << 0);
        this.rangeCamSpdLimit = (bArr[6] >>> 0) & 15;
        this.rangeCamAvgMovingSpd = (bArr[7] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.nextCamType = parcel.readInt();
        this.msgGroupNum2 = parcel.readInt();
        this.nextCamDist = parcel.readInt();
        this.nextCamSpdLimit = parcel.readInt();
        this.rangeCamInfo = parcel.readInt();
        this.rangeCamDist = parcel.readInt();
        this.rangeCamSpdLimit = parcel.readInt();
        this.rangeCamAvgMovingSpd = parcel.readInt();
    }

    public HuNaviP01 setMsgGroupNum2(int i) {
        this.msgGroupNum2 = i;
        return this;
    }

    public HuNaviP01 setNextCamDist(int i) {
        this.nextCamDist = i;
        return this;
    }

    public HuNaviP01 setNextCamSpdLimit(int i) {
        this.nextCamSpdLimit = i;
        return this;
    }

    public HuNaviP01 setNextCamType(int i) {
        this.nextCamType = i;
        return this;
    }

    public HuNaviP01 setRangeCamAvgMovingSpd(int i) {
        this.rangeCamAvgMovingSpd = i;
        return this;
    }

    public HuNaviP01 setRangeCamDist(int i) {
        this.rangeCamDist = i;
        return this;
    }

    public HuNaviP01 setRangeCamInfo(int i) {
        this.rangeCamInfo = i;
        return this;
    }

    public HuNaviP01 setRangeCamSpdLimit(int i) {
        this.rangeCamSpdLimit = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuNaviP01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_NAVI_P_01.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("nextCamType=");
        stringBuffer.append("0x" + Integer.toHexString(this.nextCamType));
        stringBuffer.append("(" + NextCamType.valueToString(this.nextCamType) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("msgGroupNum2=");
        stringBuffer.append("0x" + Integer.toHexString(this.msgGroupNum2));
        stringBuffer.append("(" + MsgGroupNum2.valueToString(this.msgGroupNum2) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nextCamDist=");
        stringBuffer.append("0x" + Integer.toHexString(this.nextCamDist));
        stringBuffer.append("(" + NextCamDist.valueToString(this.nextCamDist) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nextCamSpdLimit=");
        stringBuffer.append("0x" + Integer.toHexString(this.nextCamSpdLimit));
        stringBuffer.append("(" + NextCamSpdLimit.valueToString(this.nextCamSpdLimit) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rangeCamInfo=");
        stringBuffer.append("0x" + Integer.toHexString(this.rangeCamInfo));
        stringBuffer.append("(" + RangeCamInfo.valueToString(this.rangeCamInfo) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rangeCamDist=");
        stringBuffer.append("0x" + Integer.toHexString(this.rangeCamDist));
        stringBuffer.append("(" + RangeCamDist.valueToString(this.rangeCamDist) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rangeCamSpdLimit=");
        stringBuffer.append("0x" + Integer.toHexString(this.rangeCamSpdLimit));
        stringBuffer.append("(" + RangeCamSpdLimit.valueToString(this.rangeCamSpdLimit) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("rangeCamAvgMovingSpd=");
        stringBuffer.append("0x" + Integer.toHexString(this.rangeCamAvgMovingSpd));
        stringBuffer.append("(" + RangeCamAvgMovingSpd.valueToString(this.rangeCamAvgMovingSpd) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuNaviP01 huNaviP01 = (HuNaviP01) iVIMessage;
            if (huNaviP01.nextCamType >= 0) {
                this.nextCamType = huNaviP01.nextCamType;
            }
            if (huNaviP01.msgGroupNum2 >= 0) {
                this.msgGroupNum2 = huNaviP01.msgGroupNum2;
            }
            if (huNaviP01.nextCamDist >= 0) {
                this.nextCamDist = huNaviP01.nextCamDist;
            }
            if (huNaviP01.nextCamSpdLimit >= 0) {
                this.nextCamSpdLimit = huNaviP01.nextCamSpdLimit;
            }
            if (huNaviP01.rangeCamInfo >= 0) {
                this.rangeCamInfo = huNaviP01.rangeCamInfo;
            }
            if (huNaviP01.rangeCamDist >= 0) {
                this.rangeCamDist = huNaviP01.rangeCamDist;
            }
            if (huNaviP01.rangeCamSpdLimit >= 0) {
                this.rangeCamSpdLimit = huNaviP01.rangeCamSpdLimit;
            }
            if (huNaviP01.rangeCamAvgMovingSpd >= 0) {
                this.rangeCamAvgMovingSpd = huNaviP01.rangeCamAvgMovingSpd;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.nextCamType);
        parcel.writeInt(this.msgGroupNum2);
        parcel.writeInt(this.nextCamDist);
        parcel.writeInt(this.nextCamSpdLimit);
        parcel.writeInt(this.rangeCamInfo);
        parcel.writeInt(this.rangeCamDist);
        parcel.writeInt(this.rangeCamSpdLimit);
        parcel.writeInt(this.rangeCamAvgMovingSpd);
    }
}
