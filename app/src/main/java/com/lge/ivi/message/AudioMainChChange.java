package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class AudioMainChChange extends IVIMessage {
    public int bandOrType = -1;
    public int source = -1;

    public static final class BandOrType {
        public static final int ANALOG_IPOD = 1;
        public static final int CARPLAY_MEDIA = 1;
        public static final int CD_DA = 1;
        public static final int CD_MP3 = 2;
        public static final int DIGITAL_IPOD = 2;
        public static final int DMB_TV = 1;
        public static final int FM1 = 1;
        public static final int FM2 = 2;
        public static final int NEWS_DMB_RADIO = 2;
        public static final int NOT_REQUIRED = 0;

        /* renamed from: TA */
        public static final int f513TA = 1;
        public static final int USB_DIVX = 2;
        public static final int USB_MP3 = 1;
        public static final int USB_MY_MUSIC = 3;
        public static final int XM1 = 1;
        public static final int XM2 = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_REQUIRED";
                case 1:
                    return "FM1/XM1/USB_MP3/CD_DA/DMB_TV/ANALOG_IPOD/TA/CARPLAY_MEDIA";
                case 2:
                    return "FM2/XM2/USB_DIVX/CD_MP3/NEWS_DMB_RADIO/DIGITAL_IPOD";
                case 3:
                    return "USB_MY_MUSIC";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Source {

        /* renamed from: AM */
        public static final int f514AM = 1;
        public static final int AUX = 6;
        public static final int AV_OFF = 16;
        public static final int BT_AUDIO = 5;
        public static final int CARPLAY = 18;
        public static final int CD_DECK = 2;
        public static final int DAB = 7;
        public static final int DAB_INFO = 14;
        public static final int DMB = 8;

        /* renamed from: FM */
        public static final int f515FM = 0;
        public static final int GPM_MEDIA = 21;
        public static final int IPOD = 4;
        public static final int NOISE = 33;
        public static final int RDS = 11;
        public static final int USB = 3;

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
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_IPOD;
                case 5:
                    return "BT_AUDIO";
                case 6:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_AUX;
                case 7:
                    return "DAB";
                case 8:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_DMB;
                case 11:
                    return "RDS";
                case 14:
                    return "DAB_INFO";
                case 16:
                    return "AV_OFF";
                case 18:
                    return MetaInfo.EXTRA_APP_TYPE_CARPLAY;
                case 21:
                    return "GPM_MEDIA";
                case 33:
                    return "NOISE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.source & 255), (byte) (this.bandOrType & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.AUDIO_MAIN_CH_CHANGE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.source = 0;
        this.bandOrType = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("AudioMainChChange", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.source = (bArr[0] >>> 0) & 255;
        this.bandOrType = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.source = parcel.readInt();
        this.bandOrType = parcel.readInt();
    }

    public AudioMainChChange setBandOrType(int i) {
        this.bandOrType = i;
        return this;
    }

    public AudioMainChChange setSource(int i) {
        this.source = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AudioMainChChange(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.AUDIO_MAIN_CH_CHANGE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("source=");
        stringBuffer.append("0x" + Integer.toHexString(this.source));
        stringBuffer.append("(" + Source.valueToString(this.source) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("bandOrType=");
        stringBuffer.append("0x" + Integer.toHexString(this.bandOrType));
        stringBuffer.append("(" + BandOrType.valueToString(this.bandOrType) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AudioMainChChange audioMainChChange = (AudioMainChChange) iVIMessage;
            if (audioMainChChange.source >= 0) {
                this.source = audioMainChChange.source;
            }
            if (audioMainChChange.bandOrType >= 0) {
                this.bandOrType = audioMainChChange.bandOrType;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.source);
        parcel.writeInt(this.bandOrType);
    }
}
