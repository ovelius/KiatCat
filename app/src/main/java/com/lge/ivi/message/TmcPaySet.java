package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmcPaySet extends IVIMessage {
    public int piCodeH = -1;
    public int piCodeL = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.piCodeH & 255), (byte) (this.piCodeL & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.TMC_PAY_SET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.piCodeH = 0;
        this.piCodeL = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("TmcPaySet", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.piCodeH = (bArr[0] >>> 0) & 255;
        this.piCodeL = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.piCodeH = parcel.readInt();
        this.piCodeL = parcel.readInt();
    }

    public TmcPaySet setPiCodeH(int i) {
        this.piCodeH = i;
        return this;
    }

    public TmcPaySet setPiCodeL(int i) {
        this.piCodeL = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<TmcPaySet(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.TMC_PAY_SET.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("piCodeH=");
        stringBuffer.append("0x" + Integer.toHexString(this.piCodeH));
        stringBuffer.append(", ");
        stringBuffer.append("piCodeL=");
        stringBuffer.append("0x" + Integer.toHexString(this.piCodeL));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            TmcPaySet tmcPaySet = (TmcPaySet) iVIMessage;
            if (tmcPaySet.piCodeH >= 0) {
                this.piCodeH = tmcPaySet.piCodeH;
            }
            if (tmcPaySet.piCodeL >= 0) {
                this.piCodeL = tmcPaySet.piCodeL;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.piCodeH);
        parcel.writeInt(this.piCodeL);
    }
}
