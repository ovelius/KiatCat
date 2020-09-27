package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuNaviP04 extends IVIMessage {
    public int frontPosLat4 = -1;
    public int frontPosLat5 = -1;
    public int frontPosLon4 = -1;
    public int frontPosLon5 = -1;
    public int frontPosUpdate = -1;
    public int msgGroupNum5 = -1;

   public static final class FrontPosLat4 {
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

   public static final class FrontPosLat5 {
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

   public static final class FrontPosLon4 {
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

   public static final class FrontPosLon5 {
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

   public static final class FrontPosUpdate {
        public static final int INVALID = 3;
        public static final int NO_UPDATE = 0;
        public static final int RESERVED = 2;
        public static final int UPDATE = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_UPDATE";
                case 1:
                    return "UPDATE";
                case 2:
                    return "RESERVED";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

   public static final class MsgGroupNum5 {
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
        bArr[0] = (byte) ((this.frontPosUpdate & 3) << 4);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.msgGroupNum5 & 7) << 0)));
        bArr[1] = (byte) ((this.frontPosLat4 >>> 2) & 255);
        bArr[2] = (byte) (((this.frontPosLat4 >>> 0) & 3) << 6);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.frontPosLon4 >>> 4) & 63)));
        bArr[3] = (byte) (((this.frontPosLon4 >>> 0) & 15) << 4);
        bArr[3] = (byte) (bArr[3] | ((byte) ((this.frontPosLat5 >>> 6) & 15)));
        bArr[4] = (byte) (((this.frontPosLat5 >>> 0) & 63) << 2);
        bArr[4] = (byte) (bArr[4] | ((byte) ((this.frontPosLon5 >>> 8) & 3)));
        bArr[5] = (byte) (((this.frontPosLon5 >>> 0) & 255) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_NAVI_P_04.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.frontPosUpdate = 3;
        this.msgGroupNum5 = 7;
        this.frontPosLat4 = 1023;
        this.frontPosLon4 = 1023;
        this.frontPosLat5 = 1023;
        this.frontPosLon5 = 1023;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuNaviP04", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.frontPosUpdate = (bArr[0] >>> 4) & 3;
        this.msgGroupNum5 = (bArr[0] >>> 0) & 7;
        this.frontPosLat4 = (((bArr[1] >>> 0) & 255) << 2) | (((bArr[2] >>> 6) & 3) << 0);
        this.frontPosLon4 = (((bArr[2] >>> 0) & 63) << 4) | (((bArr[3] >>> 4) & 15) << 0);
        this.frontPosLat5 = (((bArr[3] >>> 0) & 15) << 6) | (((bArr[4] >>> 2) & 63) << 0);
        this.frontPosLon5 = (((bArr[4] >>> 0) & 3) << 8) | (((bArr[5] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.frontPosUpdate = parcel.readInt();
        this.msgGroupNum5 = parcel.readInt();
        this.frontPosLat4 = parcel.readInt();
        this.frontPosLon4 = parcel.readInt();
        this.frontPosLat5 = parcel.readInt();
        this.frontPosLon5 = parcel.readInt();
    }

    public HuNaviP04 setFrontPosLat4(int i) {
        this.frontPosLat4 = i;
        return this;
    }

    public HuNaviP04 setFrontPosLat5(int i) {
        this.frontPosLat5 = i;
        return this;
    }

    public HuNaviP04 setFrontPosLon4(int i) {
        this.frontPosLon4 = i;
        return this;
    }

    public HuNaviP04 setFrontPosLon5(int i) {
        this.frontPosLon5 = i;
        return this;
    }

    public HuNaviP04 setFrontPosUpdate(int i) {
        this.frontPosUpdate = i;
        return this;
    }

    public HuNaviP04 setMsgGroupNum5(int i) {
        this.msgGroupNum5 = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuNaviP04(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_NAVI_P_04.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("frontPosUpdate=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosUpdate));
        stringBuffer.append("(" + FrontPosUpdate.valueToString(this.frontPosUpdate) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("msgGroupNum5=");
        stringBuffer.append("0x" + Integer.toHexString(this.msgGroupNum5));
        stringBuffer.append("(" + MsgGroupNum5.valueToString(this.msgGroupNum5) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLat4=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLat4));
        stringBuffer.append("(" + FrontPosLat4.valueToString(this.frontPosLat4) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLon4=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLon4));
        stringBuffer.append("(" + FrontPosLon4.valueToString(this.frontPosLon4) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLat5=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLat5));
        stringBuffer.append("(" + FrontPosLat5.valueToString(this.frontPosLat5) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("frontPosLon5=");
        stringBuffer.append("0x" + Integer.toHexString(this.frontPosLon5));
        stringBuffer.append("(" + FrontPosLon5.valueToString(this.frontPosLon5) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuNaviP04 huNaviP04 = (HuNaviP04) iVIMessage;
            if (huNaviP04.frontPosUpdate >= 0) {
                this.frontPosUpdate = huNaviP04.frontPosUpdate;
            }
            if (huNaviP04.msgGroupNum5 >= 0) {
                this.msgGroupNum5 = huNaviP04.msgGroupNum5;
            }
            if (huNaviP04.frontPosLat4 >= 0) {
                this.frontPosLat4 = huNaviP04.frontPosLat4;
            }
            if (huNaviP04.frontPosLon4 >= 0) {
                this.frontPosLon4 = huNaviP04.frontPosLon4;
            }
            if (huNaviP04.frontPosLat5 >= 0) {
                this.frontPosLat5 = huNaviP04.frontPosLat5;
            }
            if (huNaviP04.frontPosLon5 >= 0) {
                this.frontPosLon5 = huNaviP04.frontPosLon5;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.frontPosUpdate);
        parcel.writeInt(this.msgGroupNum5);
        parcel.writeInt(this.frontPosLat4);
        parcel.writeInt(this.frontPosLon4);
        parcel.writeInt(this.frontPosLat5);
        parcel.writeInt(this.frontPosLon5);
    }
}
