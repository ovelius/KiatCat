package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class FmLinking extends IVIMessage {
    public int freq1 = -1;
    public int freq2 = -1;
    public int freq3 = -1;
    public int pi1 = -1;
    public int pi2 = -1;
    public int pi3 = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.freq1 & 255), (byte) ((this.pi1 >>> 8) & 255), (byte) (((this.pi1 >>> 0) & 255) << 0), (byte) (this.freq2 & 255), (byte) ((this.pi2 >>> 8) & 255), (byte) (((this.pi2 >>> 0) & 255) << 0), (byte) (this.freq3 & 255), (byte) ((this.pi3 >>> 8) & 255), (byte) (((this.pi3 >>> 0) & 255) << 0)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.FM_LINKING.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.freq1 = 0;
        this.pi1 = 0;
        this.freq2 = 0;
        this.pi2 = 0;
        this.freq3 = 0;
        this.pi3 = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 9) {
            Log.e("FmLinking", "Invalid data size. Expects 9, but " + bArr.length + " is given");
            return false;
        }
        this.freq1 = (bArr[0] >>> 0) & 255;
        this.pi1 = (((bArr[1] >>> 0) & 255) << 8) | (((bArr[2] >>> 0) & 255) << 0);
        this.freq2 = (bArr[3] >>> 0) & 255;
        this.pi2 = (((bArr[4] >>> 0) & 255) << 8) | (((bArr[5] >>> 0) & 255) << 0);
        this.freq3 = (bArr[6] >>> 0) & 255;
        this.pi3 = (((bArr[7] >>> 0) & 255) << 8) | (((bArr[8] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.freq1 = parcel.readInt();
        this.pi1 = parcel.readInt();
        this.freq2 = parcel.readInt();
        this.pi2 = parcel.readInt();
        this.freq3 = parcel.readInt();
        this.pi3 = parcel.readInt();
    }

    public FmLinking setFreq1(int i) {
        this.freq1 = i;
        return this;
    }

    public FmLinking setFreq2(int i) {
        this.freq2 = i;
        return this;
    }

    public FmLinking setFreq3(int i) {
        this.freq3 = i;
        return this;
    }

    public FmLinking setPi1(int i) {
        this.pi1 = i;
        return this;
    }

    public FmLinking setPi2(int i) {
        this.pi2 = i;
        return this;
    }

    public FmLinking setPi3(int i) {
        this.pi3 = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<FmLinking(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.FM_LINKING.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("freq1=");
        stringBuffer.append("0x" + Integer.toHexString(this.freq1));
        stringBuffer.append(", ");
        stringBuffer.append("pi1=");
        stringBuffer.append("0x" + Integer.toHexString(this.pi1));
        stringBuffer.append(", ");
        stringBuffer.append("freq2=");
        stringBuffer.append("0x" + Integer.toHexString(this.freq2));
        stringBuffer.append(", ");
        stringBuffer.append("pi2=");
        stringBuffer.append("0x" + Integer.toHexString(this.pi2));
        stringBuffer.append(", ");
        stringBuffer.append("freq3=");
        stringBuffer.append("0x" + Integer.toHexString(this.freq3));
        stringBuffer.append(", ");
        stringBuffer.append("pi3=");
        stringBuffer.append("0x" + Integer.toHexString(this.pi3));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            FmLinking fmLinking = (FmLinking) iVIMessage;
            if (fmLinking.freq1 >= 0) {
                this.freq1 = fmLinking.freq1;
            }
            if (fmLinking.pi1 >= 0) {
                this.pi1 = fmLinking.pi1;
            }
            if (fmLinking.freq2 >= 0) {
                this.freq2 = fmLinking.freq2;
            }
            if (fmLinking.pi2 >= 0) {
                this.pi2 = fmLinking.pi2;
            }
            if (fmLinking.freq3 >= 0) {
                this.freq3 = fmLinking.freq3;
            }
            if (fmLinking.pi3 >= 0) {
                this.pi3 = fmLinking.pi3;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.freq1);
        parcel.writeInt(this.pi1);
        parcel.writeInt(this.freq2);
        parcel.writeInt(this.pi2);
        parcel.writeInt(this.freq3);
        parcel.writeInt(this.pi3);
    }
}
