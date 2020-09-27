package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class RadioPresetRecall extends IVIMessage {
    public int band = -1;
    public int freq1 = -1;
    public int freq2 = -1;
    public int presetNum = -1;

    public static final class Band {

        /* renamed from: AM */
        public static final int f676AM = 3;
        public static final int FM1 = 1;
        public static final int FM2 = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 1:
                    return "FM1";
                case 2:
                    return "FM2";
                case 3:
                    return "AM";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.band & 255), (byte) (this.presetNum & 255), (byte) (this.freq1 & 255), (byte) (this.freq2 & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.RADIO_PRESET_RECALL.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.band = 0;
        this.presetNum = 0;
        this.freq1 = 0;
        this.freq2 = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 4) {
            Log.e("RadioPresetRecall", "Invalid data size. Expects 4, but " + bArr.length + " is given");
            return false;
        }
        this.band = (bArr[0] >>> 0) & 255;
        this.presetNum = (bArr[1] >>> 0) & 255;
        this.freq1 = (bArr[2] >>> 0) & 255;
        this.freq2 = (bArr[3] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.band = parcel.readInt();
        this.presetNum = parcel.readInt();
        this.freq1 = parcel.readInt();
        this.freq2 = parcel.readInt();
    }

    public RadioPresetRecall setBand(int i) {
        this.band = i;
        return this;
    }

    public RadioPresetRecall setFreq1(int i) {
        this.freq1 = i;
        return this;
    }

    public RadioPresetRecall setFreq2(int i) {
        this.freq2 = i;
        return this;
    }

    public RadioPresetRecall setPresetNum(int i) {
        this.presetNum = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<RadioPresetRecall(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.RADIO_PRESET_RECALL.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("band=");
        stringBuffer.append("0x" + Integer.toHexString(this.band));
        stringBuffer.append("(" + Band.valueToString(this.band) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("presetNum=");
        stringBuffer.append("0x" + Integer.toHexString(this.presetNum));
        stringBuffer.append(", ");
        stringBuffer.append("freq1=");
        stringBuffer.append("0x" + Integer.toHexString(this.freq1));
        stringBuffer.append(", ");
        stringBuffer.append("freq2=");
        stringBuffer.append("0x" + Integer.toHexString(this.freq2));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            RadioPresetRecall radioPresetRecall = (RadioPresetRecall) iVIMessage;
            if (radioPresetRecall.band >= 0) {
                this.band = radioPresetRecall.band;
            }
            if (radioPresetRecall.presetNum >= 0) {
                this.presetNum = radioPresetRecall.presetNum;
            }
            if (radioPresetRecall.freq1 >= 0) {
                this.freq1 = radioPresetRecall.freq1;
            }
            if (radioPresetRecall.freq2 >= 0) {
                this.freq2 = radioPresetRecall.freq2;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.band);
        parcel.writeInt(this.presetNum);
        parcel.writeInt(this.freq1);
        parcel.writeInt(this.freq2);
    }
}
