package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class TmcInfoDecodeCompleteEvent extends IVIMessage {
    public int freq = -1;
    public int piCode = -1;
    public byte[] tmcDecodedData;

    public byte[] compose() {
        byte[] bArr = new byte[11];
        bArr[0] = (byte) ((this.piCode >>> 8) & 255);
        bArr[1] = (byte) (((this.piCode >>> 0) & 255) << 0);
        bArr[2] = (byte) ((this.freq >>> 8) & 255);
        bArr[3] = (byte) (((this.freq >>> 0) & 255) << 0);
        if (this.tmcDecodedData != null) {
            System.arraycopy(this.tmcDecodedData, 0, bArr, 4, 7);
        }
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.TMC_INFO_DECODE_COMPLETE_EVENT.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.piCode = 0;
        this.freq = 0;
        this.tmcDecodedData = null;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 11) {
            Log.e("TmcInfoDecodeCompleteEvent", "Invalid data size. Expects 11, but " + bArr.length + " is given");
            return false;
        }
        this.piCode = (((bArr[0] >>> 0) & 255) << 8) | (((bArr[1] >>> 0) & 255) << 0);
        this.freq = (((bArr[2] >>> 0) & 255) << 8) | (((bArr[3] >>> 0) & 255) << 0);
        this.tmcDecodedData = new byte[7];
        System.arraycopy(bArr, 4, this.tmcDecodedData, 0, 7);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.piCode = parcel.readInt();
        this.freq = parcel.readInt();
        this.tmcDecodedData = parcel.createByteArray();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<TmcInfoDecodeCompleteEvent(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.TMC_INFO_DECODE_COMPLETE_EVENT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("piCode=");
        stringBuffer.append("0x" + Integer.toHexString(this.piCode));
        stringBuffer.append(", ");
        stringBuffer.append("freq=");
        stringBuffer.append("0x" + Integer.toHexString(this.freq));
        stringBuffer.append(", ");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            TmcInfoDecodeCompleteEvent tmcInfoDecodeCompleteEvent = (TmcInfoDecodeCompleteEvent) iVIMessage;
            if (tmcInfoDecodeCompleteEvent.piCode >= 0) {
                this.piCode = tmcInfoDecodeCompleteEvent.piCode;
            }
            if (tmcInfoDecodeCompleteEvent.freq >= 0) {
                this.freq = tmcInfoDecodeCompleteEvent.freq;
            }
            if (tmcInfoDecodeCompleteEvent.tmcDecodedData != null) {
                if (tmcInfoDecodeCompleteEvent.tmcDecodedData.length != 7) {
                    throw new IllegalArgumentException("Given message has invalid arg tmcDecodedData. Expected size is 7, but " + tmcInfoDecodeCompleteEvent.tmcDecodedData.length + " is given");
                }
                this.tmcDecodedData = (byte[]) tmcInfoDecodeCompleteEvent.tmcDecodedData.clone();
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.piCode);
        parcel.writeInt(this.freq);
        parcel.writeByteArray(this.tmcDecodedData);
    }
}
