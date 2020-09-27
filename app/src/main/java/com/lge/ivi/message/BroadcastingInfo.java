package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class BroadcastingInfo extends IVIMessage {
    public int amBand = -1;
    public int amBandFreq = -1;
    public int amPresetNo = -1;
    public int fmBand1 = -1;
    public int fmBand1AfIndex = -1;
    public int fmBand1Freq = -1;
    public int fmBand1Picode = -1;
    public int fmBand1PresetIndex = -1;
    public byte[] fmBand1Psname;
    public int fmBand1Pty = -1;
    public int fmBand1Status = -1;
    public int fmBand2 = -1;
    public int fmBand2AfIndex = -1;
    public int fmBand2Freq = -1;
    public int fmBand2Picode = -1;
    public int fmBand2PresetIndex = -1;
    public byte[] fmBand2Psname;
    public int fmBand2Pty = -1;
    public int fmBand2Status = -1;

    public byte[] compose() {
        byte[] bArr = new byte[43];
        bArr[0] = (byte) (this.fmBand1 & 255);
        bArr[1] = (byte) (this.fmBand1PresetIndex & 255);
        bArr[2] = (byte) ((this.fmBand1Freq >>> 8) & 255);
        bArr[3] = (byte) (((this.fmBand1Freq >>> 0) & 255) << 0);
        bArr[4] = (byte) (this.fmBand1AfIndex & 255);
        bArr[5] = (byte) ((this.fmBand1Picode >>> 8) & 255);
        bArr[6] = (byte) (((this.fmBand1Picode >>> 0) & 255) << 0);
        if (this.fmBand1Psname != null) {
            System.arraycopy(this.fmBand1Psname, 0, bArr, 7, 8);
        }
        bArr[15] = (byte) (this.fmBand1Status & 255);
        bArr[16] = (byte) (this.fmBand1Pty & 255);
        bArr[17] = (byte) (this.fmBand2 & 255);
        bArr[18] = (byte) (this.fmBand2PresetIndex & 255);
        bArr[19] = (byte) ((this.fmBand2Freq >>> 8) & 255);
        bArr[20] = (byte) (((this.fmBand2Freq >>> 0) & 255) << 0);
        bArr[21] = (byte) (this.fmBand2AfIndex & 255);
        bArr[22] = (byte) ((this.fmBand2Picode >>> 8) & 255);
        bArr[23] = (byte) (((this.fmBand2Picode >>> 0) & 255) << 0);
        if (this.fmBand2Psname != null) {
            System.arraycopy(this.fmBand2Psname, 0, bArr, 24, 8);
        }
        bArr[32] = (byte) (this.fmBand2Status & 255);
        bArr[33] = (byte) (this.fmBand2Pty & 255);
        bArr[34] = (byte) (this.amBand & 255);
        bArr[35] = (byte) (this.amPresetNo & 255);
        bArr[36] = (byte) ((this.amBandFreq >>> 8) & 255);
        bArr[37] = (byte) (((this.amBandFreq >>> 0) & 255) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.BROADCASTING_INFO.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.fmBand1 = 0;
        this.fmBand1PresetIndex = 0;
        this.fmBand1Freq = 0;
        this.fmBand1AfIndex = 0;
        this.fmBand1Picode = 0;
        this.fmBand1Psname = null;
        this.fmBand1Status = 0;
        this.fmBand1Pty = 0;
        this.fmBand2 = 0;
        this.fmBand2PresetIndex = 0;
        this.fmBand2Freq = 0;
        this.fmBand2AfIndex = 0;
        this.fmBand2Picode = 0;
        this.fmBand2Psname = null;
        this.fmBand2Status = 0;
        this.fmBand2Pty = 0;
        this.amBand = 0;
        this.amPresetNo = 0;
        this.amBandFreq = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 43) {
            Log.e("BroadcastingInfo", "Invalid data size. Expects 43, but " + bArr.length + " is given");
            return false;
        }
        this.fmBand1 = (bArr[0] >>> 0) & 255;
        this.fmBand1PresetIndex = (bArr[1] >>> 0) & 255;
        this.fmBand1Freq = (((bArr[2] >>> 0) & 255) << 8) | (((bArr[3] >>> 0) & 255) << 0);
        this.fmBand1AfIndex = (bArr[4] >>> 0) & 255;
        this.fmBand1Picode = (((bArr[5] >>> 0) & 255) << 8) | (((bArr[6] >>> 0) & 255) << 0);
        this.fmBand1Psname = new byte[8];
        System.arraycopy(bArr, 7, this.fmBand1Psname, 0, 8);
        this.fmBand1Status = (bArr[15] >>> 0) & 255;
        this.fmBand1Pty = (bArr[16] >>> 0) & 255;
        this.fmBand2 = (bArr[17] >>> 0) & 255;
        this.fmBand2PresetIndex = (bArr[18] >>> 0) & 255;
        this.fmBand2Freq = (((bArr[19] >>> 0) & 255) << 8) | (((bArr[20] >>> 0) & 255) << 0);
        this.fmBand2AfIndex = (bArr[21] >>> 0) & 255;
        this.fmBand2Picode = (((bArr[22] >>> 0) & 255) << 8) | (((bArr[23] >>> 0) & 255) << 0);
        this.fmBand2Psname = new byte[8];
        System.arraycopy(bArr, 24, this.fmBand2Psname, 0, 8);
        this.fmBand2Status = (bArr[32] >>> 0) & 255;
        this.fmBand2Pty = (bArr[33] >>> 0) & 255;
        this.amBand = (bArr[34] >>> 0) & 255;
        this.amPresetNo = (bArr[35] >>> 0) & 255;
        this.amBandFreq = (((bArr[36] >>> 0) & 255) << 8) | (((bArr[37] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.fmBand1 = parcel.readInt();
        this.fmBand1PresetIndex = parcel.readInt();
        this.fmBand1Freq = parcel.readInt();
        this.fmBand1AfIndex = parcel.readInt();
        this.fmBand1Picode = parcel.readInt();
        this.fmBand1Psname = parcel.createByteArray();
        this.fmBand1Status = parcel.readInt();
        this.fmBand1Pty = parcel.readInt();
        this.fmBand2 = parcel.readInt();
        this.fmBand2PresetIndex = parcel.readInt();
        this.fmBand2Freq = parcel.readInt();
        this.fmBand2AfIndex = parcel.readInt();
        this.fmBand2Picode = parcel.readInt();
        this.fmBand2Psname = parcel.createByteArray();
        this.fmBand2Status = parcel.readInt();
        this.fmBand2Pty = parcel.readInt();
        this.amBand = parcel.readInt();
        this.amPresetNo = parcel.readInt();
        this.amBandFreq = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<BroadcastingInfo(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.BROADCASTING_INFO.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("fmBand1=");
        stringBuffer.append("0x" + Integer.toHexString(this.fmBand1));
        stringBuffer.append(", ");
        stringBuffer.append("fmBand1PresetIndex=");
        stringBuffer.append("0x" + Integer.toHexString(this.fmBand1PresetIndex));
        stringBuffer.append(", ");
        stringBuffer.append("fmBand1Freq=");
        stringBuffer.append("0x" + Integer.toHexString(this.fmBand1Freq));
        stringBuffer.append(", ");
        stringBuffer.append("fmBand1AfIndex=");
        stringBuffer.append("0x" + Integer.toHexString(this.fmBand1AfIndex));
        stringBuffer.append(", ");
        stringBuffer.append("fmBand1Picode=");
        stringBuffer.append("0x" + Integer.toHexString(this.fmBand1Picode));
        stringBuffer.append(", ");
        stringBuffer.append("fmBand1Status=");
        stringBuffer.append("0x" + Integer.toHexString(this.fmBand1Status));
        stringBuffer.append(", ");
        stringBuffer.append("fmBand1Pty=");
        stringBuffer.append("0x" + Integer.toHexString(this.fmBand1Pty));
        stringBuffer.append(", ");
        stringBuffer.append("fmBand2=");
        stringBuffer.append("0x" + Integer.toHexString(this.fmBand2));
        stringBuffer.append(", ");
        stringBuffer.append("fmBand2PresetIndex=");
        stringBuffer.append("0x" + Integer.toHexString(this.fmBand2PresetIndex));
        stringBuffer.append(", ");
        stringBuffer.append("fmBand2Freq=");
        stringBuffer.append("0x" + Integer.toHexString(this.fmBand2Freq));
        stringBuffer.append(", ");
        stringBuffer.append("fmBand2AfIndex=");
        stringBuffer.append("0x" + Integer.toHexString(this.fmBand2AfIndex));
        stringBuffer.append(", ");
        stringBuffer.append("fmBand2Picode=");
        stringBuffer.append("0x" + Integer.toHexString(this.fmBand2Picode));
        stringBuffer.append(", ");
        stringBuffer.append("fmBand2Status=");
        stringBuffer.append("0x" + Integer.toHexString(this.fmBand2Status));
        stringBuffer.append(", ");
        stringBuffer.append("fmBand2Pty=");
        stringBuffer.append("0x" + Integer.toHexString(this.fmBand2Pty));
        stringBuffer.append(", ");
        stringBuffer.append("amBand=");
        stringBuffer.append("0x" + Integer.toHexString(this.amBand));
        stringBuffer.append(", ");
        stringBuffer.append("amPresetNo=");
        stringBuffer.append("0x" + Integer.toHexString(this.amPresetNo));
        stringBuffer.append(", ");
        stringBuffer.append("amBandFreq=");
        stringBuffer.append("0x" + Integer.toHexString(this.amBandFreq));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            BroadcastingInfo broadcastingInfo = (BroadcastingInfo) iVIMessage;
            if (broadcastingInfo.fmBand1 >= 0) {
                this.fmBand1 = broadcastingInfo.fmBand1;
            }
            if (broadcastingInfo.fmBand1PresetIndex >= 0) {
                this.fmBand1PresetIndex = broadcastingInfo.fmBand1PresetIndex;
            }
            if (broadcastingInfo.fmBand1Freq >= 0) {
                this.fmBand1Freq = broadcastingInfo.fmBand1Freq;
            }
            if (broadcastingInfo.fmBand1AfIndex >= 0) {
                this.fmBand1AfIndex = broadcastingInfo.fmBand1AfIndex;
            }
            if (broadcastingInfo.fmBand1Picode >= 0) {
                this.fmBand1Picode = broadcastingInfo.fmBand1Picode;
            }
            if (broadcastingInfo.fmBand1Psname != null) {
                if (broadcastingInfo.fmBand1Psname.length != 8) {
                    throw new IllegalArgumentException("Given message has invalid arg fmBand1Psname. Expected size is 8, but " + broadcastingInfo.fmBand1Psname.length + " is given");
                }
                this.fmBand1Psname = (byte[]) broadcastingInfo.fmBand1Psname.clone();
            }
            if (broadcastingInfo.fmBand1Status >= 0) {
                this.fmBand1Status = broadcastingInfo.fmBand1Status;
            }
            if (broadcastingInfo.fmBand1Pty >= 0) {
                this.fmBand1Pty = broadcastingInfo.fmBand1Pty;
            }
            if (broadcastingInfo.fmBand2 >= 0) {
                this.fmBand2 = broadcastingInfo.fmBand2;
            }
            if (broadcastingInfo.fmBand2PresetIndex >= 0) {
                this.fmBand2PresetIndex = broadcastingInfo.fmBand2PresetIndex;
            }
            if (broadcastingInfo.fmBand2Freq >= 0) {
                this.fmBand2Freq = broadcastingInfo.fmBand2Freq;
            }
            if (broadcastingInfo.fmBand2AfIndex >= 0) {
                this.fmBand2AfIndex = broadcastingInfo.fmBand2AfIndex;
            }
            if (broadcastingInfo.fmBand2Picode >= 0) {
                this.fmBand2Picode = broadcastingInfo.fmBand2Picode;
            }
            if (broadcastingInfo.fmBand2Psname != null) {
                if (broadcastingInfo.fmBand2Psname.length != 8) {
                    throw new IllegalArgumentException("Given message has invalid arg fmBand2Psname. Expected size is 8, but " + broadcastingInfo.fmBand2Psname.length + " is given");
                }
                this.fmBand2Psname = (byte[]) broadcastingInfo.fmBand2Psname.clone();
            }
            if (broadcastingInfo.fmBand2Status >= 0) {
                this.fmBand2Status = broadcastingInfo.fmBand2Status;
            }
            if (broadcastingInfo.fmBand2Pty >= 0) {
                this.fmBand2Pty = broadcastingInfo.fmBand2Pty;
            }
            if (broadcastingInfo.amBand >= 0) {
                this.amBand = broadcastingInfo.amBand;
            }
            if (broadcastingInfo.amPresetNo >= 0) {
                this.amPresetNo = broadcastingInfo.amPresetNo;
            }
            if (broadcastingInfo.amBandFreq >= 0) {
                this.amBandFreq = broadcastingInfo.amBandFreq;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.fmBand1);
        parcel.writeInt(this.fmBand1PresetIndex);
        parcel.writeInt(this.fmBand1Freq);
        parcel.writeInt(this.fmBand1AfIndex);
        parcel.writeInt(this.fmBand1Picode);
        parcel.writeByteArray(this.fmBand1Psname);
        parcel.writeInt(this.fmBand1Status);
        parcel.writeInt(this.fmBand1Pty);
        parcel.writeInt(this.fmBand2);
        parcel.writeInt(this.fmBand2PresetIndex);
        parcel.writeInt(this.fmBand2Freq);
        parcel.writeInt(this.fmBand2AfIndex);
        parcel.writeInt(this.fmBand2Picode);
        parcel.writeByteArray(this.fmBand2Psname);
        parcel.writeInt(this.fmBand2Status);
        parcel.writeInt(this.fmBand2Pty);
        parcel.writeInt(this.amBand);
        parcel.writeInt(this.amPresetNo);
        parcel.writeInt(this.amBandFreq);
    }
}
