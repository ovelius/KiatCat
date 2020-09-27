package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DabToFmQuality extends IVIMessage {
    public int loss = -1;

    /* renamed from: mp */
    public int f590mp = -1;
    public int quality = -1;
    public int strength = -1;
    public int usn = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.quality & 255), (byte) (this.strength & 255), (byte) (this.f590mp & 255), (byte) (this.usn & 255), (byte) (this.loss & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DAB_TO_FM_QUALITY.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.quality = 0;
        this.strength = 0;
        this.f590mp = 0;
        this.usn = 0;
        this.loss = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 5) {
            Log.e("DabToFmQuality", "Invalid data size. Expects 5, but " + bArr.length + " is given");
            return false;
        }
        this.quality = (bArr[0] >>> 0) & 255;
        this.strength = (bArr[1] >>> 0) & 255;
        this.f590mp = (bArr[2] >>> 0) & 255;
        this.usn = (bArr[3] >>> 0) & 255;
        this.loss = (bArr[4] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.quality = parcel.readInt();
        this.strength = parcel.readInt();
        this.f590mp = parcel.readInt();
        this.usn = parcel.readInt();
        this.loss = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DabToFmQuality(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DAB_TO_FM_QUALITY.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("quality=");
        stringBuffer.append("0x" + Integer.toHexString(this.quality));
        stringBuffer.append(", ");
        stringBuffer.append("strength=");
        stringBuffer.append("0x" + Integer.toHexString(this.strength));
        stringBuffer.append(", ");
        stringBuffer.append("mp=");
        stringBuffer.append("0x" + Integer.toHexString(this.f590mp));
        stringBuffer.append(", ");
        stringBuffer.append("usn=");
        stringBuffer.append("0x" + Integer.toHexString(this.usn));
        stringBuffer.append(", ");
        stringBuffer.append("loss=");
        stringBuffer.append("0x" + Integer.toHexString(this.loss));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DabToFmQuality dabToFmQuality = (DabToFmQuality) iVIMessage;
            if (dabToFmQuality.quality >= 0) {
                this.quality = dabToFmQuality.quality;
            }
            if (dabToFmQuality.strength >= 0) {
                this.strength = dabToFmQuality.strength;
            }
            if (dabToFmQuality.f590mp >= 0) {
                this.f590mp = dabToFmQuality.f590mp;
            }
            if (dabToFmQuality.usn >= 0) {
                this.usn = dabToFmQuality.usn;
            }
            if (dabToFmQuality.loss >= 0) {
                this.loss = dabToFmQuality.loss;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.quality);
        parcel.writeInt(this.strength);
        parcel.writeInt(this.f590mp);
        parcel.writeInt(this.usn);
        parcel.writeInt(this.loss);
    }
}
