package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskMkbdMonVersion extends IVIMessage {
    public int canId = -1;
    public int canVerMajor = -1;
    public int canVerMinor = -1;
    public int data1 = -1;
    public int data2 = -1;
    public int dataSize = -1;
    public int hwVerMajor = -1;
    public int hwVerMinor = -1;
    public int swVerMajor = -1;
    public int swVerMinor = -1;

    public byte[] compose() {
        return new byte[]{(byte) ((this.canId >>> 8) & 255), (byte) (((this.canId >>> 0) & 255) << 0), (byte) (this.dataSize & 255), (byte) (this.data1 & 255), (byte) (this.data2 & 255), (byte) (this.canVerMajor & 255), (byte) (this.canVerMinor & 255), (byte) (this.hwVerMajor & 255), (byte) (this.hwVerMinor & 255), (byte) (this.swVerMajor & 255), (byte) (this.swVerMinor & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_MKBD_MON_VERSION.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.canId = 0;
        this.dataSize = 0;
        this.data1 = 0;
        this.data2 = 0;
        this.canVerMajor = 0;
        this.canVerMinor = 0;
        this.hwVerMajor = 0;
        this.hwVerMinor = 0;
        this.swVerMajor = 0;
        this.swVerMinor = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 11) {
            Log.e("AskMkbdMonVersion", "Invalid data size. Expects 11, but " + bArr.length + " is given");
            return false;
        }
        this.canId = (((bArr[0] >>> 0) & 255) << 8) | (((bArr[1] >>> 0) & 255) << 0);
        this.dataSize = (bArr[2] >>> 0) & 255;
        this.data1 = (bArr[3] >>> 0) & 255;
        this.data2 = (bArr[4] >>> 0) & 255;
        this.canVerMajor = (bArr[5] >>> 0) & 255;
        this.canVerMinor = (bArr[6] >>> 0) & 255;
        this.hwVerMajor = (bArr[7] >>> 0) & 255;
        this.hwVerMinor = (bArr[8] >>> 0) & 255;
        this.swVerMajor = (bArr[9] >>> 0) & 255;
        this.swVerMinor = (bArr[10] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.canId = parcel.readInt();
        this.dataSize = parcel.readInt();
        this.data1 = parcel.readInt();
        this.data2 = parcel.readInt();
        this.canVerMajor = parcel.readInt();
        this.canVerMinor = parcel.readInt();
        this.hwVerMajor = parcel.readInt();
        this.hwVerMinor = parcel.readInt();
        this.swVerMajor = parcel.readInt();
        this.swVerMinor = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskMkbdMonVersion(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_MKBD_MON_VERSION.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("canId=");
        stringBuffer.append("0x" + Integer.toHexString(this.canId));
        stringBuffer.append(", ");
        stringBuffer.append("dataSize=");
        stringBuffer.append("0x" + Integer.toHexString(this.dataSize));
        stringBuffer.append(", ");
        stringBuffer.append("data1=");
        stringBuffer.append("0x" + Integer.toHexString(this.data1));
        stringBuffer.append(", ");
        stringBuffer.append("data2=");
        stringBuffer.append("0x" + Integer.toHexString(this.data2));
        stringBuffer.append(", ");
        stringBuffer.append("canVerMajor=");
        stringBuffer.append("0x" + Integer.toHexString(this.canVerMajor));
        stringBuffer.append(", ");
        stringBuffer.append("canVerMinor=");
        stringBuffer.append("0x" + Integer.toHexString(this.canVerMinor));
        stringBuffer.append(", ");
        stringBuffer.append("hwVerMajor=");
        stringBuffer.append("0x" + Integer.toHexString(this.hwVerMajor));
        stringBuffer.append(", ");
        stringBuffer.append("hwVerMinor=");
        stringBuffer.append("0x" + Integer.toHexString(this.hwVerMinor));
        stringBuffer.append(", ");
        stringBuffer.append("swVerMajor=");
        stringBuffer.append("0x" + Integer.toHexString(this.swVerMajor));
        stringBuffer.append(", ");
        stringBuffer.append("swVerMinor=");
        stringBuffer.append("0x" + Integer.toHexString(this.swVerMinor));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskMkbdMonVersion askMkbdMonVersion = (AskMkbdMonVersion) iVIMessage;
            if (askMkbdMonVersion.canId >= 0) {
                this.canId = askMkbdMonVersion.canId;
            }
            if (askMkbdMonVersion.dataSize >= 0) {
                this.dataSize = askMkbdMonVersion.dataSize;
            }
            if (askMkbdMonVersion.data1 >= 0) {
                this.data1 = askMkbdMonVersion.data1;
            }
            if (askMkbdMonVersion.data2 >= 0) {
                this.data2 = askMkbdMonVersion.data2;
            }
            if (askMkbdMonVersion.canVerMajor >= 0) {
                this.canVerMajor = askMkbdMonVersion.canVerMajor;
            }
            if (askMkbdMonVersion.canVerMinor >= 0) {
                this.canVerMinor = askMkbdMonVersion.canVerMinor;
            }
            if (askMkbdMonVersion.hwVerMajor >= 0) {
                this.hwVerMajor = askMkbdMonVersion.hwVerMajor;
            }
            if (askMkbdMonVersion.hwVerMinor >= 0) {
                this.hwVerMinor = askMkbdMonVersion.hwVerMinor;
            }
            if (askMkbdMonVersion.swVerMajor >= 0) {
                this.swVerMajor = askMkbdMonVersion.swVerMajor;
            }
            if (askMkbdMonVersion.swVerMinor >= 0) {
                this.swVerMinor = askMkbdMonVersion.swVerMinor;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.canId);
        parcel.writeInt(this.dataSize);
        parcel.writeInt(this.data1);
        parcel.writeInt(this.data2);
        parcel.writeInt(this.canVerMajor);
        parcel.writeInt(this.canVerMinor);
        parcel.writeInt(this.hwVerMajor);
        parcel.writeInt(this.hwVerMinor);
        parcel.writeInt(this.swVerMajor);
        parcel.writeInt(this.swVerMinor);
    }
}
