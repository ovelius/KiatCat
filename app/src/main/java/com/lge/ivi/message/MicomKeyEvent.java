package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class MicomKeyEvent extends IVIMessage {
    public int info = -1;
    public int key = -1;

    public static final class  Info {
        public static final int HOT_KEY_LONG_2 = 4;
        public static final int KEY_LOCK = 5;
        public static final int NONE = 0;
        public static final int PRESS = 1;
        public static final int PRESS_LONG = 3;
        public static final int RELEASE = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "PRESS";
                case 2:
                    return "RELEASE";
                case 3:
                    return "PRESS_LONG";
                case 4:
                    return "HOT_KEY_LONG_2";
                case 5:
                    return "KEY_LOCK";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class  Key {
        public static final int AV_OFF = 4;
        public static final int CD_EJECT = 6;
        public static final int KEY_1 = 7;
        public static final int KEY_10 = 16;
        public static final int KEY_11 = 17;
        public static final int KEY_12 = 18;
        public static final int KEY_13 = 19;
        public static final int KEY_14 = 20;
        public static final int KEY_15 = 21;
        public static final int KEY_2 = 8;
        public static final int KEY_3 = 9;
        public static final int KEY_4 = 10;
        public static final int KEY_5 = 11;
        public static final int KEY_6 = 12;
        public static final int KEY_7 = 13;
        public static final int KEY_8 = 14;
        public static final int KEY_9 = 15;
        public static final int KEY_MUTE = 5;
        public static final int LOGIC_POWER_OFF = 3;
        public static final int LOGIC_POWER_ON = 2;
        public static final int LOG_SAVE_KEY = 254;
        public static final int NORMAL_POWER = 0;
        public static final int NORMAL_POWER_OFF = 1;
        public static final int POWER_KEY_LOCK = 240;
        public static final int TUNE_DN = 33;
        public static final int TUNE_SEL = 34;
        public static final int TUNE_UP = 32;
        public static final int UPGRADE_KEY = 255;
        public static final int VOLUME_KEY_LOCK = 241;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NORMAL_POWER";
                case 1:
                    return "NORMAL_POWER_OFF";
                case 2:
                    return "LOGIC_POWER_ON";
                case 3:
                    return "LOGIC_POWER_OFF";
                case 4:
                    return "AV_OFF";
                case 5:
                    return "KEY_MUTE";
                case 6:
                    return "CD_EJECT";
                case 7:
                    return "KEY_1";
                case 8:
                    return "KEY_2";
                case 9:
                    return "KEY_3";
                case 10:
                    return "KEY_4";
                case 11:
                    return "KEY_5";
                case 12:
                    return "KEY_6";
                case 13:
                    return "KEY_7";
                case 14:
                    return "KEY_8";
                case 15:
                    return "KEY_9";
                case 16:
                    return "KEY_10";
                case 17:
                    return "KEY_11";
                case 18:
                    return "KEY_12";
                case 19:
                    return "KEY_13";
                case 20:
                    return "KEY_14";
                case 21:
                    return "KEY_15";
                case 32:
                    return "TUNE_UP";
                case 33:
                    return "TUNE_DN";
                case 34:
                    return "TUNE_SEL";
                case 240:
                    return "POWER_KEY_LOCK";
                case 241:
                    return "VOLUME_KEY_LOCK";
                case 254:
                    return "LOG_SAVE_KEY";
                case 255:
                    return "UPGRADE_KEY";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.key & 255), (byte) (this.info & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.MICOM_KEY_EVENT.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.key = 0;
        this.info = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("MicomKeyEvent", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.key = (bArr[0] >>> 0) & 255;
        this.info = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.key = parcel.readInt();
        this.info = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<MicomKeyEvent(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.MICOM_KEY_EVENT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("key=");
        stringBuffer.append("0x" + Integer.toHexString(this.key));
        stringBuffer.append("(" + Key.valueToString(this.key) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("info=");
        stringBuffer.append("0x" + Integer.toHexString(this.info));
        stringBuffer.append("(" + Info.valueToString(this.info) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            MicomKeyEvent micomKeyEvent = (MicomKeyEvent) iVIMessage;
            if (micomKeyEvent.key >= 0) {
                this.key = micomKeyEvent.key;
            }
            if (micomKeyEvent.info >= 0) {
                this.info = micomKeyEvent.info;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.key);
        parcel.writeInt(this.info);
    }
}
