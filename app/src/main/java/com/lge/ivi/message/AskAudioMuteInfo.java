package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskAudioMuteInfo extends IVIMessage {
    public int ampMuteStatus = -1;
    public int dspMuteStatus = -1;
    public int keyMuteStatus = -1;
    public int micMuteStatus = -1;

    public byte[] compose() {
        byte[] bArr = new byte[15];
        bArr[0] = (byte) (this.dspMuteStatus & 255);
        bArr[1] = (byte) (this.ampMuteStatus & 255);
        bArr[2] = (byte) (this.keyMuteStatus & 255);
        bArr[3] = (byte) (this.micMuteStatus & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_AUDIO_MUTE_INFO.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.dspMuteStatus = 0;
        this.ampMuteStatus = 0;
        this.keyMuteStatus = 0;
        this.micMuteStatus = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 15) {
            Log.e("AskAudioMuteInfo", "Invalid data size. Expects 15, but " + bArr.length + " is given");
            return false;
        }
        this.dspMuteStatus = (bArr[0] >>> 0) & 255;
        this.ampMuteStatus = (bArr[1] >>> 0) & 255;
        this.keyMuteStatus = (bArr[2] >>> 0) & 255;
        this.micMuteStatus = (bArr[3] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.dspMuteStatus = parcel.readInt();
        this.ampMuteStatus = parcel.readInt();
        this.keyMuteStatus = parcel.readInt();
        this.micMuteStatus = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskAudioMuteInfo(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_AUDIO_MUTE_INFO.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("dspMuteStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.dspMuteStatus));
        stringBuffer.append(", ");
        stringBuffer.append("ampMuteStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.ampMuteStatus));
        stringBuffer.append(", ");
        stringBuffer.append("keyMuteStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.keyMuteStatus));
        stringBuffer.append(", ");
        stringBuffer.append("micMuteStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.micMuteStatus));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskAudioMuteInfo askAudioMuteInfo = (AskAudioMuteInfo) iVIMessage;
            if (askAudioMuteInfo.dspMuteStatus >= 0) {
                this.dspMuteStatus = askAudioMuteInfo.dspMuteStatus;
            }
            if (askAudioMuteInfo.ampMuteStatus >= 0) {
                this.ampMuteStatus = askAudioMuteInfo.ampMuteStatus;
            }
            if (askAudioMuteInfo.keyMuteStatus >= 0) {
                this.keyMuteStatus = askAudioMuteInfo.keyMuteStatus;
            }
            if (askAudioMuteInfo.micMuteStatus >= 0) {
                this.micMuteStatus = askAudioMuteInfo.micMuteStatus;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.dspMuteStatus);
        parcel.writeInt(this.ampMuteStatus);
        parcel.writeInt(this.keyMuteStatus);
        parcel.writeInt(this.micMuteStatus);
    }
}
