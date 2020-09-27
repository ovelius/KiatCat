package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CanCluP04 extends IVIMessage {
    public int bmsChgExpTFast = -1;
    public int bmsChgExpTSlow = -1;
    public int fatcAcnComCstW = -1;
    public int fatcPtcPwrConW = -1;
    public int ldcPwrMonW = -1;

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.fatcAcnComCstW >>> 2) & 255);
        bArr[1] = (byte) (((this.fatcAcnComCstW >>> 0) & 3) << 6);
        bArr[1] = (byte) (bArr[1] | ((byte) ((this.ldcPwrMonW >>> 3) & 31)));
        bArr[2] = (byte) (((this.ldcPwrMonW >>> 0) & 7) << 5);
        bArr[2] = (byte) (bArr[2] | ((byte) ((this.fatcPtcPwrConW >>> 8) & 3)));
        bArr[3] = (byte) (((this.fatcPtcPwrConW >>> 0) & 255) << 0);
        bArr[4] = (byte) ((this.bmsChgExpTFast >>> 8) & 255);
        bArr[5] = (byte) (((this.bmsChgExpTFast >>> 0) & 255) << 0);
        bArr[6] = (byte) ((this.bmsChgExpTSlow >>> 8) & 255);
        bArr[7] = (byte) (((this.bmsChgExpTSlow >>> 0) & 255) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CAN_CLU_P_04.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.fatcAcnComCstW = 0;
        this.ldcPwrMonW = 0;
        this.fatcPtcPwrConW = 0;
        this.bmsChgExpTFast = 0;
        this.bmsChgExpTSlow = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("CanCluP04", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.fatcAcnComCstW = (((bArr[0] >>> 0) & 255) << 2) | (((bArr[1] >>> 6) & 3) << 0);
        this.ldcPwrMonW = (((bArr[1] >>> 0) & 31) << 3) | (((bArr[2] >>> 5) & 7) << 0);
        this.fatcPtcPwrConW = (((bArr[2] >>> 0) & 3) << 8) | (((bArr[3] >>> 0) & 255) << 0);
        this.bmsChgExpTFast = (((bArr[4] >>> 0) & 255) << 8) | (((bArr[5] >>> 0) & 255) << 0);
        this.bmsChgExpTSlow = (((bArr[6] >>> 0) & 255) << 8) | (((bArr[7] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.fatcAcnComCstW = parcel.readInt();
        this.ldcPwrMonW = parcel.readInt();
        this.fatcPtcPwrConW = parcel.readInt();
        this.bmsChgExpTFast = parcel.readInt();
        this.bmsChgExpTSlow = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CanCluP04(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CAN_CLU_P_04.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("fatcAcnComCstW=");
        stringBuffer.append("0x" + Integer.toHexString(this.fatcAcnComCstW));
        stringBuffer.append(", ");
        stringBuffer.append("ldcPwrMonW=");
        stringBuffer.append("0x" + Integer.toHexString(this.ldcPwrMonW));
        stringBuffer.append(", ");
        stringBuffer.append("fatcPtcPwrConW=");
        stringBuffer.append("0x" + Integer.toHexString(this.fatcPtcPwrConW));
        stringBuffer.append(", ");
        stringBuffer.append("bmsChgExpTFast=");
        stringBuffer.append("0x" + Integer.toHexString(this.bmsChgExpTFast));
        stringBuffer.append(", ");
        stringBuffer.append("bmsChgExpTSlow=");
        stringBuffer.append("0x" + Integer.toHexString(this.bmsChgExpTSlow));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CanCluP04 canCluP04 = (CanCluP04) iVIMessage;
            if (canCluP04.fatcAcnComCstW >= 0) {
                this.fatcAcnComCstW = canCluP04.fatcAcnComCstW;
            }
            if (canCluP04.ldcPwrMonW >= 0) {
                this.ldcPwrMonW = canCluP04.ldcPwrMonW;
            }
            if (canCluP04.fatcPtcPwrConW >= 0) {
                this.fatcPtcPwrConW = canCluP04.fatcPtcPwrConW;
            }
            if (canCluP04.bmsChgExpTFast >= 0) {
                this.bmsChgExpTFast = canCluP04.bmsChgExpTFast;
            }
            if (canCluP04.bmsChgExpTSlow >= 0) {
                this.bmsChgExpTSlow = canCluP04.bmsChgExpTSlow;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.fatcAcnComCstW);
        parcel.writeInt(this.ldcPwrMonW);
        parcel.writeInt(this.fatcPtcPwrConW);
        parcel.writeInt(this.bmsChgExpTFast);
        parcel.writeInt(this.bmsChgExpTSlow);
    }
}
