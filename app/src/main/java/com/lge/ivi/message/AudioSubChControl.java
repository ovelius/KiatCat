package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class AudioSubChControl extends IVIMessage {
    public int channel = -1;
    public int source = -1;

    public static final class Channel {
        public static final int INBAND_RING = 2;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f517ON = 1;
        public static final int SYSTEM_RING = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON/SYSTEM_RING";
                case 2:
                    return "INBAND_RING";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Source {
        public static final int CARPLAY_ALERT = 16;
        public static final int CARPLAY_NAVI = 15;
        public static final int CARPLAY_PHONE = 14;
        public static final int CARPLAY_PHONE_BELL = 17;
        public static final int CARPLAY_SIRI = 13;
        public static final int GPM_GUIDANCE = 21;
        public static final int GPM_VR = 22;
        public static final int HANDSFREE = 0;
        public static final int IBOX_CALL = 32;
        public static final int NAVI = 1;
        public static final int PHONE_BELL = 2;
        public static final int TMU_CALL = 3;
        public static final int TMU_TBT = 4;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "HANDSFREE";
                case 1:
                    return MetaInfo.EXTRA_APP_TYPE_NAVI;
                case 2:
                    return "PHONE_BELL";
                case 3:
                    return "TMU_CALL";
                case 4:
                    return "TMU_TBT";
                case 13:
                    return "CARPLAY_SIRI";
                case 14:
                    return "CARPLAY_PHONE";
                case 15:
                    return "CARPLAY_NAVI";
                case 16:
                    return "CARPLAY_ALERT";
                case 17:
                    return "CARPLAY_PHONE_BELL";
                case 21:
                    return "GPM_GUIDANCE";
                case 22:
                    return "GPM_VR";
                case 32:
                    return "IBOX_CALL";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.source & 255), (byte) (this.channel & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.AUDIO_SUB_CH_CONTROL.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.source = 0;
        this.channel = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("AudioSubChControl", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.source = (bArr[0] >>> 0) & 255;
        this.channel = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.source = parcel.readInt();
        this.channel = parcel.readInt();
    }

    public AudioSubChControl setChannel(int i) {
        this.channel = i;
        return this;
    }

    public AudioSubChControl setSource(int i) {
        this.source = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AudioSubChControl(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.AUDIO_SUB_CH_CONTROL.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("source=");
        stringBuffer.append("0x" + Integer.toHexString(this.source));
        stringBuffer.append("(" + Source.valueToString(this.source) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("channel=");
        stringBuffer.append("0x" + Integer.toHexString(this.channel));
        stringBuffer.append("(" + Channel.valueToString(this.channel) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AudioSubChControl audioSubChControl = (AudioSubChControl) iVIMessage;
            if (audioSubChControl.source >= 0) {
                this.source = audioSubChControl.source;
            }
            if (audioSubChControl.channel >= 0) {
                this.channel = audioSubChControl.channel;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.source);
        parcel.writeInt(this.channel);
    }
}
