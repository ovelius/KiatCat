package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskDspVersion extends IVIMessage {
    public int adspRomVersion1 = -1;
    public int adspRomVersion2 = -1;
    public int ident0 = -1;
    public int ident1 = -1;
    public int ident2 = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.ident0 & 255), (byte) (this.ident1 & 255), (byte) (this.ident2 & 255), (byte) ((this.adspRomVersion1 >>> 16) & 255), (byte) (((this.adspRomVersion1 >>> 8) & 255) << 0), (byte) (((this.adspRomVersion1 >>> 0) & 255) << 0), (byte) ((this.adspRomVersion2 >>> 16) & 255), (byte) (((this.adspRomVersion2 >>> 8) & 255) << 0), (byte) (((this.adspRomVersion2 >>> 0) & 255) << 0)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_DSP_VERSION.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.ident0 = 0;
        this.ident1 = 0;
        this.ident2 = 0;
        this.adspRomVersion1 = 0;
        this.adspRomVersion2 = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 9) {
            Log.e("AskDspVersion", "Invalid data size. Expects 9, but " + bArr.length + " is given");
            return false;
        }
        this.ident0 = (bArr[0] >>> 0) & 255;
        this.ident1 = (bArr[1] >>> 0) & 255;
        this.ident2 = (bArr[2] >>> 0) & 255;
        this.adspRomVersion1 = (((bArr[3] >>> 0) & 255) << 16) | (((bArr[4] >>> 0) & 255) << 8) | (((bArr[5] >>> 0) & 255) << 0);
        this.adspRomVersion2 = (((bArr[6] >>> 0) & 255) << 16) | (((bArr[7] >>> 0) & 255) << 8) | (((bArr[8] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.ident0 = parcel.readInt();
        this.ident1 = parcel.readInt();
        this.ident2 = parcel.readInt();
        this.adspRomVersion1 = parcel.readInt();
        this.adspRomVersion2 = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskDspVersion(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_DSP_VERSION.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("ident0=");
        stringBuffer.append("0x" + Integer.toHexString(this.ident0));
        stringBuffer.append(", ");
        stringBuffer.append("ident1=");
        stringBuffer.append("0x" + Integer.toHexString(this.ident1));
        stringBuffer.append(", ");
        stringBuffer.append("ident2=");
        stringBuffer.append("0x" + Integer.toHexString(this.ident2));
        stringBuffer.append(", ");
        stringBuffer.append("adspRomVersion1=");
        stringBuffer.append("0x" + Integer.toHexString(this.adspRomVersion1));
        stringBuffer.append(", ");
        stringBuffer.append("adspRomVersion2=");
        stringBuffer.append("0x" + Integer.toHexString(this.adspRomVersion2));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskDspVersion askDspVersion = (AskDspVersion) iVIMessage;
            if (askDspVersion.ident0 >= 0) {
                this.ident0 = askDspVersion.ident0;
            }
            if (askDspVersion.ident1 >= 0) {
                this.ident1 = askDspVersion.ident1;
            }
            if (askDspVersion.ident2 >= 0) {
                this.ident2 = askDspVersion.ident2;
            }
            if (askDspVersion.adspRomVersion1 >= 0) {
                this.adspRomVersion1 = askDspVersion.adspRomVersion1;
            }
            if (askDspVersion.adspRomVersion2 >= 0) {
                this.adspRomVersion2 = askDspVersion.adspRomVersion2;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.ident0);
        parcel.writeInt(this.ident1);
        parcel.writeInt(this.ident2);
        parcel.writeInt(this.adspRomVersion1);
        parcel.writeInt(this.adspRomVersion2);
    }
}
