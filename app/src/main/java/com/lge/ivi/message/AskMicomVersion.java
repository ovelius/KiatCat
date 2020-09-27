package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskMicomVersion extends IVIMessage {
    public int audioTuningVersion = -1;
    public int hiddenVersion = -1;
    public int hwVersionH = -1;
    public int hwVersionL = -1;
    public int radioTuningVersion = -1;
    public int swVersionH = -1;
    public int swVersionL = -1;
    public int swVersionM = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.swVersionH & 255), (byte) (this.swVersionM & 255), (byte) (this.swVersionL & 255), (byte) (this.radioTuningVersion & 255), (byte) (this.audioTuningVersion & 255), (byte) (this.hiddenVersion & 255), (byte) ((this.hwVersionH >>> 8) & 255), (byte) (((this.hwVersionH >>> 0) & 255) << 0), (byte) ((this.hwVersionL >>> 8) & 255), (byte) (((this.hwVersionL >>> 0) & 255) << 0)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_MICOM_VERSION.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.swVersionH = 0;
        this.swVersionM = 0;
        this.swVersionL = 0;
        this.radioTuningVersion = 0;
        this.audioTuningVersion = 0;
        this.hiddenVersion = 0;
        this.hwVersionH = 0;
        this.hwVersionL = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 10) {
            Log.e("AskMicomVersion", "Invalid data size. Expects 10, but " + bArr.length + " is given");
            return false;
        }
        this.swVersionH = (bArr[0] >>> 0) & 255;
        this.swVersionM = (bArr[1] >>> 0) & 255;
        this.swVersionL = (bArr[2] >>> 0) & 255;
        this.radioTuningVersion = (bArr[3] >>> 0) & 255;
        this.audioTuningVersion = (bArr[4] >>> 0) & 255;
        this.hiddenVersion = (bArr[5] >>> 0) & 255;
        this.hwVersionH = (((bArr[6] >>> 0) & 255) << 8) | (((bArr[7] >>> 0) & 255) << 0);
        this.hwVersionL = (((bArr[8] >>> 0) & 255) << 8) | (((bArr[9] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.swVersionH = parcel.readInt();
        this.swVersionM = parcel.readInt();
        this.swVersionL = parcel.readInt();
        this.radioTuningVersion = parcel.readInt();
        this.audioTuningVersion = parcel.readInt();
        this.hiddenVersion = parcel.readInt();
        this.hwVersionH = parcel.readInt();
        this.hwVersionL = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskMicomVersion(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_MICOM_VERSION.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("swVersionH=");
        stringBuffer.append("0x" + Integer.toHexString(this.swVersionH));
        stringBuffer.append(", ");
        stringBuffer.append("swVersionM=");
        stringBuffer.append("0x" + Integer.toHexString(this.swVersionM));
        stringBuffer.append(", ");
        stringBuffer.append("swVersionL=");
        stringBuffer.append("0x" + Integer.toHexString(this.swVersionL));
        stringBuffer.append(", ");
        stringBuffer.append("radioTuningVersion=");
        stringBuffer.append("0x" + Integer.toHexString(this.radioTuningVersion));
        stringBuffer.append(", ");
        stringBuffer.append("audioTuningVersion=");
        stringBuffer.append("0x" + Integer.toHexString(this.audioTuningVersion));
        stringBuffer.append(", ");
        stringBuffer.append("hiddenVersion=");
        stringBuffer.append("0x" + Integer.toHexString(this.hiddenVersion));
        stringBuffer.append(", ");
        stringBuffer.append("hwVersionH=");
        stringBuffer.append("0x" + Integer.toHexString(this.hwVersionH));
        stringBuffer.append(", ");
        stringBuffer.append("hwVersionL=");
        stringBuffer.append("0x" + Integer.toHexString(this.hwVersionL));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskMicomVersion askMicomVersion = (AskMicomVersion) iVIMessage;
            if (askMicomVersion.swVersionH >= 0) {
                this.swVersionH = askMicomVersion.swVersionH;
            }
            if (askMicomVersion.swVersionM >= 0) {
                this.swVersionM = askMicomVersion.swVersionM;
            }
            if (askMicomVersion.swVersionL >= 0) {
                this.swVersionL = askMicomVersion.swVersionL;
            }
            if (askMicomVersion.radioTuningVersion >= 0) {
                this.radioTuningVersion = askMicomVersion.radioTuningVersion;
            }
            if (askMicomVersion.audioTuningVersion >= 0) {
                this.audioTuningVersion = askMicomVersion.audioTuningVersion;
            }
            if (askMicomVersion.hiddenVersion >= 0) {
                this.hiddenVersion = askMicomVersion.hiddenVersion;
            }
            if (askMicomVersion.hwVersionH >= 0) {
                this.hwVersionH = askMicomVersion.hwVersionH;
            }
            if (askMicomVersion.hwVersionL >= 0) {
                this.hwVersionL = askMicomVersion.hwVersionL;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.swVersionH);
        parcel.writeInt(this.swVersionM);
        parcel.writeInt(this.swVersionL);
        parcel.writeInt(this.radioTuningVersion);
        parcel.writeInt(this.audioTuningVersion);
        parcel.writeInt(this.hiddenVersion);
        parcel.writeInt(this.hwVersionH);
        parcel.writeInt(this.hwVersionL);
    }
}
