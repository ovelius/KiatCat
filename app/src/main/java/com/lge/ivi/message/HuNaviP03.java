package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuNaviP03 extends IVIMessage {
    public int frontPosLat1 = -1;
    public int frontPosLat2 = -1;
    public int frontPosLat3 = -1;
    public int frontPosLon1 = -1;
    public int frontPosLon2 = -1;
    public int frontPosLon3 = -1;
    public int msgGroupNum4 = -1;

    public static final class FrontPosLat1 {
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

    public static final class FrontPosLat2 {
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

    public static final class FrontPosLat3 {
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

    public  static final class FrontPosLon1 {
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

    public static final class FrontPosLon2 {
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

    public static final class FrontPosLon3 {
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

    public  static final class MsgGroupNum4 {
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
        bArr[0] = (byte) ((this.msgGroupNum4 & 7) << 4);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.frontPosLon1 >>> 6) & 15)));
        bArr[1] = (byte) (((this.frontPosLon1 >>> 0) & 63) << 2);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.frontPosLat1 >>> 8) & 3)));
        bArr[2] = (byte) (((this.frontPosLat1 >>> 0) & 255) << 0);
        bArr[3] = (byte) ((this.frontPosLat2 >>> 2) & 255);
        bArr[4] = (byte) (((this.frontPosLat2 >>> 0) & 3) << 6);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.frontPosLon2 >>> 4) & 63)));
        bArr[5] = (byte) (((this.frontPosLon2 >>> 0) & 15) << 4);
        bArr[5] = (byte) (bArr[5] | ((byte) ((this.frontPosLat3 >>> 6) & 15)));
        bArr[6] = (byte) (((this.frontPosLat3 >>> 0) & 63) << 2);
        bArr[6] = (byte) (bArr[6] | ((byte) ((this.frontPosLon3 >>> 8) & 3)));
        bArr[7] = (byte) (((this.frontPosLon3 >>> 0) & 255) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_NAVI_P_03.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.msgGroupNum4 = 7;
        this.frontPosLon1 = 1023;
        this.frontPosLat1 = 1023;
        this.frontPosLat2 = 1023;
        this.frontPosLon2 = 1023;
        this.frontPosLat3 = 1023;
        this.frontPosLon3 = 1023;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuNaviP03", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.msgGroupNum4 = (bArr[0] >>> 4) & 7;
        this.frontPosLon1 = (((bArr[0] >>> 0) & 15) << 6) | (((bArr[1] >>> 2) & 63) << 0);
        this.frontPosLat1 = (((bArr[1] >>> 0) & 3) << 8) | (((bArr[2] >>> 0) & 255) << 0);
        this.frontPosLat2 = (((bArr[3] >>> 0) & 255) << 2) | (((bArr[4] >>> 6) & 3) << 0);
        this.frontPosLon2 = (((bArr[4] >>> 0) & 63) << 4) | (((bArr[5] >>> 4) & 15) << 0);
        this.frontPosLat3 = (((bArr[5] >>> 0) & 15) << 6) | (((bArr[6] >>> 2) & 63) << 0);
        this.frontPosLon3 = (((bArr[6] >>> 0) & 3) << 8) | (((bArr[7] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.msgGroupNum4 = parcel.readInt();
        this.frontPosLon1 = parcel.readInt();
        this.frontPosLat1 = parcel.readInt();
        this.frontPosLat2 = parcel.readInt();
        this.frontPosLon2 = parcel.readInt();
        this.frontPosLat3 = parcel.readInt();
        this.frontPosLon3 = parcel.readInt();
    }

    public HuNaviP03 setFrontPosLat1(int i) {
        this.frontPosLat1 = i;
        return this;
    }

    public HuNaviP03 setFrontPosLat2(int i) {
        this.frontPosLat2 = i;
        return this;
    }

    public HuNaviP03 setFrontPosLat3(int i) {
        this.frontPosLat3 = i;
        return this;
    }

    public HuNaviP03 setFrontPosLon1(int i) {
        this.frontPosLon1 = i;
        return this;
    }

    public HuNaviP03 setFrontPosLon2(int i) {
        this.frontPosLon2 = i;
        return this;
    }

    public HuNaviP03 setFrontPosLon3(int i) {
        this.frontPosLon3 = i;
        return this;
    }

    public HuNaviP03 setMsgGroupNum4(int i) {
        this.msgGroupNum4 = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuNaviP03(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_NAVI_P_03.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("msgGroupNum4=");
        stringBuffer.append("0x" + Integer.toHexString(this.msgGroupNum4));
        stringBuffer.append("(" + MsgGroupNum4.valueToString(this.msgGroupNum4) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLon1=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLon1));
        stringBuffer.append("(" + FrontPosLon1.valueToString(this.frontPosLon1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLat1=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLat1));
        stringBuffer.append("(" + FrontPosLat1.valueToString(this.frontPosLat1) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLat2=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLat2));
        stringBuffer.append("(" + FrontPosLat2.valueToString(this.frontPosLat2) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLon2=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLon2));
        stringBuffer.append("(" + FrontPosLon2.valueToString(this.frontPosLon2) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLat3=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLat3));
        stringBuffer.append("(" + FrontPosLat3.valueToString(this.frontPosLat3) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLon3=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLon3));
        stringBuffer.append("(" + FrontPosLon3.valueToString(this.frontPosLon3) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuNaviP03 huNaviP03 = (HuNaviP03) iVIMessage;
            if (huNaviP03.msgGroupNum4 >= 0) {
                this.msgGroupNum4 = huNaviP03.msgGroupNum4;
            }
            if (huNaviP03.frontPosLon1 >= 0) {
                this.frontPosLon1 = huNaviP03.frontPosLon1;
            }
            if (huNaviP03.frontPosLat1 >= 0) {
                this.frontPosLat1 = huNaviP03.frontPosLat1;
            }
            if (huNaviP03.frontPosLat2 >= 0) {
                this.frontPosLat2 = huNaviP03.frontPosLat2;
            }
            if (huNaviP03.frontPosLon2 >= 0) {
                this.frontPosLon2 = huNaviP03.frontPosLon2;
            }
            if (huNaviP03.frontPosLat3 >= 0) {
                this.frontPosLat3 = huNaviP03.frontPosLat3;
            }
            if (huNaviP03.frontPosLon3 >= 0) {
                this.frontPosLon3 = huNaviP03.frontPosLon3;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.msgGroupNum4);
        parcel.writeInt(this.frontPosLon1);
        parcel.writeInt(this.frontPosLat1);
        parcel.writeInt(this.frontPosLat2);
        parcel.writeInt(this.frontPosLon2);
        parcel.writeInt(this.frontPosLat3);
        parcel.writeInt(this.frontPosLon3);
    }
}
