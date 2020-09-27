package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuNaviP05 extends IVIMessage {
    public int curPosTraffic = -1;
    public int curTrafLength = -1;
    public int msgGroupNum6 = -1;
    public int nextPosTraffic = -1;
    public int nextTrafDistance = -1;

   public static final class CurPosTraffic {
        public static final int CONGESTED = 1;
        public static final int DELAYED = 2;
        public static final int INVALID = 15;
        public static final int LIGHT = 3;
        public static final int NO_DATA = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_DATA";
                case 1:
                    return "CONGESTED";
                case 2:
                    return "DELAYED";
                case 3:
                    return "LIGHT";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

   public static final class CurTrafLength {
        public static final int INVALID = 16383;

        public static String valueToString(int i) {
            switch (i) {
                case 16383:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

   public static final class MsgGroupNum6 {
        public static final int INVALID = 7;

        public static String valueToString(int i) {
            switch (i) {
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

   public static final class NextPosTraffic {
        public static final int CONGESTED = 1;
        public static final int DELAYED = 2;
        public static final int INVALID = 15;
        public static final int LIGHT = 3;
        public static final int NO_DATA = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_DATA";
                case 1:
                    return "CONGESTED";
                case 2:
                    return "DELAYED";
                case 3:
                    return "LIGHT";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

   public static final class NextTrafDistance {
        public static final int INVALID = 16383;

        public static String valueToString(int i) {
            switch (i) {
                case 16383:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.curPosTraffic & 15) << 4);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.curTrafLength >>> 10) & 15)));
        bArr[1] = (byte) (((this.curTrafLength >>> 2) & 255) << 0);
        bArr[2] = (byte) (((this.curTrafLength >>> 0) & 3) << 6);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.nextTrafDistance >>> 8) & 63)));
        bArr[3] = (byte) (((this.nextTrafDistance >>> 0) & 255) << 0);
        bArr[4] = (byte) ((this.msgGroupNum6 & 7) << 4);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.nextPosTraffic & 15) << 0)));
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_NAVI_P_05.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.curPosTraffic = 15;
        this.curTrafLength = 16383;
        this.nextTrafDistance = 16383;
        this.msgGroupNum6 = 7;
        this.nextPosTraffic = 15;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuNaviP05", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.curPosTraffic = (bArr[0] >>> 4) & 15;
        this.curTrafLength = (((bArr[0] >>> 0) & 15) << 10) | (((bArr[1] >>> 0) & 255) << 2) | (((bArr[2] >>> 6) & 3) << 0);
        this.nextTrafDistance = (((bArr[2] >>> 0) & 63) << 8) | (((bArr[3] >>> 0) & 255) << 0);
        this.msgGroupNum6 = (bArr[4] >>> 4) & 7;
        this.nextPosTraffic = (bArr[4] >>> 0) & 15;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.curPosTraffic = parcel.readInt();
        this.curTrafLength = parcel.readInt();
        this.nextTrafDistance = parcel.readInt();
        this.msgGroupNum6 = parcel.readInt();
        this.nextPosTraffic = parcel.readInt();
    }

    public HuNaviP05 setCurPosTraffic(int i) {
        this.curPosTraffic = i;
        return this;
    }

    public HuNaviP05 setCurTrafLength(int i) {
        this.curTrafLength = i;
        return this;
    }

    public HuNaviP05 setMsgGroupNum6(int i) {
        this.msgGroupNum6 = i;
        return this;
    }

    public HuNaviP05 setNextPosTraffic(int i) {
        this.nextPosTraffic = i;
        return this;
    }

    public HuNaviP05 setNextTrafDistance(int i) {
        this.nextTrafDistance = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuNaviP05(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_NAVI_P_05.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("curPosTraffic=");
        stringBuffer.append("0x" + Integer.toHexString(this.curPosTraffic));
        stringBuffer.append("(" + CurPosTraffic.valueToString(this.curPosTraffic) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("curTrafLength=");
        stringBuffer.append("0x" + Integer.toHexString(this.curTrafLength));
        stringBuffer.append("(" + CurTrafLength.valueToString(this.curTrafLength) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nextTrafDistance=");
        stringBuffer.append("0x" + Integer.toHexString(this.nextTrafDistance));
        stringBuffer.append("(" + NextTrafDistance.valueToString(this.nextTrafDistance) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("msgGroupNum6=");
        stringBuffer.append("0x" + Integer.toHexString(this.msgGroupNum6));
        stringBuffer.append("(" + MsgGroupNum6.valueToString(this.msgGroupNum6) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("nextPosTraffic=");
        stringBuffer.append("0x" + Integer.toHexString(this.nextPosTraffic));
        stringBuffer.append("(" + NextPosTraffic.valueToString(this.nextPosTraffic) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuNaviP05 huNaviP05 = (HuNaviP05) iVIMessage;
            if (huNaviP05.curPosTraffic >= 0) {
                this.curPosTraffic = huNaviP05.curPosTraffic;
            }
            if (huNaviP05.curTrafLength >= 0) {
                this.curTrafLength = huNaviP05.curTrafLength;
            }
            if (huNaviP05.nextTrafDistance >= 0) {
                this.nextTrafDistance = huNaviP05.nextTrafDistance;
            }
            if (huNaviP05.msgGroupNum6 >= 0) {
                this.msgGroupNum6 = huNaviP05.msgGroupNum6;
            }
            if (huNaviP05.nextPosTraffic >= 0) {
                this.nextPosTraffic = huNaviP05.nextPosTraffic;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.curPosTraffic);
        parcel.writeInt(this.curTrafLength);
        parcel.writeInt(this.nextTrafDistance);
        parcel.writeInt(this.msgGroupNum6);
        parcel.writeInt(this.nextPosTraffic);
    }
}
