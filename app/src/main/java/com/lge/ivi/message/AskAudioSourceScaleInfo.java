package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskAudioSourceScaleInfo extends IVIMessage {

    /* renamed from: am */
    public int f491am = -1;
    public int aux = -1;
    public int btAudio = -1;
    public int carplayAlert = -1;
    public int carplayMedia = -1;
    public int carplayNavi = -1;
    public int carplayPhone = -1;
    public int carplayPhoneBell = -1;
    public int carplaySiri = -1;
    public int cdDeck = -1;
    public int cdRipping = -1;
    public int dab = -1;
    public int dmbRadio = -1;
    public int dmbTv = -1;

    /* renamed from: fm */
    public int f492fm = -1;
    public int gpmGuidance = -1;
    public int gpmMedia = -1;
    public int gpmVr = -1;
    public int iboxCall = -1;
    public int ipodAnalog = -1;
    public int ipodDigital = -1;
    public int navi = -1;
    public int noiseTest = -1;
    public int phone = -1;
    public int phoneBell = -1;
    public int phoneBellInband = -1;
    public int signTest = -1;
    public int subFm = -1;
    public int tmuCall = -1;
    public int tmuTbt = -1;
    public int usb = -1;

    /* renamed from: vr */
    public int f493vr = -1;
    public int welcoming = -1;

    /* renamed from: xm */
    public int f494xm = -1;

    public byte[] compose() {
        byte[] bArr = new byte[90];
        bArr[0] = (byte) ((this.f492fm >>> 8) & 255);
        bArr[1] = (byte) (((this.f492fm >>> 0) & 255) << 0);
        bArr[2] = (byte) ((this.f491am >>> 8) & 255);
        bArr[3] = (byte) (((this.f491am >>> 0) & 255) << 0);
        bArr[4] = (byte) ((this.cdDeck >>> 8) & 255);
        bArr[5] = (byte) (((this.cdDeck >>> 0) & 255) << 0);
        bArr[6] = (byte) ((this.usb >>> 8) & 255);
        bArr[7] = (byte) (((this.usb >>> 0) & 255) << 0);
        bArr[8] = (byte) ((this.ipodAnalog >>> 8) & 255);
        bArr[9] = (byte) (((this.ipodAnalog >>> 0) & 255) << 0);
        bArr[10] = (byte) ((this.ipodDigital >>> 8) & 255);
        bArr[11] = (byte) (((this.ipodDigital >>> 0) & 255) << 0);
        bArr[12] = (byte) ((this.carplayMedia >>> 8) & 255);
        bArr[13] = (byte) (((this.carplayMedia >>> 0) & 255) << 0);
        bArr[14] = (byte) ((this.carplaySiri >>> 8) & 255);
        bArr[15] = (byte) (((this.carplaySiri >>> 0) & 255) << 0);
        bArr[16] = (byte) ((this.carplayNavi >>> 8) & 255);
        bArr[17] = (byte) (((this.carplayNavi >>> 0) & 255) << 0);
        bArr[18] = (byte) ((this.carplayPhone >>> 8) & 255);
        bArr[19] = (byte) (((this.carplayPhone >>> 0) & 255) << 0);
        bArr[20] = (byte) ((this.carplayPhoneBell >>> 8) & 255);
        bArr[21] = (byte) (((this.carplayPhoneBell >>> 0) & 255) << 0);
        bArr[22] = (byte) ((this.carplayAlert >>> 8) & 255);
        bArr[23] = (byte) (((this.carplayAlert >>> 0) & 255) << 0);
        bArr[24] = (byte) ((this.btAudio >>> 8) & 255);
        bArr[25] = (byte) (((this.btAudio >>> 0) & 255) << 0);
        bArr[26] = (byte) ((this.aux >>> 8) & 255);
        bArr[27] = (byte) (((this.aux >>> 0) & 255) << 0);
        bArr[28] = (byte) ((this.f494xm >>> 8) & 255);
        bArr[29] = (byte) (((this.f494xm >>> 0) & 255) << 0);
        bArr[30] = (byte) ((this.dmbTv >>> 8) & 255);
        bArr[31] = (byte) (((this.dmbTv >>> 0) & 255) << 0);
        bArr[32] = (byte) ((this.dmbRadio >>> 8) & 255);
        bArr[33] = (byte) (((this.dmbRadio >>> 0) & 255) << 0);
        bArr[34] = (byte) ((this.cdRipping >>> 8) & 255);
        bArr[35] = (byte) (((this.cdRipping >>> 0) & 255) << 0);
        bArr[36] = (byte) ((this.signTest >>> 8) & 255);
        bArr[37] = (byte) (((this.signTest >>> 0) & 255) << 0);
        bArr[38] = (byte) ((this.noiseTest >>> 8) & 255);
        bArr[39] = (byte) (((this.noiseTest >>> 0) & 255) << 0);
        bArr[40] = (byte) ((this.dab >>> 8) & 255);
        bArr[41] = (byte) (((this.dab >>> 0) & 255) << 0);
        bArr[42] = (byte) ((this.welcoming >>> 8) & 255);
        bArr[43] = (byte) (((this.welcoming >>> 0) & 255) << 0);
        bArr[44] = (byte) ((this.phoneBell >>> 8) & 255);
        bArr[45] = (byte) (((this.phoneBell >>> 0) & 255) << 0);
        bArr[46] = (byte) ((this.phone >>> 8) & 255);
        bArr[47] = (byte) (((this.phone >>> 0) & 255) << 0);
        bArr[48] = (byte) ((this.f493vr >>> 8) & 255);
        bArr[49] = (byte) (((this.f493vr >>> 0) & 255) << 0);
        bArr[50] = (byte) ((this.navi >>> 8) & 255);
        bArr[51] = (byte) (((this.navi >>> 0) & 255) << 0);
        bArr[52] = (byte) ((this.tmuCall >>> 8) & 255);
        bArr[53] = (byte) (((this.tmuCall >>> 0) & 255) << 0);
        bArr[54] = (byte) ((this.tmuTbt >>> 8) & 255);
        bArr[55] = (byte) (((this.tmuTbt >>> 0) & 255) << 0);
        bArr[56] = (byte) ((this.subFm >>> 8) & 255);
        bArr[57] = (byte) (((this.subFm >>> 0) & 255) << 0);
        bArr[58] = (byte) ((this.gpmMedia >>> 8) & 255);
        bArr[59] = (byte) (((this.gpmMedia >>> 0) & 255) << 0);
        bArr[60] = (byte) ((this.gpmGuidance >>> 8) & 255);
        bArr[61] = (byte) (((this.gpmGuidance >>> 0) & 255) << 0);
        bArr[62] = (byte) ((this.gpmVr >>> 8) & 255);
        bArr[63] = (byte) (((this.gpmVr >>> 0) & 255) << 0);
        bArr[64] = (byte) ((this.phoneBellInband >>> 8) & 255);
        bArr[65] = (byte) (((this.phoneBellInband >>> 0) & 255) << 0);
        bArr[66] = (byte) ((this.iboxCall >>> 8) & 255);
        bArr[67] = (byte) (((this.iboxCall >>> 0) & 255) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_AUDIO_SOURCE_SCALE_INFO.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.f492fm = 0;
        this.f491am = 0;
        this.cdDeck = 0;
        this.usb = 0;
        this.ipodAnalog = 0;
        this.ipodDigital = 0;
        this.carplayMedia = 0;
        this.carplaySiri = 0;
        this.carplayNavi = 0;
        this.carplayPhone = 0;
        this.carplayPhoneBell = 0;
        this.carplayAlert = 0;
        this.btAudio = 0;
        this.aux = 0;
        this.f494xm = 0;
        this.dmbTv = 0;
        this.dmbRadio = 0;
        this.cdRipping = 0;
        this.signTest = 0;
        this.noiseTest = 0;
        this.dab = 0;
        this.welcoming = 0;
        this.phoneBell = 0;
        this.phone = 0;
        this.f493vr = 0;
        this.navi = 0;
        this.tmuCall = 0;
        this.tmuTbt = 0;
        this.subFm = 0;
        this.gpmMedia = 0;
        this.gpmGuidance = 0;
        this.gpmVr = 0;
        this.phoneBellInband = 0;
        this.iboxCall = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 90) {
            Log.e("AskAudioSourceScaleInfo", "Invalid data size. Expects 90, but " + bArr.length + " is given");
            return false;
        }
        this.f492fm = (((bArr[0] >>> 0) & 255) << 8) | (((bArr[1] >>> 0) & 255) << 0);
        this.f491am = (((bArr[2] >>> 0) & 255) << 8) | (((bArr[3] >>> 0) & 255) << 0);
        this.cdDeck = (((bArr[4] >>> 0) & 255) << 8) | (((bArr[5] >>> 0) & 255) << 0);
        this.usb = (((bArr[6] >>> 0) & 255) << 8) | (((bArr[7] >>> 0) & 255) << 0);
        this.ipodAnalog = (((bArr[8] >>> 0) & 255) << 8) | (((bArr[9] >>> 0) & 255) << 0);
        this.ipodDigital = (((bArr[10] >>> 0) & 255) << 8) | (((bArr[11] >>> 0) & 255) << 0);
        this.carplayMedia = (((bArr[12] >>> 0) & 255) << 8) | (((bArr[13] >>> 0) & 255) << 0);
        this.carplaySiri = (((bArr[14] >>> 0) & 255) << 8) | (((bArr[15] >>> 0) & 255) << 0);
        this.carplayNavi = (((bArr[16] >>> 0) & 255) << 8) | (((bArr[17] >>> 0) & 255) << 0);
        this.carplayPhone = (((bArr[18] >>> 0) & 255) << 8) | (((bArr[19] >>> 0) & 255) << 0);
        this.carplayPhoneBell = (((bArr[20] >>> 0) & 255) << 8) | (((bArr[21] >>> 0) & 255) << 0);
        this.carplayAlert = (((bArr[22] >>> 0) & 255) << 8) | (((bArr[23] >>> 0) & 255) << 0);
        this.btAudio = (((bArr[24] >>> 0) & 255) << 8) | (((bArr[25] >>> 0) & 255) << 0);
        this.aux = (((bArr[26] >>> 0) & 255) << 8) | (((bArr[27] >>> 0) & 255) << 0);
        this.f494xm = (((bArr[28] >>> 0) & 255) << 8) | (((bArr[29] >>> 0) & 255) << 0);
        this.dmbTv = (((bArr[30] >>> 0) & 255) << 8) | (((bArr[31] >>> 0) & 255) << 0);
        this.dmbRadio = (((bArr[32] >>> 0) & 255) << 8) | (((bArr[33] >>> 0) & 255) << 0);
        this.cdRipping = (((bArr[34] >>> 0) & 255) << 8) | (((bArr[35] >>> 0) & 255) << 0);
        this.signTest = (((bArr[36] >>> 0) & 255) << 8) | (((bArr[37] >>> 0) & 255) << 0);
        this.noiseTest = (((bArr[38] >>> 0) & 255) << 8) | (((bArr[39] >>> 0) & 255) << 0);
        this.dab = (((bArr[40] >>> 0) & 255) << 8) | (((bArr[41] >>> 0) & 255) << 0);
        this.welcoming = (((bArr[42] >>> 0) & 255) << 8) | (((bArr[43] >>> 0) & 255) << 0);
        this.phoneBell = (((bArr[44] >>> 0) & 255) << 8) | (((bArr[45] >>> 0) & 255) << 0);
        this.phone = (((bArr[46] >>> 0) & 255) << 8) | (((bArr[47] >>> 0) & 255) << 0);
        this.f493vr = (((bArr[48] >>> 0) & 255) << 8) | (((bArr[49] >>> 0) & 255) << 0);
        this.navi = (((bArr[50] >>> 0) & 255) << 8) | (((bArr[51] >>> 0) & 255) << 0);
        this.tmuCall = (((bArr[52] >>> 0) & 255) << 8) | (((bArr[53] >>> 0) & 255) << 0);
        this.tmuTbt = (((bArr[54] >>> 0) & 255) << 8) | (((bArr[55] >>> 0) & 255) << 0);
        this.subFm = (((bArr[56] >>> 0) & 255) << 8) | (((bArr[57] >>> 0) & 255) << 0);
        this.gpmMedia = (((bArr[58] >>> 0) & 255) << 8) | (((bArr[59] >>> 0) & 255) << 0);
        this.gpmGuidance = (((bArr[60] >>> 0) & 255) << 8) | (((bArr[61] >>> 0) & 255) << 0);
        this.gpmVr = (((bArr[62] >>> 0) & 255) << 8) | (((bArr[63] >>> 0) & 255) << 0);
        this.phoneBellInband = (((bArr[64] >>> 0) & 255) << 8) | (((bArr[65] >>> 0) & 255) << 0);
        this.iboxCall = (((bArr[66] >>> 0) & 255) << 8) | (((bArr[67] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.f492fm = parcel.readInt();
        this.f491am = parcel.readInt();
        this.cdDeck = parcel.readInt();
        this.usb = parcel.readInt();
        this.ipodAnalog = parcel.readInt();
        this.ipodDigital = parcel.readInt();
        this.carplayMedia = parcel.readInt();
        this.carplaySiri = parcel.readInt();
        this.carplayNavi = parcel.readInt();
        this.carplayPhone = parcel.readInt();
        this.carplayPhoneBell = parcel.readInt();
        this.carplayAlert = parcel.readInt();
        this.btAudio = parcel.readInt();
        this.aux = parcel.readInt();
        this.f494xm = parcel.readInt();
        this.dmbTv = parcel.readInt();
        this.dmbRadio = parcel.readInt();
        this.cdRipping = parcel.readInt();
        this.signTest = parcel.readInt();
        this.noiseTest = parcel.readInt();
        this.dab = parcel.readInt();
        this.welcoming = parcel.readInt();
        this.phoneBell = parcel.readInt();
        this.phone = parcel.readInt();
        this.f493vr = parcel.readInt();
        this.navi = parcel.readInt();
        this.tmuCall = parcel.readInt();
        this.tmuTbt = parcel.readInt();
        this.subFm = parcel.readInt();
        this.gpmMedia = parcel.readInt();
        this.gpmGuidance = parcel.readInt();
        this.gpmVr = parcel.readInt();
        this.phoneBellInband = parcel.readInt();
        this.iboxCall = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskAudioSourceScaleInfo(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_AUDIO_SOURCE_SCALE_INFO.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("fm=");
        stringBuffer.append("0x" + Integer.toHexString(this.f492fm));
        stringBuffer.append(", ");
        stringBuffer.append("am=");
        stringBuffer.append("0x" + Integer.toHexString(this.f491am));
        stringBuffer.append(", ");
        stringBuffer.append("cdDeck=");
        stringBuffer.append("0x" + Integer.toHexString(this.cdDeck));
        stringBuffer.append(", ");
        stringBuffer.append("usb=");
        stringBuffer.append("0x" + Integer.toHexString(this.usb));
        stringBuffer.append(", ");
        stringBuffer.append("ipodAnalog=");
        stringBuffer.append("0x" + Integer.toHexString(this.ipodAnalog));
        stringBuffer.append(", ");
        stringBuffer.append("ipodDigital=");
        stringBuffer.append("0x" + Integer.toHexString(this.ipodDigital));
        stringBuffer.append(", ");
        stringBuffer.append("carplayMedia=");
        stringBuffer.append("0x" + Integer.toHexString(this.carplayMedia));
        stringBuffer.append(", ");
        stringBuffer.append("carplaySiri=");
        stringBuffer.append("0x" + Integer.toHexString(this.carplaySiri));
        stringBuffer.append(", ");
        stringBuffer.append("carplayNavi=");
        stringBuffer.append("0x" + Integer.toHexString(this.carplayNavi));
        stringBuffer.append(", ");
        stringBuffer.append("carplayPhone=");
        stringBuffer.append("0x" + Integer.toHexString(this.carplayPhone));
        stringBuffer.append(", ");
        stringBuffer.append("carplayPhoneBell=");
        stringBuffer.append("0x" + Integer.toHexString(this.carplayPhoneBell));
        stringBuffer.append(", ");
        stringBuffer.append("carplayAlert=");
        stringBuffer.append("0x" + Integer.toHexString(this.carplayAlert));
        stringBuffer.append(", ");
        stringBuffer.append("btAudio=");
        stringBuffer.append("0x" + Integer.toHexString(this.btAudio));
        stringBuffer.append(", ");
        stringBuffer.append("aux=");
        stringBuffer.append("0x" + Integer.toHexString(this.aux));
        stringBuffer.append(", ");
        stringBuffer.append("xm=");
        stringBuffer.append("0x" + Integer.toHexString(this.f494xm));
        stringBuffer.append(", ");
        stringBuffer.append("dmbTv=");
        stringBuffer.append("0x" + Integer.toHexString(this.dmbTv));
        stringBuffer.append(", ");
        stringBuffer.append("dmbRadio=");
        stringBuffer.append("0x" + Integer.toHexString(this.dmbRadio));
        stringBuffer.append(", ");
        stringBuffer.append("cdRipping=");
        stringBuffer.append("0x" + Integer.toHexString(this.cdRipping));
        stringBuffer.append(", ");
        stringBuffer.append("signTest=");
        stringBuffer.append("0x" + Integer.toHexString(this.signTest));
        stringBuffer.append(", ");
        stringBuffer.append("noiseTest=");
        stringBuffer.append("0x" + Integer.toHexString(this.noiseTest));
        stringBuffer.append(", ");
        stringBuffer.append("dab=");
        stringBuffer.append("0x" + Integer.toHexString(this.dab));
        stringBuffer.append(", ");
        stringBuffer.append("welcoming=");
        stringBuffer.append("0x" + Integer.toHexString(this.welcoming));
        stringBuffer.append(", ");
        stringBuffer.append("phoneBell=");
        stringBuffer.append("0x" + Integer.toHexString(this.phoneBell));
        stringBuffer.append(", ");
        stringBuffer.append("phone=");
        stringBuffer.append("0x" + Integer.toHexString(this.phone));
        stringBuffer.append(", ");
        stringBuffer.append("vr=");
        stringBuffer.append("0x" + Integer.toHexString(this.f493vr));
        stringBuffer.append(", ");
        stringBuffer.append("navi=");
        stringBuffer.append("0x" + Integer.toHexString(this.navi));
        stringBuffer.append(", ");
        stringBuffer.append("tmuCall=");
        stringBuffer.append("0x" + Integer.toHexString(this.tmuCall));
        stringBuffer.append(", ");
        stringBuffer.append("tmuTbt=");
        stringBuffer.append("0x" + Integer.toHexString(this.tmuTbt));
        stringBuffer.append(", ");
        stringBuffer.append("subFm=");
        stringBuffer.append("0x" + Integer.toHexString(this.subFm));
        stringBuffer.append(", ");
        stringBuffer.append("gpmMedia=");
        stringBuffer.append("0x" + Integer.toHexString(this.gpmMedia));
        stringBuffer.append(", ");
        stringBuffer.append("gpmGuidance=");
        stringBuffer.append("0x" + Integer.toHexString(this.gpmGuidance));
        stringBuffer.append(", ");
        stringBuffer.append("gpmVr=");
        stringBuffer.append("0x" + Integer.toHexString(this.gpmVr));
        stringBuffer.append(", ");
        stringBuffer.append("phoneBellInband=");
        stringBuffer.append("0x" + Integer.toHexString(this.phoneBellInband));
        stringBuffer.append(", ");
        stringBuffer.append("iboxCall=");
        stringBuffer.append("0x" + Integer.toHexString(this.iboxCall));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskAudioSourceScaleInfo askAudioSourceScaleInfo = (AskAudioSourceScaleInfo) iVIMessage;
            if (askAudioSourceScaleInfo.f492fm >= 0) {
                this.f492fm = askAudioSourceScaleInfo.f492fm;
            }
            if (askAudioSourceScaleInfo.f491am >= 0) {
                this.f491am = askAudioSourceScaleInfo.f491am;
            }
            if (askAudioSourceScaleInfo.cdDeck >= 0) {
                this.cdDeck = askAudioSourceScaleInfo.cdDeck;
            }
            if (askAudioSourceScaleInfo.usb >= 0) {
                this.usb = askAudioSourceScaleInfo.usb;
            }
            if (askAudioSourceScaleInfo.ipodAnalog >= 0) {
                this.ipodAnalog = askAudioSourceScaleInfo.ipodAnalog;
            }
            if (askAudioSourceScaleInfo.ipodDigital >= 0) {
                this.ipodDigital = askAudioSourceScaleInfo.ipodDigital;
            }
            if (askAudioSourceScaleInfo.carplayMedia >= 0) {
                this.carplayMedia = askAudioSourceScaleInfo.carplayMedia;
            }
            if (askAudioSourceScaleInfo.carplaySiri >= 0) {
                this.carplaySiri = askAudioSourceScaleInfo.carplaySiri;
            }
            if (askAudioSourceScaleInfo.carplayNavi >= 0) {
                this.carplayNavi = askAudioSourceScaleInfo.carplayNavi;
            }
            if (askAudioSourceScaleInfo.carplayPhone >= 0) {
                this.carplayPhone = askAudioSourceScaleInfo.carplayPhone;
            }
            if (askAudioSourceScaleInfo.carplayPhoneBell >= 0) {
                this.carplayPhoneBell = askAudioSourceScaleInfo.carplayPhoneBell;
            }
            if (askAudioSourceScaleInfo.carplayAlert >= 0) {
                this.carplayAlert = askAudioSourceScaleInfo.carplayAlert;
            }
            if (askAudioSourceScaleInfo.btAudio >= 0) {
                this.btAudio = askAudioSourceScaleInfo.btAudio;
            }
            if (askAudioSourceScaleInfo.aux >= 0) {
                this.aux = askAudioSourceScaleInfo.aux;
            }
            if (askAudioSourceScaleInfo.f494xm >= 0) {
                this.f494xm = askAudioSourceScaleInfo.f494xm;
            }
            if (askAudioSourceScaleInfo.dmbTv >= 0) {
                this.dmbTv = askAudioSourceScaleInfo.dmbTv;
            }
            if (askAudioSourceScaleInfo.dmbRadio >= 0) {
                this.dmbRadio = askAudioSourceScaleInfo.dmbRadio;
            }
            if (askAudioSourceScaleInfo.cdRipping >= 0) {
                this.cdRipping = askAudioSourceScaleInfo.cdRipping;
            }
            if (askAudioSourceScaleInfo.signTest >= 0) {
                this.signTest = askAudioSourceScaleInfo.signTest;
            }
            if (askAudioSourceScaleInfo.noiseTest >= 0) {
                this.noiseTest = askAudioSourceScaleInfo.noiseTest;
            }
            if (askAudioSourceScaleInfo.dab >= 0) {
                this.dab = askAudioSourceScaleInfo.dab;
            }
            if (askAudioSourceScaleInfo.welcoming >= 0) {
                this.welcoming = askAudioSourceScaleInfo.welcoming;
            }
            if (askAudioSourceScaleInfo.phoneBell >= 0) {
                this.phoneBell = askAudioSourceScaleInfo.phoneBell;
            }
            if (askAudioSourceScaleInfo.phone >= 0) {
                this.phone = askAudioSourceScaleInfo.phone;
            }
            if (askAudioSourceScaleInfo.f493vr >= 0) {
                this.f493vr = askAudioSourceScaleInfo.f493vr;
            }
            if (askAudioSourceScaleInfo.navi >= 0) {
                this.navi = askAudioSourceScaleInfo.navi;
            }
            if (askAudioSourceScaleInfo.tmuCall >= 0) {
                this.tmuCall = askAudioSourceScaleInfo.tmuCall;
            }
            if (askAudioSourceScaleInfo.tmuTbt >= 0) {
                this.tmuTbt = askAudioSourceScaleInfo.tmuTbt;
            }
            if (askAudioSourceScaleInfo.subFm >= 0) {
                this.subFm = askAudioSourceScaleInfo.subFm;
            }
            if (askAudioSourceScaleInfo.gpmMedia >= 0) {
                this.gpmMedia = askAudioSourceScaleInfo.gpmMedia;
            }
            if (askAudioSourceScaleInfo.gpmGuidance >= 0) {
                this.gpmGuidance = askAudioSourceScaleInfo.gpmGuidance;
            }
            if (askAudioSourceScaleInfo.gpmVr >= 0) {
                this.gpmVr = askAudioSourceScaleInfo.gpmVr;
            }
            if (askAudioSourceScaleInfo.phoneBellInband >= 0) {
                this.phoneBellInband = askAudioSourceScaleInfo.phoneBellInband;
            }
            if (askAudioSourceScaleInfo.iboxCall >= 0) {
                this.iboxCall = askAudioSourceScaleInfo.iboxCall;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f492fm);
        parcel.writeInt(this.f491am);
        parcel.writeInt(this.cdDeck);
        parcel.writeInt(this.usb);
        parcel.writeInt(this.ipodAnalog);
        parcel.writeInt(this.ipodDigital);
        parcel.writeInt(this.carplayMedia);
        parcel.writeInt(this.carplaySiri);
        parcel.writeInt(this.carplayNavi);
        parcel.writeInt(this.carplayPhone);
        parcel.writeInt(this.carplayPhoneBell);
        parcel.writeInt(this.carplayAlert);
        parcel.writeInt(this.btAudio);
        parcel.writeInt(this.aux);
        parcel.writeInt(this.f494xm);
        parcel.writeInt(this.dmbTv);
        parcel.writeInt(this.dmbRadio);
        parcel.writeInt(this.cdRipping);
        parcel.writeInt(this.signTest);
        parcel.writeInt(this.noiseTest);
        parcel.writeInt(this.dab);
        parcel.writeInt(this.welcoming);
        parcel.writeInt(this.phoneBell);
        parcel.writeInt(this.phone);
        parcel.writeInt(this.f493vr);
        parcel.writeInt(this.navi);
        parcel.writeInt(this.tmuCall);
        parcel.writeInt(this.tmuTbt);
        parcel.writeInt(this.subFm);
        parcel.writeInt(this.gpmMedia);
        parcel.writeInt(this.gpmGuidance);
        parcel.writeInt(this.gpmVr);
        parcel.writeInt(this.phoneBellInband);
        parcel.writeInt(this.iboxCall);
    }
}
