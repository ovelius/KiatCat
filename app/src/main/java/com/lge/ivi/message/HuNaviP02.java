package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuNaviP02 extends IVIMessage {
    public int curPosLat = -1;
    public int curPosLon = -1;
    public int msgGroupNum3 = -1;

    public static final class CurPosLat {
        public static final int INVALID = 268435455;

        public static String valueToString(int i) {
            switch (i) {
                case 268435455:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class CurPosLon {
        public static final int INVALID = 268435455;

        public static String valueToString(int i) {
            switch (i) {
                case 268435455:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class MsgGroupNum3 {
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

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.msgGroupNum3 & 7) << 0);
        bArr[1] = (byte) ((this.curPosLat >>> 20) & 255);
        bArr[2] = (byte) (((this.curPosLat >>> 12) & 255) << 0);
        bArr[3] = (byte) (((this.curPosLat >>> 4) & 255) << 0);
        bArr[4] = (byte) (((this.curPosLat >>> 0) & 15) << 4);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.curPosLon >>> 24) & 15)));
        bArr[5] = (byte) (((this.curPosLon >>> 16) & 255) << 0);
        bArr[6] = (byte) (((this.curPosLon >>> 8) & 255) << 0);
        bArr[7] = (byte) (((this.curPosLon >>> 0) & 255) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_NAVI_P_02.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.msgGroupNum3 = 7;
        this.curPosLat = 268435455;
        this.curPosLon = 268435455;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuNaviP02", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.msgGroupNum3 = (bArr[0] >>> 0) & 7;
        this.curPosLat = (((bArr[1] >>> 0) & 255) << 20) | (((bArr[2] >>> 0) & 255) << 12) | (((bArr[3] >>> 0) & 255) << 4) | (((bArr[4] >>> 4) & 15) << 0);
        this.curPosLon = (((bArr[4] >>> 0) & 15) << 24) | (((bArr[5] >>> 0) & 255) << 16) | (((bArr[6] >>> 0) & 255) << 8) | (((bArr[7] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.msgGroupNum3 = parcel.readInt();
        this.curPosLat = parcel.readInt();
        this.curPosLon = parcel.readInt();
    }

    public HuNaviP02 setCurPosLat(int i) {
        this.curPosLat = i;
        return this;
    }

    public HuNaviP02 setCurPosLon(int i) {
        this.curPosLon = i;
        return this;
    }

    public HuNaviP02 setMsgGroupNum3(int i) {
        this.msgGroupNum3 = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuNaviP02(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_NAVI_P_02.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("msgGroupNum3=");
        stringBuffer.append("0x" + Integer.toHexString(this.msgGroupNum3));
        stringBuffer.append("(" + MsgGroupNum3.valueToString(this.msgGroupNum3) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("curPosLat=");
        stringBuffer.append("0x" + Integer.toHexString(this.curPosLat));
        stringBuffer.append("(" + CurPosLat.valueToString(this.curPosLat) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("curPosLon=");
        stringBuffer.append("0x" + Integer.toHexString(this.curPosLon));
        stringBuffer.append("(" + CurPosLon.valueToString(this.curPosLon) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuNaviP02 huNaviP02 = (HuNaviP02) iVIMessage;
            if (huNaviP02.msgGroupNum3 >= 0) {
                this.msgGroupNum3 = huNaviP02.msgGroupNum3;
            }
            if (huNaviP02.curPosLat >= 0) {
                this.curPosLat = huNaviP02.curPosLat;
            }
            if (huNaviP02.curPosLon >= 0) {
                this.curPosLon = huNaviP02.curPosLon;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.msgGroupNum3);
        parcel.writeInt(this.curPosLat);
        parcel.writeInt(this.curPosLon);
    }
}
