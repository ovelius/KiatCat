package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmcInfoUpdateEvent extends IVIMessage {
    public int block1 = -1;
    public int block2 = -1;
    public int block3 = -1;
    public int block4 = -1;

    public byte[] compose() {
        return new byte[]{(byte) ((this.block1 >>> 8) & 255), (byte) (((this.block1 >>> 0) & 255) << 0), (byte) ((this.block2 >>> 8) & 255), (byte) (((this.block2 >>> 0) & 255) << 0), (byte) ((this.block3 >>> 8) & 255), (byte) (((this.block3 >>> 0) & 255) << 0), (byte) ((this.block4 >>> 8) & 255), (byte) (((this.block4 >>> 0) & 255) << 0)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.TMC_INFO_UPDATE_EVENT.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.block1 = 0;
        this.block2 = 0;
        this.block3 = 0;
        this.block4 = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("TmcInfoUpdateEvent", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.block1 = (((bArr[0] >>> 0) & 255) << 8) | (((bArr[1] >>> 0) & 255) << 0);
        this.block2 = (((bArr[2] >>> 0) & 255) << 8) | (((bArr[3] >>> 0) & 255) << 0);
        this.block3 = (((bArr[4] >>> 0) & 255) << 8) | (((bArr[5] >>> 0) & 255) << 0);
        this.block4 = (((bArr[6] >>> 0) & 255) << 8) | (((bArr[7] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.block1 = parcel.readInt();
        this.block2 = parcel.readInt();
        this.block3 = parcel.readInt();
        this.block4 = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<TmcInfoUpdateEvent(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.TMC_INFO_UPDATE_EVENT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("block1=");
        stringBuffer.append("0x" + Integer.toHexString(this.block1));
        stringBuffer.append(", ");
        stringBuffer.append("block2=");
        stringBuffer.append("0x" + Integer.toHexString(this.block2));
        stringBuffer.append(", ");
        stringBuffer.append("block3=");
        stringBuffer.append("0x" + Integer.toHexString(this.block3));
        stringBuffer.append(", ");
        stringBuffer.append("block4=");
        stringBuffer.append("0x" + Integer.toHexString(this.block4));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            TmcInfoUpdateEvent tmcInfoUpdateEvent = (TmcInfoUpdateEvent) iVIMessage;
            if (tmcInfoUpdateEvent.block1 >= 0) {
                this.block1 = tmcInfoUpdateEvent.block1;
            }
            if (tmcInfoUpdateEvent.block2 >= 0) {
                this.block2 = tmcInfoUpdateEvent.block2;
            }
            if (tmcInfoUpdateEvent.block3 >= 0) {
                this.block3 = tmcInfoUpdateEvent.block3;
            }
            if (tmcInfoUpdateEvent.block4 >= 0) {
                this.block4 = tmcInfoUpdateEvent.block4;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.block1);
        parcel.writeInt(this.block2);
        parcel.writeInt(this.block3);
        parcel.writeInt(this.block4);
    }
}
