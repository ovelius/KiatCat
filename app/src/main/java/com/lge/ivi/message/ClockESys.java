package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class ClockESys extends IVIMessage {
    public int clockCanVerMajor = -1;
    public int clockCanVerMinor = -1;
    public int clockHwVerMajor = -1;
    public int clockHwVerMinor = -1;
    public int clockSwVerMajor = -1;
    public int clockSwVerMinor = -1;

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) (this.clockSwVerMajor & 255);
        bArr[1] = (byte) (this.clockSwVerMinor & 255);
        bArr[2] = (byte) (this.clockCanVerMajor & 255);
        bArr[3] = (byte) (this.clockCanVerMinor & 255);
        bArr[6] = (byte) (this.clockHwVerMajor & 255);
        bArr[7] = (byte) (this.clockHwVerMinor & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CLOCK_E_SYS.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.clockSwVerMajor = 0;
        this.clockSwVerMinor = 0;
        this.clockCanVerMajor = 0;
        this.clockCanVerMinor = 0;
        this.clockHwVerMajor = 0;
        this.clockHwVerMinor = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("ClockESys", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.clockSwVerMajor = (bArr[0] >>> 0) & 255;
        this.clockSwVerMinor = (bArr[1] >>> 0) & 255;
        this.clockCanVerMajor = (bArr[2] >>> 0) & 255;
        this.clockCanVerMinor = (bArr[3] >>> 0) & 255;
        this.clockHwVerMajor = (bArr[6] >>> 0) & 255;
        this.clockHwVerMinor = (bArr[7] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.clockSwVerMajor = parcel.readInt();
        this.clockSwVerMinor = parcel.readInt();
        this.clockCanVerMajor = parcel.readInt();
        this.clockCanVerMinor = parcel.readInt();
        this.clockHwVerMajor = parcel.readInt();
        this.clockHwVerMinor = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<ClockESys(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CLOCK_E_SYS.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("clockSwVerMajor=");
        stringBuffer.append("0x" + Integer.toHexString(this.clockSwVerMajor));
        stringBuffer.append(", ");
        stringBuffer.append("clockSwVerMinor=");
        stringBuffer.append("0x" + Integer.toHexString(this.clockSwVerMinor));
        stringBuffer.append(", ");
        stringBuffer.append("clockCanVerMajor=");
        stringBuffer.append("0x" + Integer.toHexString(this.clockCanVerMajor));
        stringBuffer.append(", ");
        stringBuffer.append("clockCanVerMinor=");
        stringBuffer.append("0x" + Integer.toHexString(this.clockCanVerMinor));
        stringBuffer.append(", ");
        stringBuffer.append("clockHwVerMajor=");
        stringBuffer.append("0x" + Integer.toHexString(this.clockHwVerMajor));
        stringBuffer.append(", ");
        stringBuffer.append("clockHwVerMinor=");
        stringBuffer.append("0x" + Integer.toHexString(this.clockHwVerMinor));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            ClockESys clockESys = (ClockESys) iVIMessage;
            if (clockESys.clockSwVerMajor >= 0) {
                this.clockSwVerMajor = clockESys.clockSwVerMajor;
            }
            if (clockESys.clockSwVerMinor >= 0) {
                this.clockSwVerMinor = clockESys.clockSwVerMinor;
            }
            if (clockESys.clockCanVerMajor >= 0) {
                this.clockCanVerMajor = clockESys.clockCanVerMajor;
            }
            if (clockESys.clockCanVerMinor >= 0) {
                this.clockCanVerMinor = clockESys.clockCanVerMinor;
            }
            if (clockESys.clockHwVerMajor >= 0) {
                this.clockHwVerMajor = clockESys.clockHwVerMajor;
            }
            if (clockESys.clockHwVerMinor >= 0) {
                this.clockHwVerMinor = clockESys.clockHwVerMinor;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.clockSwVerMajor);
        parcel.writeInt(this.clockSwVerMinor);
        parcel.writeInt(this.clockCanVerMajor);
        parcel.writeInt(this.clockCanVerMinor);
        parcel.writeInt(this.clockHwVerMajor);
        parcel.writeInt(this.clockHwVerMinor);
    }
}
