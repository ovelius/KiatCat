package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskBackLightValue extends IVIMessage {
    public int dayLevel = -1;
    public int dayStep = -1;
    public int mode = -1;
    public int nightLevel = -1;
    public int nightStep = -1;
    public int status = -1;

    public static final class Mode {
        public static final int AUTO = 2;
        public static final int DAY = 1;
        public static final int NIGHT = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NIGHT";
                case 1:
                    return "DAY";
                case 2:
                    return "AUTO";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Status {
        public static final int DAY = 1;
        public static final int FOG = 2;
        public static final int NIGHT = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NIGHT";
                case 1:
                    return "DAY";
                case 2:
                    return "FOG";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.mode & 255), (byte) (this.status & 255), (byte) (this.dayStep & 255), (byte) (this.dayLevel & 255), (byte) (this.nightStep & 255), (byte) (this.nightLevel & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_BACK_LIGHT_VALUE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.status = 0;
        this.dayStep = 0;
        this.dayLevel = 0;
        this.nightStep = 0;
        this.nightLevel = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 6) {
            Log.e("AskBackLightValue", "Invalid data size. Expects 6, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        this.status = (bArr[1] >>> 0) & 255;
        this.dayStep = (bArr[2] >>> 0) & 255;
        this.dayLevel = (bArr[3] >>> 0) & 255;
        this.nightStep = (bArr[4] >>> 0) & 255;
        this.nightLevel = (bArr[5] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.status = parcel.readInt();
        this.dayStep = parcel.readInt();
        this.dayLevel = parcel.readInt();
        this.nightStep = parcel.readInt();
        this.nightLevel = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskBackLightValue(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_BACK_LIGHT_VALUE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append("(" + Mode.valueToString(this.mode) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("status=");
        stringBuffer.append("0x" + Integer.toHexString(this.status));
        stringBuffer.append("(" + Status.valueToString(this.status) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("dayStep=");
        stringBuffer.append("0x" + Integer.toHexString(this.dayStep));
        stringBuffer.append(", ");
        stringBuffer.append("dayLevel=");
        stringBuffer.append("0x" + Integer.toHexString(this.dayLevel));
        stringBuffer.append(", ");
        stringBuffer.append("nightStep=");
        stringBuffer.append("0x" + Integer.toHexString(this.nightStep));
        stringBuffer.append(", ");
        stringBuffer.append("nightLevel=");
        stringBuffer.append("0x" + Integer.toHexString(this.nightLevel));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskBackLightValue askBackLightValue = (AskBackLightValue) iVIMessage;
            if (askBackLightValue.mode >= 0) {
                this.mode = askBackLightValue.mode;
            }
            if (askBackLightValue.status >= 0) {
                this.status = askBackLightValue.status;
            }
            if (askBackLightValue.dayStep >= 0) {
                this.dayStep = askBackLightValue.dayStep;
            }
            if (askBackLightValue.dayLevel >= 0) {
                this.dayLevel = askBackLightValue.dayLevel;
            }
            if (askBackLightValue.nightStep >= 0) {
                this.nightStep = askBackLightValue.nightStep;
            }
            if (askBackLightValue.nightLevel >= 0) {
                this.nightLevel = askBackLightValue.nightLevel;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
        parcel.writeInt(this.status);
        parcel.writeInt(this.dayStep);
        parcel.writeInt(this.dayLevel);
        parcel.writeInt(this.nightStep);
        parcel.writeInt(this.nightLevel);
    }
}
