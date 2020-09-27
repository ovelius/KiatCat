package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class AskAudioLastMemory extends IVIMessage {
    public int[] audioSourceList;
    public int[] bandList;

    public static final class AudioSource {

        /* renamed from: AM */
        public static final int f489AM = 1;
        public static final int AUX = 6;
        public static final int AV_OFF = 16;
        public static final int BT_AUDIO = 5;
        public static final int CARPLAY = 18;
        public static final int CD_DECK = 2;
        public static final int DAB = 7;
        public static final int DMB = 8;

        /* renamed from: FM */
        public static final int f490FM = 0;
        public static final int GPM_MEDIA = 21;
        public static final int IPOD = 4;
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
                case 16:
                    return "AV_OFF";
                case 18:
                    return MetaInfo.EXTRA_APP_TYPE_CARPLAY;
                case 21:
                    return "GPM_MEDIA";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Band {
        public static final int ANALOG_IPOD = 1;
        public static final int CARPLAY_MEDIA = 1;
        public static final int CD_DA = 1;
        public static final int CD_MP3 = 2;
        public static final int DIGITAL_IPOD = 2;
        public static final int DMB_RADIO = 2;
        public static final int DMB_TV = 1;
        public static final int FM1 = 1;
        public static final int FM2 = 2;
        public static final int NO_BAND = 0;
        public static final int USB_DIVX = 2;
        public static final int USB_MP3 = 1;
        public static final int XM1 = 1;
        public static final int XM2 = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NO_BAND";
                case 1:
                    return "FM1/XM1/USB_MP3/CD_DA/DMB_TV/ANALOG_IPOD/CARPLAY_MEDIA";
                case 2:
                    return "FM2/XM2/USB_DIVX/CD_MP3/DMB_RADIO/DIGITAL_IPOD";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        int i = 0;
        byte[] bArr = new byte[16];
        if (this.audioSourceList != null && this.audioSourceList.length == 8) {
            int i2 = 0;
            int i3 = 0;
            while (i3 < this.audioSourceList.length) {
                bArr[i2] = (byte) ((this.audioSourceList[i3] >>> 0) & 255);
                i3++;
                i2++;
            }
        }
        if (this.bandList != null && this.bandList.length == 8) {
            int i4 = 8;
            while (i < this.bandList.length) {
                bArr[i4] = (byte) ((this.bandList[i] >>> 0) & 255);
                i++;
                i4++;
            }
        }
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_AUDIO_LAST_MEMORY.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.audioSourceList = null;
        this.bandList = null;
    }

    public boolean parse(byte[] bArr, int i) {
        int i2 = 0;
        if (i != 16) {
            Log.e("AskAudioLastMemory", "Invalid data size. Expects 16, but " + bArr.length + " is given");
            return false;
        }
        this.audioSourceList = new int[8];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.audioSourceList.length) {
            this.audioSourceList[i4] = (bArr[i3] >>> 0) & 255;
            i4++;
            i3++;
        }
        this.bandList = new int[8];
        int i5 = 8;
        while (i2 < this.bandList.length) {
            this.bandList[i2] = (bArr[i5] >>> 0) & 255;
            i2++;
            i5++;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.audioSourceList = parcel.createIntArray();
        this.bandList = parcel.createIntArray();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskAudioLastMemory(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_AUDIO_LAST_MEMORY.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("audioSourceList=");
        for (int hexString : this.audioSourceList) {
            stringBuffer.append("0x" + Integer.toHexString(hexString) + ", ");
        }
        stringBuffer.append("bandList=");
        for (int hexString2 : this.bandList) {
            stringBuffer.append("0x" + Integer.toHexString(hexString2) + ", ");
        }
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskAudioLastMemory askAudioLastMemory = (AskAudioLastMemory) iVIMessage;
            if (askAudioLastMemory.audioSourceList != null) {
                if (askAudioLastMemory.audioSourceList.length != 8) {
                    throw new IllegalArgumentException("Given message has invalid arg audioSourceList. Expected size is 8, but " + askAudioLastMemory.audioSourceList.length + " is given");
                }
                this.audioSourceList = (int[]) askAudioLastMemory.audioSourceList.clone();
            }
            if (askAudioLastMemory.bandList != null) {
                if (askAudioLastMemory.bandList.length != 8) {
                    throw new IllegalArgumentException("Given message has invalid arg bandList. Expected size is 8, but " + askAudioLastMemory.bandList.length + " is given");
                }
                this.bandList = (int[]) askAudioLastMemory.bandList.clone();
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeIntArray(this.audioSourceList);
        parcel.writeIntArray(this.bandList);
    }
}
