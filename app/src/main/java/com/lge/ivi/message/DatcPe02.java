package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DatcPe02 extends IVIMessage {
    public int datcDrTempDispC = -1;
    public int datcDrTempDispF = -1;
    public int datcPsTempDispC = -1;
    public int datcPsTempDispF = -1;
    public int datcRearDrTempDispC = -1;
    public int datcRearDrTempDispF = -1;
    public int datcRearPsTempDispC = -1;
    public int datcRearPsTempDispF = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.datcDrTempDispC & 255), (byte) (this.datcRearDrTempDispC & 255), (byte) (this.datcDrTempDispF & 255), (byte) (this.datcRearDrTempDispF & 255), (byte) (this.datcPsTempDispC & 255), (byte) (this.datcRearPsTempDispC & 255), (byte) (this.datcPsTempDispF & 255), (byte) (this.datcRearPsTempDispF & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DATC_PE_02.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.datcDrTempDispC = 0;
        this.datcRearDrTempDispC = 0;
        this.datcDrTempDispF = 0;
        this.datcRearDrTempDispF = 0;
        this.datcPsTempDispC = 0;
        this.datcRearPsTempDispC = 0;
        this.datcPsTempDispF = 0;
        this.datcRearPsTempDispF = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("DatcPe02", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.datcDrTempDispC = (bArr[0] >>> 0) & 255;
        this.datcRearDrTempDispC = (bArr[1] >>> 0) & 255;
        this.datcDrTempDispF = (bArr[2] >>> 0) & 255;
        this.datcRearDrTempDispF = (bArr[3] >>> 0) & 255;
        this.datcPsTempDispC = (bArr[4] >>> 0) & 255;
        this.datcRearPsTempDispC = (bArr[5] >>> 0) & 255;
        this.datcPsTempDispF = (bArr[6] >>> 0) & 255;
        this.datcRearPsTempDispF = (bArr[7] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.datcDrTempDispC = parcel.readInt();
        this.datcRearDrTempDispC = parcel.readInt();
        this.datcDrTempDispF = parcel.readInt();
        this.datcRearDrTempDispF = parcel.readInt();
        this.datcPsTempDispC = parcel.readInt();
        this.datcRearPsTempDispC = parcel.readInt();
        this.datcPsTempDispF = parcel.readInt();
        this.datcRearPsTempDispF = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DatcPe02(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DATC_PE_02.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("datcDrTempDispC=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcDrTempDispC));
        stringBuffer.append(", ");
        stringBuffer.append("datcRearDrTempDispC=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearDrTempDispC));
        stringBuffer.append(", ");
        stringBuffer.append("datcDrTempDispF=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcDrTempDispF));
        stringBuffer.append(", ");
        stringBuffer.append("datcRearDrTempDispF=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearDrTempDispF));
        stringBuffer.append(", ");
        stringBuffer.append("datcPsTempDispC=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcPsTempDispC));
        stringBuffer.append(", ");
        stringBuffer.append("datcRearPsTempDispC=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearPsTempDispC));
        stringBuffer.append(", ");
        stringBuffer.append("datcPsTempDispF=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcPsTempDispF));
        stringBuffer.append(", ");
        stringBuffer.append("datcRearPsTempDispF=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcRearPsTempDispF));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DatcPe02 datcPe02 = (DatcPe02) iVIMessage;
            if (datcPe02.datcDrTempDispC >= 0) {
                this.datcDrTempDispC = datcPe02.datcDrTempDispC;
            }
            if (datcPe02.datcRearDrTempDispC >= 0) {
                this.datcRearDrTempDispC = datcPe02.datcRearDrTempDispC;
            }
            if (datcPe02.datcDrTempDispF >= 0) {
                this.datcDrTempDispF = datcPe02.datcDrTempDispF;
            }
            if (datcPe02.datcRearDrTempDispF >= 0) {
                this.datcRearDrTempDispF = datcPe02.datcRearDrTempDispF;
            }
            if (datcPe02.datcPsTempDispC >= 0) {
                this.datcPsTempDispC = datcPe02.datcPsTempDispC;
            }
            if (datcPe02.datcRearPsTempDispC >= 0) {
                this.datcRearPsTempDispC = datcPe02.datcRearPsTempDispC;
            }
            if (datcPe02.datcPsTempDispF >= 0) {
                this.datcPsTempDispF = datcPe02.datcPsTempDispF;
            }
            if (datcPe02.datcRearPsTempDispF >= 0) {
                this.datcRearPsTempDispF = datcPe02.datcRearPsTempDispF;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.datcDrTempDispC);
        parcel.writeInt(this.datcRearDrTempDispC);
        parcel.writeInt(this.datcDrTempDispF);
        parcel.writeInt(this.datcRearDrTempDispF);
        parcel.writeInt(this.datcPsTempDispC);
        parcel.writeInt(this.datcRearPsTempDispC);
        parcel.writeInt(this.datcPsTempDispF);
        parcel.writeInt(this.datcRearPsTempDispF);
    }
}
