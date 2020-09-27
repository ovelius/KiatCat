package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DiagnosticInfoResponseAm extends IVIMessage {
    public int adj = -1;

    /* renamed from: bw */
    public int f618bw = -1;
    public int freq = -1;
    public int level = -1;
    public int levelThreshold = -1;
    public int mode = -1;
    public int offset = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.mode & 255), (byte) ((this.freq >>> 8) & 255), (byte) (((this.freq >>> 0) & 255) << 0), (byte) (this.level & 255), (byte) (this.offset & 255), (byte) (this.f618bw & 255), (byte) (this.adj & 255), (byte) (this.levelThreshold & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_AM.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.freq = 0;
        this.level = 0;
        this.offset = 0;
        this.f618bw = 0;
        this.adj = 0;
        this.levelThreshold = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("DiagnosticInfoResponseAm", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        this.freq = (((bArr[1] >>> 0) & 255) << 8) | (((bArr[2] >>> 0) & 255) << 0);
        this.level = (bArr[3] >>> 0) & 255;
        this.offset = (bArr[4] >>> 0) & 255;
        this.f618bw = (bArr[5] >>> 0) & 255;
        this.adj = (bArr[6] >>> 0) & 255;
        this.levelThreshold = (bArr[7] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.freq = parcel.readInt();
        this.level = parcel.readInt();
        this.offset = parcel.readInt();
        this.f618bw = parcel.readInt();
        this.adj = parcel.readInt();
        this.levelThreshold = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DiagnosticInfoResponseAm(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_AM.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append(", ");
        stringBuffer.append("freq=");
        stringBuffer.append("0x" + Integer.toHexString(this.freq));
        stringBuffer.append(", ");
        stringBuffer.append("level=");
        stringBuffer.append("0x" + Integer.toHexString(this.level));
        stringBuffer.append(", ");
        stringBuffer.append("offset=");
        stringBuffer.append("0x" + Integer.toHexString(this.offset));
        stringBuffer.append(", ");
        stringBuffer.append("bw=");
        stringBuffer.append("0x" + Integer.toHexString(this.f618bw));
        stringBuffer.append(", ");
        stringBuffer.append("adj=");
        stringBuffer.append("0x" + Integer.toHexString(this.adj));
        stringBuffer.append(", ");
        stringBuffer.append("levelThreshold=");
        stringBuffer.append("0x" + Integer.toHexString(this.levelThreshold));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DiagnosticInfoResponseAm diagnosticInfoResponseAm = (DiagnosticInfoResponseAm) iVIMessage;
            if (diagnosticInfoResponseAm.mode >= 0) {
                this.mode = diagnosticInfoResponseAm.mode;
            }
            if (diagnosticInfoResponseAm.freq >= 0) {
                this.freq = diagnosticInfoResponseAm.freq;
            }
            if (diagnosticInfoResponseAm.level >= 0) {
                this.level = diagnosticInfoResponseAm.level;
            }
            if (diagnosticInfoResponseAm.offset >= 0) {
                this.offset = diagnosticInfoResponseAm.offset;
            }
            if (diagnosticInfoResponseAm.f618bw >= 0) {
                this.f618bw = diagnosticInfoResponseAm.f618bw;
            }
            if (diagnosticInfoResponseAm.adj >= 0) {
                this.adj = diagnosticInfoResponseAm.adj;
            }
            if (diagnosticInfoResponseAm.levelThreshold >= 0) {
                this.levelThreshold = diagnosticInfoResponseAm.levelThreshold;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
        parcel.writeInt(this.freq);
        parcel.writeInt(this.level);
        parcel.writeInt(this.offset);
        parcel.writeInt(this.f618bw);
        parcel.writeInt(this.adj);
        parcel.writeInt(this.levelThreshold);
    }
}
