package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class SubTunerFreqSet extends IVIMessage {
    public int freq = -1;

    public static final class Freq {
        public static final int FREQ_108 = 205;
        public static final int FREQ_87_5 = 0;
        public static final int FREQ_87_6 = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "FREQ_87_5";
                case 1:
                    return "FREQ_87_6";
                case FREQ_108 /*205*/:
                    return "FREQ_108";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.freq & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.SUB_TUNER_FREQ_SET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.freq = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("SubTunerFreqSet", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.freq = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.freq = parcel.readInt();
    }

    public SubTunerFreqSet setFreq(int i) {
        this.freq = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<SubTunerFreqSet(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.SUB_TUNER_FREQ_SET.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("freq=");
        stringBuffer.append("0x" + Integer.toHexString(this.freq));
        stringBuffer.append("(" + Freq.valueToString(this.freq) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            SubTunerFreqSet subTunerFreqSet = (SubTunerFreqSet) iVIMessage;
            if (subTunerFreqSet.freq >= 0) {
                this.freq = subTunerFreqSet.freq;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.freq);
    }
}
