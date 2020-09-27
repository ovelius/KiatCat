package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskEngineeringModeInfo extends IVIMessage {
    public int amSrcScale = -1;
    public int auxSrcScale = -1;
    public int beepOffset = -1;
    public int btAudioSrcScale = -1;
    public int cdDeckSrcScale = -1;
    public int cdRippingSrcScale = -1;
    public int dabSrcScale = -1;
    public int dmbRadioSrcScale = -1;
    public int dmbTvSrcScale = -1;
    public int fmSrcScale = -1;
    public int ipodAnalogSrcScale = -1;
    public int ipodDigitalSrcScale = -1;
    public int naviSrcScale = -1;
    public int noiseTestSrcScale = -1;
    public int phoneBellSrcScale = -1;
    public int phoneSrcScale = -1;
    public int signTestSrcScale = -1;
    public int subFmSrcScale = -1;
    public int tmuCallSrcScale = -1;
    public int tmuTbtSrcScale = -1;
    public int usbSrcScale = -1;
    public int vrSrcScale = -1;
    public int welcomingSrcScale = -1;
    public int xmSrcScale = -1;

    public byte[] compose() {
        byte[] bArr = new byte[250];
        bArr[1] = (byte) (this.beepOffset & 255);
        bArr[3] = (byte) ((this.fmSrcScale >>> 8) & 255);
        bArr[4] = (byte) (((this.fmSrcScale >>> 0) & 255) << 0);
        bArr[5] = (byte) ((this.amSrcScale >>> 8) & 255);
        bArr[6] = (byte) (((this.amSrcScale >>> 0) & 255) << 0);
        bArr[7] = (byte) ((this.cdDeckSrcScale >>> 8) & 255);
        bArr[8] = (byte) (((this.cdDeckSrcScale >>> 0) & 255) << 0);
        bArr[9] = (byte) ((this.usbSrcScale >>> 8) & 255);
        bArr[10] = (byte) (((this.usbSrcScale >>> 0) & 255) << 0);
        bArr[11] = (byte) ((this.ipodAnalogSrcScale >>> 8) & 255);
        bArr[12] = (byte) (((this.ipodAnalogSrcScale >>> 0) & 255) << 0);
        bArr[13] = (byte) ((this.ipodDigitalSrcScale >>> 8) & 255);
        bArr[14] = (byte) (((this.ipodDigitalSrcScale >>> 0) & 255) << 0);
        bArr[15] = (byte) ((this.btAudioSrcScale >>> 8) & 255);
        bArr[16] = (byte) (((this.btAudioSrcScale >>> 0) & 255) << 0);
        bArr[17] = (byte) ((this.auxSrcScale >>> 8) & 255);
        bArr[18] = (byte) (((this.auxSrcScale >>> 0) & 255) << 0);
        bArr[19] = (byte) ((this.xmSrcScale >>> 8) & 255);
        bArr[20] = (byte) (((this.xmSrcScale >>> 0) & 255) << 0);
        bArr[21] = (byte) ((this.dmbTvSrcScale >>> 8) & 255);
        bArr[22] = (byte) (((this.dmbTvSrcScale >>> 0) & 255) << 0);
        bArr[23] = (byte) ((this.dmbRadioSrcScale >>> 8) & 255);
        bArr[24] = (byte) (((this.dmbRadioSrcScale >>> 0) & 255) << 0);
        bArr[25] = (byte) ((this.cdRippingSrcScale >>> 8) & 255);
        bArr[26] = (byte) (((this.cdRippingSrcScale >>> 0) & 255) << 0);
        bArr[27] = (byte) ((this.signTestSrcScale >>> 8) & 255);
        bArr[28] = (byte) (((this.signTestSrcScale >>> 0) & 255) << 0);
        bArr[29] = (byte) ((this.noiseTestSrcScale >>> 8) & 255);
        bArr[30] = (byte) (((this.noiseTestSrcScale >>> 0) & 255) << 0);
        bArr[31] = (byte) ((this.dabSrcScale >>> 8) & 255);
        bArr[32] = (byte) (((this.dabSrcScale >>> 0) & 255) << 0);
        bArr[33] = (byte) ((this.welcomingSrcScale >>> 8) & 255);
        bArr[34] = (byte) (((this.welcomingSrcScale >>> 0) & 255) << 0);
        bArr[35] = (byte) ((this.phoneBellSrcScale >>> 8) & 255);
        bArr[36] = (byte) (((this.phoneBellSrcScale >>> 0) & 255) << 0);
        bArr[37] = (byte) ((this.phoneSrcScale >>> 8) & 255);
        bArr[38] = (byte) (((this.phoneSrcScale >>> 0) & 255) << 0);
        bArr[39] = (byte) ((this.vrSrcScale >>> 8) & 255);
        bArr[40] = (byte) (((this.vrSrcScale >>> 0) & 255) << 0);
        bArr[41] = (byte) ((this.naviSrcScale >>> 8) & 255);
        bArr[42] = (byte) (((this.naviSrcScale >>> 0) & 255) << 0);
        bArr[43] = (byte) ((this.tmuCallSrcScale >>> 8) & 255);
        bArr[44] = (byte) (((this.tmuCallSrcScale >>> 0) & 255) << 0);
        bArr[45] = (byte) ((this.tmuTbtSrcScale >>> 8) & 255);
        bArr[46] = (byte) (((this.tmuTbtSrcScale >>> 0) & 255) << 0);
        bArr[47] = (byte) ((this.subFmSrcScale >>> 8) & 255);
        bArr[48] = (byte) (((this.subFmSrcScale >>> 0) & 255) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_ENGINEERING_MODE_INFO.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.beepOffset = 0;
        this.fmSrcScale = 0;
        this.amSrcScale = 0;
        this.cdDeckSrcScale = 0;
        this.usbSrcScale = 0;
        this.ipodAnalogSrcScale = 0;
        this.ipodDigitalSrcScale = 0;
        this.btAudioSrcScale = 0;
        this.auxSrcScale = 0;
        this.xmSrcScale = 0;
        this.dmbTvSrcScale = 0;
        this.dmbRadioSrcScale = 0;
        this.cdRippingSrcScale = 0;
        this.signTestSrcScale = 0;
        this.noiseTestSrcScale = 0;
        this.dabSrcScale = 0;
        this.welcomingSrcScale = 0;
        this.phoneBellSrcScale = 0;
        this.phoneSrcScale = 0;
        this.vrSrcScale = 0;
        this.naviSrcScale = 0;
        this.tmuCallSrcScale = 0;
        this.tmuTbtSrcScale = 0;
        this.subFmSrcScale = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 250) {
            Log.e("AskEngineeringModeInfo", "Invalid data size. Expects 250, but " + bArr.length + " is given");
            return false;
        }
        this.beepOffset = (bArr[1] >>> 0) & 255;
        this.fmSrcScale = (((bArr[3] >>> 0) & 255) << 8) | (((bArr[4] >>> 0) & 255) << 0);
        this.amSrcScale = (((bArr[5] >>> 0) & 255) << 8) | (((bArr[6] >>> 0) & 255) << 0);
        this.cdDeckSrcScale = (((bArr[7] >>> 0) & 255) << 8) | (((bArr[8] >>> 0) & 255) << 0);
        this.usbSrcScale = (((bArr[9] >>> 0) & 255) << 8) | (((bArr[10] >>> 0) & 255) << 0);
        this.ipodAnalogSrcScale = (((bArr[11] >>> 0) & 255) << 8) | (((bArr[12] >>> 0) & 255) << 0);
        this.ipodDigitalSrcScale = (((bArr[13] >>> 0) & 255) << 8) | (((bArr[14] >>> 0) & 255) << 0);
        this.btAudioSrcScale = (((bArr[15] >>> 0) & 255) << 8) | (((bArr[16] >>> 0) & 255) << 0);
        this.auxSrcScale = (((bArr[17] >>> 0) & 255) << 8) | (((bArr[18] >>> 0) & 255) << 0);
        this.xmSrcScale = (((bArr[19] >>> 0) & 255) << 8) | (((bArr[20] >>> 0) & 255) << 0);
        this.dmbTvSrcScale = (((bArr[21] >>> 0) & 255) << 8) | (((bArr[22] >>> 0) & 255) << 0);
        this.dmbRadioSrcScale = (((bArr[23] >>> 0) & 255) << 8) | (((bArr[24] >>> 0) & 255) << 0);
        this.cdRippingSrcScale = (((bArr[25] >>> 0) & 255) << 8) | (((bArr[26] >>> 0) & 255) << 0);
        this.signTestSrcScale = (((bArr[27] >>> 0) & 255) << 8) | (((bArr[28] >>> 0) & 255) << 0);
        this.noiseTestSrcScale = (((bArr[29] >>> 0) & 255) << 8) | (((bArr[30] >>> 0) & 255) << 0);
        this.dabSrcScale = (((bArr[31] >>> 0) & 255) << 8) | (((bArr[32] >>> 0) & 255) << 0);
        this.welcomingSrcScale = (((bArr[33] >>> 0) & 255) << 8) | (((bArr[34] >>> 0) & 255) << 0);
        this.phoneBellSrcScale = (((bArr[35] >>> 0) & 255) << 8) | (((bArr[36] >>> 0) & 255) << 0);
        this.phoneSrcScale = (((bArr[37] >>> 0) & 255) << 8) | (((bArr[38] >>> 0) & 255) << 0);
        this.vrSrcScale = (((bArr[39] >>> 0) & 255) << 8) | (((bArr[40] >>> 0) & 255) << 0);
        this.naviSrcScale = (((bArr[41] >>> 0) & 255) << 8) | (((bArr[42] >>> 0) & 255) << 0);
        this.tmuCallSrcScale = (((bArr[43] >>> 0) & 255) << 8) | (((bArr[44] >>> 0) & 255) << 0);
        this.tmuTbtSrcScale = (((bArr[45] >>> 0) & 255) << 8) | (((bArr[46] >>> 0) & 255) << 0);
        this.subFmSrcScale = (((bArr[47] >>> 0) & 255) << 8) | (((bArr[48] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.beepOffset = parcel.readInt();
        this.fmSrcScale = parcel.readInt();
        this.amSrcScale = parcel.readInt();
        this.cdDeckSrcScale = parcel.readInt();
        this.usbSrcScale = parcel.readInt();
        this.ipodAnalogSrcScale = parcel.readInt();
        this.ipodDigitalSrcScale = parcel.readInt();
        this.btAudioSrcScale = parcel.readInt();
        this.auxSrcScale = parcel.readInt();
        this.xmSrcScale = parcel.readInt();
        this.dmbTvSrcScale = parcel.readInt();
        this.dmbRadioSrcScale = parcel.readInt();
        this.cdRippingSrcScale = parcel.readInt();
        this.signTestSrcScale = parcel.readInt();
        this.noiseTestSrcScale = parcel.readInt();
        this.dabSrcScale = parcel.readInt();
        this.welcomingSrcScale = parcel.readInt();
        this.phoneBellSrcScale = parcel.readInt();
        this.phoneSrcScale = parcel.readInt();
        this.vrSrcScale = parcel.readInt();
        this.naviSrcScale = parcel.readInt();
        this.tmuCallSrcScale = parcel.readInt();
        this.tmuTbtSrcScale = parcel.readInt();
        this.subFmSrcScale = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskEngineeringModeInfo(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_ENGINEERING_MODE_INFO.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("beepOffset=");
        stringBuffer.append("0x" + Integer.toHexString(this.beepOffset));
        stringBuffer.append(", ");
        stringBuffer.append("fmSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.fmSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("amSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.amSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("cdDeckSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.cdDeckSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("usbSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.usbSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("ipodAnalogSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.ipodAnalogSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("ipodDigitalSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.ipodDigitalSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("btAudioSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.btAudioSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("auxSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.auxSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("xmSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.xmSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("dmbTvSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.dmbTvSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("dmbRadioSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.dmbRadioSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("cdRippingSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.cdRippingSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("signTestSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.signTestSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("noiseTestSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.noiseTestSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("dabSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.dabSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("welcomingSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.welcomingSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("phoneBellSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.phoneBellSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("phoneSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.phoneSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("vrSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.vrSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("naviSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.naviSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("tmuCallSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.tmuCallSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("tmuTbtSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.tmuTbtSrcScale));
        stringBuffer.append(", ");
        stringBuffer.append("subFmSrcScale=");
        stringBuffer.append("0x" + Integer.toHexString(this.subFmSrcScale));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskEngineeringModeInfo askEngineeringModeInfo = (AskEngineeringModeInfo) iVIMessage;
            if (askEngineeringModeInfo.beepOffset >= 0) {
                this.beepOffset = askEngineeringModeInfo.beepOffset;
            }
            if (askEngineeringModeInfo.fmSrcScale >= 0) {
                this.fmSrcScale = askEngineeringModeInfo.fmSrcScale;
            }
            if (askEngineeringModeInfo.amSrcScale >= 0) {
                this.amSrcScale = askEngineeringModeInfo.amSrcScale;
            }
            if (askEngineeringModeInfo.cdDeckSrcScale >= 0) {
                this.cdDeckSrcScale = askEngineeringModeInfo.cdDeckSrcScale;
            }
            if (askEngineeringModeInfo.usbSrcScale >= 0) {
                this.usbSrcScale = askEngineeringModeInfo.usbSrcScale;
            }
            if (askEngineeringModeInfo.ipodAnalogSrcScale >= 0) {
                this.ipodAnalogSrcScale = askEngineeringModeInfo.ipodAnalogSrcScale;
            }
            if (askEngineeringModeInfo.ipodDigitalSrcScale >= 0) {
                this.ipodDigitalSrcScale = askEngineeringModeInfo.ipodDigitalSrcScale;
            }
            if (askEngineeringModeInfo.btAudioSrcScale >= 0) {
                this.btAudioSrcScale = askEngineeringModeInfo.btAudioSrcScale;
            }
            if (askEngineeringModeInfo.auxSrcScale >= 0) {
                this.auxSrcScale = askEngineeringModeInfo.auxSrcScale;
            }
            if (askEngineeringModeInfo.xmSrcScale >= 0) {
                this.xmSrcScale = askEngineeringModeInfo.xmSrcScale;
            }
            if (askEngineeringModeInfo.dmbTvSrcScale >= 0) {
                this.dmbTvSrcScale = askEngineeringModeInfo.dmbTvSrcScale;
            }
            if (askEngineeringModeInfo.dmbRadioSrcScale >= 0) {
                this.dmbRadioSrcScale = askEngineeringModeInfo.dmbRadioSrcScale;
            }
            if (askEngineeringModeInfo.cdRippingSrcScale >= 0) {
                this.cdRippingSrcScale = askEngineeringModeInfo.cdRippingSrcScale;
            }
            if (askEngineeringModeInfo.signTestSrcScale >= 0) {
                this.signTestSrcScale = askEngineeringModeInfo.signTestSrcScale;
            }
            if (askEngineeringModeInfo.noiseTestSrcScale >= 0) {
                this.noiseTestSrcScale = askEngineeringModeInfo.noiseTestSrcScale;
            }
            if (askEngineeringModeInfo.dabSrcScale >= 0) {
                this.dabSrcScale = askEngineeringModeInfo.dabSrcScale;
            }
            if (askEngineeringModeInfo.welcomingSrcScale >= 0) {
                this.welcomingSrcScale = askEngineeringModeInfo.welcomingSrcScale;
            }
            if (askEngineeringModeInfo.phoneBellSrcScale >= 0) {
                this.phoneBellSrcScale = askEngineeringModeInfo.phoneBellSrcScale;
            }
            if (askEngineeringModeInfo.phoneSrcScale >= 0) {
                this.phoneSrcScale = askEngineeringModeInfo.phoneSrcScale;
            }
            if (askEngineeringModeInfo.vrSrcScale >= 0) {
                this.vrSrcScale = askEngineeringModeInfo.vrSrcScale;
            }
            if (askEngineeringModeInfo.naviSrcScale >= 0) {
                this.naviSrcScale = askEngineeringModeInfo.naviSrcScale;
            }
            if (askEngineeringModeInfo.tmuCallSrcScale >= 0) {
                this.tmuCallSrcScale = askEngineeringModeInfo.tmuCallSrcScale;
            }
            if (askEngineeringModeInfo.tmuTbtSrcScale >= 0) {
                this.tmuTbtSrcScale = askEngineeringModeInfo.tmuTbtSrcScale;
            }
            if (askEngineeringModeInfo.subFmSrcScale >= 0) {
                this.subFmSrcScale = askEngineeringModeInfo.subFmSrcScale;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.beepOffset);
        parcel.writeInt(this.fmSrcScale);
        parcel.writeInt(this.amSrcScale);
        parcel.writeInt(this.cdDeckSrcScale);
        parcel.writeInt(this.usbSrcScale);
        parcel.writeInt(this.ipodAnalogSrcScale);
        parcel.writeInt(this.ipodDigitalSrcScale);
        parcel.writeInt(this.btAudioSrcScale);
        parcel.writeInt(this.auxSrcScale);
        parcel.writeInt(this.xmSrcScale);
        parcel.writeInt(this.dmbTvSrcScale);
        parcel.writeInt(this.dmbRadioSrcScale);
        parcel.writeInt(this.cdRippingSrcScale);
        parcel.writeInt(this.signTestSrcScale);
        parcel.writeInt(this.noiseTestSrcScale);
        parcel.writeInt(this.dabSrcScale);
        parcel.writeInt(this.welcomingSrcScale);
        parcel.writeInt(this.phoneBellSrcScale);
        parcel.writeInt(this.phoneSrcScale);
        parcel.writeInt(this.vrSrcScale);
        parcel.writeInt(this.naviSrcScale);
        parcel.writeInt(this.tmuCallSrcScale);
        parcel.writeInt(this.tmuTbtSrcScale);
        parcel.writeInt(this.subFmSrcScale);
    }
}
