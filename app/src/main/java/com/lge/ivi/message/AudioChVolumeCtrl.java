package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class AudioChVolumeCtrl extends IVIMessage {
    public int channel = -1;
    public int step = -1;

    public static final class Channel {
        public static final int AV_VOL_CHANGE = 242;
        public static final int AV_VOL_DOWN = 241;
        public static final int AV_VOL_UP = 240;
        public static final int BEEP = 7;
        public static final int BT_AUDIO = 12;
        public static final int CHIME = 6;
        public static final int DAB_INFO = 11;
        public static final int HANDSFREE = 0;
        public static final int NAVI = 1;
        public static final int PHONE_BELL = 2;
        public static final int RDS_ALARM = 10;
        public static final int RDS_NEWS = 9;
        public static final int RDS_TA = 8;
        public static final int TMU_CALL = 4;
        public static final int TMU_TBT = 5;
        public static final int VOL_DOWN = 244;
        public static final int VOL_UP = 243;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "HANDSFREE";
                case 1:
                    return MetaInfo.EXTRA_APP_TYPE_NAVI;
                case 2:
                    return "PHONE_BELL";
                case 4:
                    return "TMU_CALL";
                case 5:
                    return "TMU_TBT";
                case 6:
                    return "CHIME";
                case 7:
                    return "BEEP";
                case 8:
                    return "RDS_TA";
                case 9:
                    return "RDS_NEWS";
                case 10:
                    return "RDS_ALARM";
                case 11:
                    return "DAB_INFO";
                case 12:
                    return "BT_AUDIO";
                case 240:
                    return "AV_VOL_UP";
                case 241:
                    return "AV_VOL_DOWN";
                case AV_VOL_CHANGE /*242*/:
                    return "AV_VOL_CHANGE";
                case VOL_UP /*243*/:
                    return "VOL_UP";
                case VOL_DOWN /*244*/:
                    return "VOL_DOWN";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.channel & 255), (byte) (this.step & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.AUDIO_CH_VOLUME_CTRL.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.channel = 0;
        this.step = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("AudioChVolumeCtrl", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.channel = (bArr[0] >>> 0) & 255;
        this.step = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.channel = parcel.readInt();
        this.step = parcel.readInt();
    }

    public AudioChVolumeCtrl setChannel(int i) {
        this.channel = i;
        return this;
    }

    public AudioChVolumeCtrl setStep(int i) {
        this.step = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AudioChVolumeCtrl(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.AUDIO_CH_VOLUME_CTRL.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("channel=");
        stringBuffer.append("0x" + Integer.toHexString(this.channel));
        stringBuffer.append("(" + Channel.valueToString(this.channel) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("step=");
        stringBuffer.append("0x" + Integer.toHexString(this.step));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AudioChVolumeCtrl audioChVolumeCtrl = (AudioChVolumeCtrl) iVIMessage;
            if (audioChVolumeCtrl.channel >= 0) {
                this.channel = audioChVolumeCtrl.channel;
            }
            if (audioChVolumeCtrl.step >= 0) {
                this.step = audioChVolumeCtrl.step;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.channel);
        parcel.writeInt(this.step);
    }
}
