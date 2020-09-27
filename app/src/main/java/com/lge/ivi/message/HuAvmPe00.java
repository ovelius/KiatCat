package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class HuAvmPe00 extends IVIMessage {
    public int huAvmBlackScreenAck = -1;
    public int huAvmBlackScreenStatus = -1;
    public int huAvmStatus = -1;

    public static final class HuAvmBlackScreenAck {
        public static final int AVM_MODE_END_ACK = 2;
        public static final int AVM_MODE_START_ACK = 1;
        public static final int BLACK_SCREEN_OFF_ACK = 4;
        public static final int BLACK_SCREEN_ON_ACK = 3;
        public static final int INVALID = 15;
        public static final int NOT_USED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "AVM_MODE_START_ACK";
                case 2:
                    return "AVM_MODE_END_ACK";
                case 3:
                    return "BLACK_SCREEN_ON_ACK";
                case 4:
                    return "BLACK_SCREEN_OFF_ACK";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuAvmBlackScreenStatus {
        public static final int BLACK_SCREEN = 1;
        public static final int INVALID = 15;
        public static final int NOT_BLACK_SCREEN = 2;
        public static final int NOT_USED = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_USED";
                case 1:
                    return "BLACK_SCREEN";
                case 2:
                    return "NOT_BLACK_SCREEN";
                case 15:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class HuAvmStatus {
        public static final int FAIL = 2;
        public static final int INVALID = 3;
        public static final int NORMAL = 1;
        public static final int NOT_READY = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_READY";
                case 1:
                    return "NORMAL";
                case 2:
                    return "FAIL";
                case 3:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.huAvmBlackScreenAck & 15) << 4);
        bArr[0] = (byte) (bArr[0] | ((byte) ((this.huAvmStatus & 3) << 0)));
        bArr[1] = (byte) ((this.huAvmBlackScreenStatus & 15) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.HU_AVM_PE_00.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.huAvmBlackScreenAck = 15;
        this.huAvmStatus = 3;
        this.huAvmBlackScreenStatus = 15;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("HuAvmPe00", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.huAvmBlackScreenAck = (bArr[0] >>> 4) & 15;
        this.huAvmStatus = (bArr[0] >>> 0) & 3;
        this.huAvmBlackScreenStatus = (bArr[1] >>> 0) & 15;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.huAvmBlackScreenAck = parcel.readInt();
        this.huAvmStatus = parcel.readInt();
        this.huAvmBlackScreenStatus = parcel.readInt();
    }

    public HuAvmPe00 setHuAvmBlackScreenAck(int i) {
        this.huAvmBlackScreenAck = i;
        return this;
    }

    public HuAvmPe00 setHuAvmBlackScreenStatus(int i) {
        this.huAvmBlackScreenStatus = i;
        return this;
    }

    public HuAvmPe00 setHuAvmStatus(int i) {
        this.huAvmStatus = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<HuAvmPe00(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.HU_AVM_PE_00.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("huAvmBlackScreenAck=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmBlackScreenAck));
        stringBuffer.append("(" + HuAvmBlackScreenAck.valueToString(this.huAvmBlackScreenAck) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmStatus));
        stringBuffer.append("(" + HuAvmStatus.valueToString(this.huAvmStatus) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("huAvmBlackScreenStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.huAvmBlackScreenStatus));
        stringBuffer.append("(" + HuAvmBlackScreenStatus.valueToString(this.huAvmBlackScreenStatus) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            HuAvmPe00 huAvmPe00 = (HuAvmPe00) iVIMessage;
            if (huAvmPe00.huAvmBlackScreenAck >= 0) {
                this.huAvmBlackScreenAck = huAvmPe00.huAvmBlackScreenAck;
            }
            if (huAvmPe00.huAvmStatus >= 0) {
                this.huAvmStatus = huAvmPe00.huAvmStatus;
            }
            if (huAvmPe00.huAvmBlackScreenStatus >= 0) {
                this.huAvmBlackScreenStatus = huAvmPe00.huAvmBlackScreenStatus;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.huAvmBlackScreenAck);
        parcel.writeInt(this.huAvmStatus);
        parcel.writeInt(this.huAvmBlackScreenStatus);
    }
}
