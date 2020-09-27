package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcSwRemoteKeyEvent extends IVIMessage {
    public int remoteKey = -1;

    public static final class RemoteKey {
        public static final int BT_CALL = 9;
        public static final int BT_CALL_LONG = 25;
        public static final int BT_END = 8;
        public static final int BT_END_LONG = 24;
        public static final int LONG_KEY_DISARM = 32;
        public static final int MODE = 3;
        public static final int MODE_LONG = 19;
        public static final int MUTE = 4;
        public static final int MUTE_LONG = 20;
        public static final int SEEK_DN_LONG = 18;
        public static final int SEEK_DN_LONG_3_8S = 34;
        public static final int SEEK_DOWN = 2;
        public static final int SEEK_UP = 1;
        public static final int SEEK_UP_LONG = 17;
        public static final int SEEK_UP_LONG_3_8S = 33;
        public static final int VOICE_RECOG = 7;
        public static final int VR_LONG = 23;

        public static String valueToString(int i) {
            switch (i) {
                case 1:
                    return "SEEK_UP";
                case 2:
                    return "SEEK_DOWN";
                case 3:
                    return "MODE";
                case 4:
                    return "MUTE";
                case 7:
                    return "VOICE_RECOG";
                case 8:
                    return "BT_END";
                case 9:
                    return "BT_CALL";
                case 17:
                    return "SEEK_UP_LONG";
                case 18:
                    return "SEEK_DN_LONG";
                case 19:
                    return "MODE_LONG";
                case 20:
                    return "MUTE_LONG";
                case 23:
                    return "VR_LONG";
                case 24:
                    return "BT_END_LONG";
                case 25:
                    return "BT_CALL_LONG";
                case 32:
                    return "LONG_KEY_DISARM";
                case 33:
                    return "SEEK_UP_LONG_3_8S";
                case 34:
                    return "SEEK_DN_LONG_3_8S";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.remoteKey & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_SW_REMOTE_KEY_EVENT.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.remoteKey = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcSwRemoteKeyEvent", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.remoteKey = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.remoteKey = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcSwRemoteKeyEvent(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_SW_REMOTE_KEY_EVENT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("remoteKey=");
        stringBuffer.append("0x" + Integer.toHexString(this.remoteKey));
        stringBuffer.append("(" + RemoteKey.valueToString(this.remoteKey) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcSwRemoteKeyEvent etcSwRemoteKeyEvent = (EtcSwRemoteKeyEvent) iVIMessage;
            if (etcSwRemoteKeyEvent.remoteKey >= 0) {
                this.remoteKey = etcSwRemoteKeyEvent.remoteKey;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.remoteKey);
    }
}
