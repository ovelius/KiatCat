package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class AudioVolumeUpdateEvent extends IVIMessage {
    public int source = -1;
    public int step = -1;

    public static final class Source {
        public static final int ALRAM = 6;
        public static final int AUX = 3;
        public static final int BT_STREAM = 12;
        public static final int CARPLAY_MEDIA = 16;
        public static final int CARPLAY_NAVI = 18;
        public static final int CARPLAY_PHONE = 19;
        public static final int CARPLAY_PHONE_BELL = 20;
        public static final int CARPLAY_SIRI = 17;
        public static final int DAB_INFO = 7;
        public static final int GPM_GUIDANCE = 33;
        public static final int GPM_MEDIA = 32;
        public static final int GPM_VR = 34;
        public static final int IBOX_CALL = 37;
        public static final int MAIN = 0;
        public static final int NAVI = 1;
        public static final int NEWS = 5;
        public static final int PHONE = 2;
        public static final int PHONE_BELL = 8;

        /* renamed from: TA */
        public static final int f518TA = 4;
        public static final int TMU_CALL = 9;
        public static final int TMU_TBT = 10;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "MAIN";
                case 1:
                    return MetaInfo.EXTRA_APP_TYPE_NAVI;
                case 2:
                    return MetaInfo.EXTRA_APP_TYPE_PHONE;
                case 3:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_AUX;
                case 4:
                    return "TA";
                case 5:
                    return "NEWS";
                case 6:
                    return "ALRAM";
                case 7:
                    return "DAB_INFO";
                case 8:
                    return "PHONE_BELL";
                case 9:
                    return "TMU_CALL";
                case 10:
                    return "TMU_TBT";
                case 12:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_BT_STREAM;
                case 16:
                    return "CARPLAY_MEDIA";
                case 17:
                    return "CARPLAY_SIRI";
                case 18:
                    return "CARPLAY_NAVI";
                case 19:
                    return "CARPLAY_PHONE";
                case 20:
                    return "CARPLAY_PHONE_BELL";
                case 32:
                    return "GPM_MEDIA";
                case 33:
                    return "GPM_GUIDANCE";
                case 34:
                    return "GPM_VR";
                case 37:
                    return "IBOX_CALL";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.source & 255), (byte) (this.step & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.AUDIO_VOLUME_UPDATE_EVENT.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.source = 0;
        this.step = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("AudioVolumeUpdateEvent", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.source = (bArr[0] >>> 0) & 255;
        this.step = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.source = parcel.readInt();
        this.step = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AudioVolumeUpdateEvent(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.AUDIO_VOLUME_UPDATE_EVENT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("source=");
        stringBuffer.append("0x" + Integer.toHexString(this.source));
        stringBuffer.append("(" + Source.valueToString(this.source) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("step=");
        stringBuffer.append("0x" + Integer.toHexString(this.step));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AudioVolumeUpdateEvent audioVolumeUpdateEvent = (AudioVolumeUpdateEvent) iVIMessage;
            if (audioVolumeUpdateEvent.source >= 0) {
                this.source = audioVolumeUpdateEvent.source;
            }
            if (audioVolumeUpdateEvent.step >= 0) {
                this.step = audioVolumeUpdateEvent.step;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.source);
        parcel.writeInt(this.step);
    }
}
