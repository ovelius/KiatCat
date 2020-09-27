package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class SoundSourceScaleCtrl extends IVIMessage {
    public int data = -1;
    public int mode = -1;

    public static final class Mode {

        /* renamed from: AM */
        public static final int f680AM = 1;
        public static final int AUX = 13;
        public static final int BT_AUDIO = 12;
        public static final int CARPLAY_ALERT = 11;
        public static final int CARPLAY_MEDIA = 6;
        public static final int CARPLAY_NAVI = 8;
        public static final int CARPLAY_PHONE = 9;
        public static final int CARPLAY_PHONE_BELL = 10;
        public static final int CARPLAY_SIRI = 7;
        public static final int CD_DECK = 2;
        public static final int DAB = 20;
        public static final int DMB_RADIO = 16;
        public static final int DMB_TV = 15;

        /* renamed from: FM */
        public static final int f681FM = 0;
        public static final int GPM_GUIDANCE = 30;
        public static final int GPM_MEDIA = 29;
        public static final int GPM_VR = 31;
        public static final int IBOX_CALL = 33;
        public static final int IPOD_ANALOG = 4;
        public static final int IPOD_DIGITAL = 5;
        public static final int NAVI = 25;
        public static final int PHONE = 23;
        public static final int PHONE_BELL = 22;
        public static final int PHONE_BELL_INBAND = 32;
        public static final int USB = 3;

        /* renamed from: VR */
        public static final int f682VR = 24;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "FM";
                case 1:
                    return "AM";
                case 2:
                    return "CD_DECK";
                case 3:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_USB;
                case 4:
                    return "IPOD_ANALOG";
                case 5:
                    return "IPOD_DIGITAL";
                case 6:
                    return "CARPLAY_MEDIA";
                case 7:
                    return "CARPLAY_SIRI";
                case 8:
                    return "CARPLAY_NAVI";
                case 9:
                    return "CARPLAY_PHONE";
                case 10:
                    return "CARPLAY_PHONE_BELL";
                case 11:
                    return "CARPLAY_ALERT";
                case 12:
                    return "BT_AUDIO";
                case 13:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_AUX;
                case 15:
                    return "DMB_TV";
                case 16:
                    return "DMB_RADIO";
                case 20:
                    return "DAB";
                case 22:
                    return "PHONE_BELL";
                case 23:
                    return MetaInfo.EXTRA_APP_TYPE_PHONE;
                case 24:
                    return "VR";
                case 25:
                    return MetaInfo.EXTRA_APP_TYPE_NAVI;
                case 29:
                    return "GPM_MEDIA";
                case 30:
                    return "GPM_GUIDANCE";
                case 31:
                    return "GPM_VR";
                case 32:
                    return "PHONE_BELL_INBAND";
                case 33:
                    return "IBOX_CALL";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.mode & 255), (byte) ((this.data >>> 8) & 255), (byte) (((this.data >>> 0) & 255) << 0)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.SOUND_SOURCE_SCALE_CTRL.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.data = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 3) {
            Log.e("SoundSourceScaleCtrl", "Invalid data size. Expects 3, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        this.data = (((bArr[1] >>> 0) & 255) << 8) | (((bArr[2] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.data = parcel.readInt();
    }

    public SoundSourceScaleCtrl setData(int i) {
        this.data = i;
        return this;
    }

    public SoundSourceScaleCtrl setMode(int i) {
        this.mode = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<SoundSourceScaleCtrl(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.SOUND_SOURCE_SCALE_CTRL.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append("(" + Mode.valueToString(this.mode) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("data=");
        stringBuffer.append("0x" + Integer.toHexString(this.data));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            SoundSourceScaleCtrl soundSourceScaleCtrl = (SoundSourceScaleCtrl) iVIMessage;
            if (soundSourceScaleCtrl.mode >= 0) {
                this.mode = soundSourceScaleCtrl.mode;
            }
            if (soundSourceScaleCtrl.data >= 0) {
                this.data = soundSourceScaleCtrl.data;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
        parcel.writeInt(this.data);
    }
}
